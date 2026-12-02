package com.ruoyi.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.asset.domain.entity.AssetAudit;
import com.ruoyi.asset.domain.entity.AssetDetail;
import com.ruoyi.asset.domain.entity.AssetPurchase;
import com.ruoyi.asset.domain.quey.AssetPurchaseUpdataQuery;
import com.ruoyi.asset.domain.quey.AssetWarehouseDetail;
import com.ruoyi.asset.domain.quey.AssetWarehouseUpdata;
import com.ruoyi.asset.domain.quey.PageQuery;
import com.ruoyi.asset.domain.vo.Purchase.AssetPurchaseExportList;
import com.ruoyi.asset.domain.vo.Purchase.AssetPurchaseInsertVo;
import com.ruoyi.asset.domain.vo.Purchase.AssetPurchaseListVo;
import com.ruoyi.asset.domain.vo.Purchase.AssetPurchaseWarehousing;
import com.ruoyi.asset.service.IAssetAuditService;
import com.ruoyi.asset.service.IAssetDetailService;
import com.ruoyi.asset.service.IAssetPurchaseService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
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
import javax.validation.constraints.Min;
import java.io.IOException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
@Api(tags = "资产采购管理")
@RestController
@RequestMapping("/assetPurchase")
@Slf4j  // ✅ 添加这一行
public class AssetPurchaseController extends BaseController {


    @Autowired
    private IAssetPurchaseService assetPurchaseService;

    @Autowired
    private IAssetDetailService assetDetailService;

    @Autowired
    private IAssetAuditService assetAuditService;




    @ApiOperation(value = "分页查询资产采购信息列表",notes = "ruoyi自带的实现方法")
    @GetMapping("/list")
    public TableDataInfo<List<AssetPurchaseListVo>> list(@Validated PageQuery pageQuery,
                              String assetName){


        Page<AssetPurchaseListVo> page = assetPurchaseService.getPageLists(pageQuery,assetName);


        return getDataTable(page.getRecords(),page.getTotal());

    }


    @ApiOperation("新增资产采购信息")
    @PostMapping
    //操作功能不需要绑定返回值，查询要
    public R insert(@RequestBody @Validated AssetPurchaseInsertVo assetPurchaseInsertVo){
        assetPurchaseService.insert(assetPurchaseInsertVo);
        return toR(true);



    }

    @ApiOperation("修改资产采购信息")
    @PutMapping
    public R updataById(@RequestBody @Validated AssetPurchaseUpdataQuery assetPurchaseUpdataQuery) {


        Long purchaseId = assetPurchaseUpdataQuery.getPurchaseId();
        AssetPurchase one = assetPurchaseService.getOne(new LambdaQueryWrapper<AssetPurchase>()
                .eq(AssetPurchase::getPurchaseId, purchaseId).eq(AssetPurchase::getDelFlag, 0));


        if (StringUtils.isNull(one)){

            return R.fail("该资产采购信息不存在");

        }
        String storageStatus = one.getStorageStatus();
        String auditStatus = one.getAuditStatus();
        String submissionStatus = one.getSubmissionStatus();

        if (storageStatus.equals("0") && auditStatus.equals("0") && storageStatus.equals("0")){

            assetPurchaseService.updata(assetPurchaseUpdataQuery);
        }else {

            return R.fail("该采购已经进行 入库 审查 提交 ,无法修改");
        }


        return R.ok();


    }

    @ApiOperation(value = "资产采购详情",notes = "ruoyi自带的实现方法")
    @GetMapping("/detail/{purchaseId}")
    public R<AssetPurchaseListVo> getUpdataDetail(@PathVariable  Long purchaseId){

        AssetPurchase one = assetPurchaseService.getOne(new LambdaQueryWrapper<AssetPurchase>()
                .eq(AssetPurchase::getPurchaseId, purchaseId).eq(AssetPurchase::getDelFlag, 0));
        if (StringUtils.isNull(one)){

            return R.fail("该资产采购信息不存在");

        }
        return R.ok( assetPurchaseService.getDetail(purchaseId));



    }



