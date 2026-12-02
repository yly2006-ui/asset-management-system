package com.ruoyi.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.pagehelper.PageInfo;
import com.ruoyi.asset.domain.entity.AssetRepair;
import com.ruoyi.asset.domain.entity.AssetSupplier;
import com.ruoyi.asset.domain.entity.AssetWarehouse;
import com.ruoyi.asset.domain.quey.AssetRepairQuery;
import com.ruoyi.asset.domain.quey.PageQuery;
import com.ruoyi.asset.domain.vo.AssetRepairListVo;
import com.ruoyi.asset.domain.vo.AssetRepairVo;
import com.ruoyi.asset.mapping.RepairMapping;
import com.ruoyi.asset.service.IAssetRepairService;
import com.ruoyi.asset.service.IAssetWarehouseService;
import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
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
@Api(tags = "报修管理")
@RestController
@RequestMapping("/assetRepair")
public class AssetRepairController {

    @Autowired
    private IAssetRepairService service;

    @Autowired
    private IAssetWarehouseService warehouseService;

    /**
     * 分页查询
     * @param query
     * @param pageQuery
     * @return
     */
    @ApiOperation("分页查报修列表")
    @GetMapping("/list")
    public TableDataInfo list(@Validated AssetRepairQuery query, @Validated PageQuery pageQuery) {
        Page<AssetRepair> assetSupplierPage = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        LambdaQueryWrapper<AssetRepair> qw = new LambdaQueryWrapper<>();
        qw.like(query.getAssetName() != null, AssetRepair::getAssetName, query.getAssetName());
        qw.orderByDesc(AssetRepair::getCreateTime);
        Page<AssetRepair> page = service.page(assetSupplierPage, qw);
        long total = page.getTotal();
        List<AssetRepair> records = page.getRecords();
        List<AssetRepairListVo> listVos = RepairMapping.INSTANCE.to(records);

        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(HttpStatus.SUCCESS);
        rspData.setMsg("查询成功");
        rspData.setRows(listVos);
        rspData.setTotal(total);

        return rspData;
    }

    /**
     * 查询报修详情
     * @param repairId
     * @return
     */
    @ApiOperation("查询报修详情")
    @GetMapping("/{repairId}")
    public R<AssetRepairVo> detail(@PathVariable Integer repairId) {
        LambdaQueryWrapper<AssetRepair> qw = new LambdaQueryWrapper<>();
        qw.eq(AssetRepair::getRepairId, repairId);
        AssetRepair assetRepair = service.getOne(qw);
        if(assetRepair==null){
            return R.fail("没有数据");
        }
        //获取仓库名称
        AssetWarehouse assetWarehouse = warehouseService.getById(assetRepair.getWarehouseId());
        String warehouseName = assetWarehouse.getWarehouseName();

        AssetRepairVo assetRepairVo = RepairMapping.INSTANCE.to(assetRepair);
        assetRepairVo.setWarehouseName(warehouseName);
        return  R.ok(assetRepairVo, "查询成功");
    }

    /**
     * 导出报修数据
     * @param response
     * @param query
     * @param pageQuery
     */
    @ApiOperation("导出报修数据")
    @PostMapping("/export")
    public void export(HttpServletResponse response, @Validated AssetRepairQuery query, @Validated PageQuery pageQuery) {


            // 2. 调用 Service 查询要导出的数据
            Page<AssetRepair> assetSupplierPage = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
            LambdaQueryWrapper<AssetRepair> qw = new LambdaQueryWrapper<>();
            qw.like(query.getAssetName() != null, AssetRepair::getAssetName, query.getAssetName());
            Page<AssetRepair> page = service.page(assetSupplierPage, qw);
            long total = page.getTotal();
            List<AssetRepair> records = page.getRecords();
            List<AssetRepairListVo> listVos = RepairMapping.INSTANCE.to(records);

            // 3. 使用 RuoYi 封装的 ExcelUtil 导出到输出流
            ExcelUtil<AssetRepairListVo> util = new ExcelUtil<AssetRepairListVo>(AssetRepairListVo.class);
            util.exportExcel(response, listVos, "供应商数据");







    }


}
