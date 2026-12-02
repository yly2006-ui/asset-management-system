package com.ruoyi.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.asset.domain.entity.*;
import com.ruoyi.asset.domain.quey.AssetWarehouseCreate;
import com.ruoyi.asset.domain.quey.AssetWarehouseDetail;
import com.ruoyi.asset.domain.quey.AssetWarehouseUpdata;
import com.ruoyi.asset.domain.quey.PageQuery;
import com.ruoyi.asset.domain.vo.Warehouse.*;
import com.ruoyi.asset.mapping.AssetWarehousemapping;
import com.ruoyi.asset.service.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Api(tags = "资产仓库管理")
@RestController
@RequestMapping("/assetWarehouse")
@Slf4j  // ✅ 添加这一行
public class AssetWarehouseController extends BaseController {

    @Autowired
    private IAssetWarehouseService assetWarehouseService;

    @Autowired
    private IAssetDetailService assetDetailService;

    @Autowired
    private ISysUserService sysUserService;

    @Autowired
    private ISysUserRoleService sysUserRoleService;

    @Autowired
    private IAssetPurchaseService assetPurchaseService;

    @ApiOperation(value = "分页查询资产仓库信息列表",notes = "ruoyi自带的实现方法")
    @ApiImplicitParam(name = "AssetWarehouseSearchVo",value = "分页查询对象",required = true)
    @GetMapping("/list")
    public TableDataInfo<List<AssetWarehouseListVo>> list(@Validated PageQuery pageQuery,
                           AssetWarehouseSearchVo assetWarehouseSearchVo){


        Page<AssetWarehouseListVo> page = assetWarehouseService.getPageLists(pageQuery,assetWarehouseSearchVo);

        return getDataTable(page.getRecords(),page.getTotal());

    }


    @ApiOperation(value = "新增资产仓库方法 下的选择管理员  ",notes = "ruoyi自带的实现方法")
    @GetMapping("/insert/getManager")
    public R getManager( Long userId){


        List<AssetWarehouseByManagerVo> manager = assetWarehouseService.getManager(userId);
        if (manager == null || manager.isEmpty()) {

            return R.fail("不存在该管理员");
        }


        return R.ok(manager);

    }


    @ApiOperation("新增资产仓库信息")
    @PostMapping
    //操作功能不需要绑定返回值，查询要
    public R insert(@RequestBody @Validated AssetWarehouseCreate assetWarehouseCreate){

        //判断 仓库是否已经存在
        AssetWarehouse one = assetWarehouseService.getOne(new LambdaQueryWrapper<AssetWarehouse>().
                eq(AssetWarehouse::getWarehouseName, StringUtils.trim(assetWarehouseCreate.getWarehouseName())));


        Long managerId = assetWarehouseCreate.getManagerId();

        SysUsers user = sysUserService.getOne(new LambdaQueryWrapper<SysUsers>().eq(SysUsers::getUserId, managerId));


        if (StringUtils.isNull(user)  ){
            return R.fail("不存在该管理员");
        }

        SysUserRoles role = sysUserRoleService.getOne(new LambdaQueryWrapper<SysUserRoles>()
                .eq(SysUserRoles::getUserId, assetWarehouseCreate.getManagerId()));

        long roleId = role.getRoleId();

        if (roleId !=1 ){
            return R.fail("该用户不是管理员");
        }

        if (StringUtils.isNotNull(one))
        {


            return R.fail("该地址的"+assetWarehouseCreate.getWarehouseName()+"已经存在");
        }

        AssetWarehouse insert = AssetWarehousemapping.INSTANCE.toInsert(assetWarehouseCreate);
        String nickName = user.getNickName();
        String phonenumber = user.getPhonenumber();

        insert.setManager(nickName);
        insert.setPhone(phonenumber);

        assetWarehouseService.insert(insert);

        return R.ok();


    }