    @ApiOperation("提交审核功能")
    @PostMapping("/audit")
    public R insertByAudit(
            @RequestParam("purchaseId")
            @Min(value = 1, message = "采购单ID必须大于0")
            Long purchaseId) {

            AssetPurchase purchase = assetPurchaseService.getOne(new LambdaQueryWrapper<AssetPurchase>()
                    .eq(AssetPurchase::getPurchaseId, purchaseId));
            if (StringUtils.isNull(purchase))
            {


                return R.fail("该采购详情不存在");
            }

        // 判断  采购信息能否正常 进行审查功能
            AssetAudit one = assetAuditService.getOne(new LambdaQueryWrapper<AssetAudit>()
                .eq(AssetAudit::getPurchaseId, purchaseId));
        if (StringUtils.isNotNull(one) && !one.getAuditStatus().equals("2")){

            return  R.fail("该"+one.getAuditName()+"资产已经提交审查 审核退回无法操作");

        }
        if (StringUtils.isNotNull(one) && !one.getAuditStatus().equals("0")){

                return  R.fail("该"+one.getAuditName()+"资产已经提交审查 等待审核操作");

        }
        if (StringUtils.isNotNull(one) && !one.getAuditStatus().equals("1")){

                return  R.fail("该"+one.getAuditName()+"资产采购提交审核");

        }


        assetPurchaseService.submitApplication(purchaseId);
        return R.ok();


    }

    @ApiOperation("入库--资产明细功能")
    @PostMapping("/detail")
    public R insertByDetail(@RequestBody @Validated AssetPurchaseWarehousing assetPurchaseWarehousing) {

        Long purchaseId = assetPurchaseWarehousing.getPurchaseId();
        AssetPurchase one = assetPurchaseService.getOne(new LambdaQueryWrapper<AssetPurchase>()
                .eq(AssetPurchase::getPurchaseId, purchaseId));

        if (StringUtils.isNull(one))
        {


            return R.fail("该采购详情不存在");
        }





        AssetDetail flag = assetDetailService.getOne(new LambdaQueryWrapper<AssetDetail>()
                .eq(AssetDetail::getPurchaseId, purchaseId));

        if (StringUtils.isNotNull(flag)){

            return  R.fail("该"+flag.getAssetName()+"资产已经存在于资产明细表里");

        }




        if(one.getAuditStatus().equals("1") && one.getSubmissionStatus().equals("1") ){


            assetPurchaseService.warehosuingById(assetPurchaseWarehousing);

        }else {

            return  R.fail("该"+one.getAssetName()+"资产采购未提交通过审查");

        }



        return R.ok();
    }


    /**
     *      容错处理 ： 如果 资产仓库 内部  资产  无法删除
     * @param purchaseIds
     * @return
     */
    @ApiOperation("删除资产采购信息")
    @ApiImplicitParam(name = "purchaseIds",value = "采购ids",required = true)
    @DeleteMapping("/{purchaseIds}")
    public R delect(@PathVariable List<Long> purchaseIds) {
        assetPurchaseService.removeByIds(purchaseIds);

        return  R.ok();
    }









    @ApiOperation("导出资产采购信息为 Excel")
    @PreAuthorize("@ss.hasPermi('asset:purchase:export')") // 权限控制
    @Log(title = "资产采购", businessType = BusinessType.EXPORT) // 操作日志
    @GetMapping("/export")
    public void export(HttpServletResponse response, @RequestParam(required = false) List<Long> purchaseIds) {


            // 2. 调用 Service 查询要导出的数据
            List<AssetPurchaseExportList> list = assetPurchaseService.getLists(purchaseIds);


            // 3. 使用 RuoYi 封装的 ExcelUtil 导出到输出流
            ExcelUtil<AssetPurchaseExportList> util = new ExcelUtil<>(AssetPurchaseExportList.class);
            util.exportExcel(response, list, "资产采购数据");


    }



    
}


