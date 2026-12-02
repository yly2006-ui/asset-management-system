package com.ruoyi.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.asset.domain.entity.AssetDetail;
import com.ruoyi.asset.domain.entity.AssetRepair;
import com.ruoyi.asset.domain.entity.AssetSupplier;
import com.ruoyi.asset.domain.param.create.RepairCreate;
import com.ruoyi.asset.domain.quey.AssetDetailQuery;
import com.ruoyi.asset.domain.quey.PageQuery;
import com.ruoyi.asset.domain.vo.AssetDetailListVo;
import com.ruoyi.asset.service.IAssetDetailService;
import com.ruoyi.asset.service.IAssetRepairService;
import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import lombok.extern.slf4j.Slf4j;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
@Slf4j
@Api(tags = "资产明细管理")
@RestController
@RequestMapping("/assetDetail")
public class AssetDetailController extends BaseController {

    @Autowired
    private IAssetDetailService service;
    @Autowired
    private IAssetRepairService assetRepairService;

    /**
     * 分页查列表
     * @param query
     * @param pageQuery
     * @return
     */

    @ApiOperation("分页查资产明细列表")
    @GetMapping("/list")
    public TableDataInfo list(@Validated AssetDetailQuery query, @Validated PageQuery pageQuery) {
        Page<AssetDetailListVo> listVoPage = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        QueryWrapper<?> qw = new QueryWrapper<>();
        qw.like(query.getAssetName() != null, "ad.asset_name", query.getAssetName());
        Page<AssetDetailListVo> page = service.queryPage(listVoPage, qw);
        long total = page.getTotal();
        List<AssetDetailListVo> records = page.getRecords();

        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(HttpStatus.SUCCESS);
        rspData.setMsg("查询成功");
        rspData.setRows(records);
        rspData.setTotal(total);
        return rspData;

    }

    /**
     * 报修功能
     * @param assetId
     * @return
     */
    @ApiOperation("报修功能")
    @PutMapping("/repair")
    public R<?> repair(@RequestParam Integer assetId) {
        RepairCreate repairCreate = service.repair(assetId);

        Long userId = SecurityUtils.getUserId();//获取用户ID
        boolean bool = SecurityUtils.isAdmin(userId);//是否为管理员

        //判断是否为入库状态
        AssetDetail assetDetail = service.getById(assetId);
        if(assetDetail.getWarehouseId()==null){
            return R.fail("已出库，无法报修");
        }
        //判断是否已报修
        LambdaQueryWrapper<AssetRepair> qw = new LambdaQueryWrapper<>();
        qw.eq(AssetRepair::getAssetId,assetId);
        AssetRepair one = assetRepairService.getOne(qw);
        if(one!=null){
            return R.fail("请勿重复报修");
        }


        AssetRepair assetRepair = new AssetRepair();
        assetRepair.setAssetId(repairCreate.getAssetId());
        assetRepair.setWarehouseId(repairCreate.getWarehouseId());
        assetRepair.setAssetName(repairCreate.getAssetName());
        assetRepair.setType(repairCreate.getType());
        assetRepair.setReporterId(userId.intValue());
        if (bool) {
            assetRepair.setReporter("管理员");
        }
        assetRepair.setReporter("用户");

        boolean save = assetRepairService.save(assetRepair);
        return toR(save);



    }

    /**
     * 导出资产明细数据
     * @param response
     * @param query
     * @param pageQuery
     */
    @ApiOperation("导出资产明细数据")
    @PostMapping("/export")
    public void export(HttpServletResponse response, @Validated AssetDetailQuery query, @Validated PageQuery pageQuery) {

            // 2. 调用 Service 查询要导出的数据
            Page<AssetDetailListVo> listVoPage = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
            QueryWrapper<?> qw = new QueryWrapper<>();
            qw.like(query.getAssetName() != null, "ad.asset_name", query.getAssetName());

            Page<AssetDetailListVo> page = service.queryPage(listVoPage, qw);
            long total = page.getTotal();
            List<AssetDetailListVo> records = page.getRecords();
            // 3. 使用 RuoYi 封装的 ExcelUtil 导出到输出流
            ExcelUtil<AssetDetailListVo> util = new ExcelUtil<AssetDetailListVo>(AssetDetailListVo.class);
            util.exportExcel(response, records, "供应商数据");

    }

    /**
     * 批量出库功能
     * @param assetIds
     * @param userName
     * @return
     */
    @ApiOperation("批量出库功能")
    @PutMapping()
    public R<?> update(@RequestParam List<Integer> assetIds, @RequestParam String userName) {
        LambdaUpdateWrapper<AssetDetail> uw = new LambdaUpdateWrapper<>();
        List<AssetDetail> assetdetails = service.listByIds(assetIds);
        for (AssetDetail assetdetail : assetdetails) {
            if (assetdetail.getWarehouseId() == null) {
                return R.fail("操作失败，部分已出库");
            }
        }
        uw.in(AssetDetail::getAssetId, assetIds);
        uw.set(AssetDetail::getWarehouseId, null);
        uw.set(AssetDetail::getStockStatus, "1");
        uw.set(AssetDetail::getUserName, userName);
        boolean save = service.update(uw);
        return toR(save);

    }
}