    @ApiOperation("修改资产仓库信息")
    @PutMapping
    public R updataById(@RequestBody @Validated AssetWarehouseUpdata assetWarehouseUpdata) {


        Long warehouseId = assetWarehouseUpdata.getWarehouseId();

        AssetWarehouse warehouse = assetWarehouseService.getOne(new LambdaQueryWrapper<AssetWarehouse>().eq(AssetWarehouse::getWarehouseId,warehouseId)
                .eq(AssetWarehouse::getDelFlag,0));
        if (StringUtils.isNull(warehouse))
        {


            return R.fail("该仓库不存在");
        }

        Long managerId = assetWarehouseUpdata.getManagerId();

        SysUsers user = sysUserService.getOne(new LambdaQueryWrapper<SysUsers>().eq(SysUsers::getUserId, managerId));


        if (StringUtils.isNull(user)  ){
            return R.fail("不存在该管理员");
        }

        SysUserRoles role = sysUserRoleService.getOne(new LambdaQueryWrapper<SysUserRoles>()
                .eq(SysUserRoles::getUserId, assetWarehouseUpdata.getManagerId()));

        long roleId = role.getRoleId();

        if (roleId !=1 ){
            return R.fail("该用户不是管理员");
        }

        String nickName = user.getNickName();
        String phonenumber = user.getPhonenumber();


        //判断 仓库是否已经存在
        AssetWarehouse one = assetWarehouseService.getOne(new LambdaQueryWrapper<AssetWarehouse>().
                eq(AssetWarehouse::getWarehouseName, StringUtils.trim(assetWarehouseUpdata.getWarehouseName()))
                .eq(AssetWarehouse::getAddress,StringUtils.trim(assetWarehouseUpdata.getAddress()))
                .ne(AssetWarehouse::getWarehouseId,warehouseId).eq(AssetWarehouse::getDelFlag,0));




        if (StringUtils.isNotNull(one))
        {


            return R.fail("该地址的"+assetWarehouseUpdata.getWarehouseName()+"已经存在");
        }


        AssetWarehouse update = AssetWarehousemapping.INSTANCE.toUpdate(assetWarehouseUpdata);

        update.setPhone(phonenumber);
        update.setManager(nickName);
        System.out.println(update);
        assetWarehouseService.updata(update);
        return R.ok();

    }




    @ApiOperation(value = "修改资产仓库按钮下 资产仓库详情",notes = "ruoyi自带的实现方法")
    @GetMapping("/updata/detail/{warehouseId}")
    public R<AssetWarehouseDetail> getUpdataDetail(@PathVariable  Long warehouseId){


        AssetWarehouse one = assetWarehouseService.getOne(new LambdaQueryWrapper<AssetWarehouse>()
                .eq(AssetWarehouse::getWarehouseId,warehouseId).eq(AssetWarehouse::getDelFlag,0));
        if (StringUtils.isNull(one))
        {


            return R.fail("该仓库不存在");
        }


        return R.ok( assetWarehouseService.selectByID(warehouseId));

    }

    /**
     *      容错处理 ： 如果 资产仓库 内部  资产  无法删除
     * @param warehouseIds
     * @return
     */
    @ApiOperation("删除资产仓库信息")
    @ApiImplicitParam(name = "warehouseIds",value = "仓库ids",required = true)
    @DeleteMapping("/{warehouseIds}")
    public R delect(@PathVariable List<Long> warehouseIds){



        for (Long warehouseId : warehouseIds) {

            List<AssetDetail> list = assetDetailService.list(new LambdaQueryWrapper<AssetDetail>().
                    eq(AssetDetail::getWarehouseId, warehouseId));

            if(StringUtils.isNotEmpty(list)){
                AssetWarehouse assetWarehouse = assetWarehouseService.getById(warehouseId);

                return  R.fail("当前:"+assetWarehouse.getWarehouseName()+"仓库里面依然存在资产，无法删除");}



            List<AssetPurchase> list1=assetPurchaseService.list(new LambdaQueryWrapper<AssetPurchase>()
                    .eq(AssetPurchase::getWarehouseId,warehouseId));

            if(StringUtils.isNotEmpty(list1)){
                AssetWarehouse assetWarehouse = assetWarehouseService.getById(warehouseId);

                return  R.fail("当前:"+assetWarehouse.getWarehouseName()+"仓库里面依然存在资产，无法删除");}



        }
        assetWarehouseService.removeBatchByIds(warehouseIds);
        return R.ok();
    }






    @ApiOperation("导出资产仓库信息为 Excel")
    @PreAuthorize("@ss.hasPermi('asset:warehouse:export')") // 权限控制
    @Log(title = "资产仓库", businessType = BusinessType.EXPORT) // 操作日志
    @GetMapping("/export")
    public void export(HttpServletResponse response, @RequestParam(required = false) List<Long> warehouseIds) {

            // 2. 调用 Service 查询要导出的数据
            List<AssetWarehouseExportVo> list = assetWarehouseService.getExportList(warehouseIds);

            // 3. 使用 RuoYi 封装的 ExcelUtil 导出到输出流
            ExcelUtil<AssetWarehouseExportVo> util = new ExcelUtil<>(AssetWarehouseExportVo.class);
            util.exportExcel(response, list, "资产仓库数据");


    }








}

