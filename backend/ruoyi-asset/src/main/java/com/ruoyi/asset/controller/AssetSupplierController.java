package com.ruoyi.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.asset.domain.entity.AssetPurchase;
import com.ruoyi.asset.domain.entity.AssetSupplier;
import com.ruoyi.asset.domain.param.create.AssetSupplierCreate;
import com.ruoyi.asset.domain.param.update.AssetSupplierUpdate;
import com.ruoyi.asset.domain.quey.AssetSupplierQuery;
import com.ruoyi.asset.domain.quey.PageQuery;
import com.ruoyi.asset.domain.vo.AssetSupplierListVo;
import com.ruoyi.asset.domain.vo.AssetSupplierVo;
import com.ruoyi.asset.domain.vo.AssetSupplierexportVo;
import com.ruoyi.asset.mapping.SupplierMapping;
import com.ruoyi.asset.service.IAssetPurchaseService;
import com.ruoyi.asset.service.IAssetSupplierService;
import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.controller.BaseController;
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
@Api(tags = "供应商管理")
@RestController
@RequestMapping("/assetSupplier")
public class AssetSupplierController extends BaseController {

    @Autowired
    private IAssetSupplierService service;
    @Autowired
    private IAssetPurchaseService assetPurchaseService;

    /**
     * 查询供应商详情
     * @param supplierId
     * @return
     */
    @ApiOperation("查询供应商详情")
    @GetMapping("/{supplierId}")
    public R<AssetSupplierVo> detail(@PathVariable Integer supplierId){
        LambdaQueryWrapper<AssetSupplier> qw = new LambdaQueryWrapper<>();
        qw.eq(AssetSupplier::getDelFlag,"0");
        qw.eq(AssetSupplier::getSupplierId,supplierId);
        AssetSupplier assetSupplier = service.getOne(qw);
        AssetSupplierVo assetSupplierVo = SupplierMapping.INSTANCE.to(assetSupplier);
        return assetSupplierVo == null ? R.fail("没有数据") : R.ok(assetSupplierVo, "查询成功");
    }

    /**
     * 分页查列表
     * @param query
     * @param pageQuery
     * @return
     */
    @ApiOperation("分页查供应商列表")
    @GetMapping("/list")
    public TableDataInfo list(@Validated AssetSupplierQuery query, @Validated PageQuery pageQuery) {
        Page<AssetSupplier> assetSupplierPage = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        LambdaQueryWrapper<AssetSupplier> qw = new LambdaQueryWrapper<>();
        qw.like(query.getSupplierName()!=null,AssetSupplier::getSupplierName,query.getSupplierName());
        qw.like(query.getType()!=null,AssetSupplier::getType,query.getType());
        qw.eq(AssetSupplier::getDelFlag,"0");
        qw.orderByDesc(AssetSupplier::getCreateTime);
        Page<AssetSupplier> page = service.page(assetSupplierPage, qw);
        long total = page.getTotal();
        List<AssetSupplier> records = page.getRecords();
        List<AssetSupplierListVo> rows=SupplierMapping.INSTANCE.to(records);


        TableDataInfo rspData = new TableDataInfo();
        rspData.setTotal(total);
        rspData.setRows(rows);
        rspData.setCode(HttpStatus.SUCCESS);
        rspData.setMsg("查询成功");

        return rspData;
    }

    /**
     * 添加供应商
     * @param create
     * @return
     */
    @ApiOperation("添加供应商")
    @PostMapping
    public R<?> create(@RequestBody @Validated AssetSupplierCreate create){
//判断供应商是否已存在
        LambdaQueryWrapper<AssetSupplier> qw = new LambdaQueryWrapper<>();
        qw.eq(AssetSupplier::getDelFlag,"0");
        qw.eq(AssetSupplier::getSupplierName,create.getSupplierName());
        AssetSupplier one = service.getOne(qw);
        if(one!=null){
            return R.fail("供应商已存在");
        }
        AssetSupplier assetSupplier = SupplierMapping.INSTANCE.to(create);
        boolean save = service.save(assetSupplier);

        return toR(save);
    }

    /**
     * 修改供应商
     * @param update
     * @return
     */
    @ApiOperation("修改供应商")
    @PutMapping
    public R<?> update(@RequestBody @Validated AssetSupplierUpdate update){

        AssetSupplier assetSupplier = SupplierMapping.INSTANCE.to(update);
        assetSupplier.setSupplierId(update.getSupplierId());
        boolean save = service.updateById(assetSupplier);
        return toR(save);

    }

    /**
     * 批量删除供应商
     * @param supplierIds
     * @return
     */
    @ApiOperation("批量删除供应商")
    @DeleteMapping("/{supplierIds}")
    public R<?> delete(@PathVariable List<Integer> supplierIds) {
        LambdaUpdateWrapper<AssetSupplier> uw = new LambdaUpdateWrapper<>();
        LambdaQueryWrapper<AssetPurchase> qw = new LambdaQueryWrapper<>();
        qw.in(AssetPurchase::getSupplierId,supplierIds);
        List<AssetPurchase> list = assetPurchaseService.list(qw);//根据供应商ID获取采购表数据
        if (!list.isEmpty()){
            return R.fail("采购表中存在正在使用的供应商，无法删除");
        }
        uw.in(AssetSupplier::getSupplierId, supplierIds);
        uw.set(AssetSupplier::getDelFlag, "2");
        boolean delete = service.update(uw);

        return toR(delete);

    }

    /**
     * 导出供应商
     * @param response
     * @param query
     * @param pageQuery
     */
    @ApiOperation("导出供应商数据")
    @PostMapping("/export")
    public void export(HttpServletResponse response, @Validated AssetSupplierQuery query, @Validated PageQuery pageQuery) {
            // 2. 调用 Service 查询要导出的数据
            Page<AssetSupplier> assetSupplierPage = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
            LambdaQueryWrapper<AssetSupplier> qw = new LambdaQueryWrapper<>();
            qw.like(query.getSupplierName()!=null,AssetSupplier::getSupplierName,query.getSupplierName());
            qw.like(query.getType()!=null,AssetSupplier::getType,query.getType());
            qw.eq(AssetSupplier::getDelFlag,"0");
            Page<AssetSupplier> page = service.page(assetSupplierPage, qw);
            long total = page.getTotal();
            List<AssetSupplier> records = page.getRecords();
            List<AssetSupplierexportVo> rows=SupplierMapping.INSTANCE.expor(records);

            // 3. 使用 RuoYi 封装的 ExcelUtil 导出到输出流
            ExcelUtil<AssetSupplierexportVo> util = new ExcelUtil<AssetSupplierexportVo>(AssetSupplierexportVo.class);
            util.exportExcel(response, rows, "供应商数据");
    }
}
