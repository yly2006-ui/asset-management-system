package com.ruoyi.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.pagehelper.util.StringUtil;
import com.ruoyi.asset.domain.entity.*;
import com.ruoyi.asset.domain.param.update.AssetCategoryUpdate;
import com.ruoyi.asset.domain.quey.AssetCategoryCreate;
import com.ruoyi.asset.domain.quey.AssetCategoryQuery;
import com.ruoyi.asset.domain.quey.PageQuery;
import com.ruoyi.asset.domain.vo.*;
import com.ruoyi.asset.mapping.CategoryMapping;
import com.ruoyi.asset.mapping.UnitMapping;
import com.ruoyi.asset.service.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
@Slf4j
@Api(tags = "资产品类管理")
@RestController
@RequestMapping("/assetCategory")
public class AssetCategoryController extends BaseController {

    @Autowired
    private IAssetCategoryService assetCategoryService;
    @Autowired
    private IAssetSupplierService assetSupplierService;
    @Autowired
    private IAssetWarehouseService assetWarehouseService;
    @Autowired
    private IAssetUnitService assetUnitService;
    @Autowired
    private IAssetPurchaseService assetPurchaseService;

    @GetMapping("/list")
    @ApiOperation("分页查询资产品类列表")
    public TableDataInfo<List<AssetCategoryListVo>> list(AssetCategoryQuery assetCategoryQuery,
                                                         @Validated PageQuery pageQuery) {

        LambdaQueryWrapper<AssetCategory> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(assetCategoryQuery.getCategoryType()),
                        AssetCategory::getCategoryType, assetCategoryQuery.getCategoryType())
                .like(StringUtils.isNotBlank(assetCategoryQuery.getName()),
                        AssetCategory::getCategoryName, assetCategoryQuery.getName())
                .eq(AssetCategory::getDelFlag, Constants.NORMAL)
                .orderByDesc(AssetCategory::getCreateTime);

        Page<AssetCategory> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        Page<AssetCategory> result = assetCategoryService.page(page, queryWrapper);

        List<AssetCategoryListVo> assetCategoryListVoList = CategoryMapping.INSTANCE.toAssetCategoryVo(result.getRecords());
        return getDataTable(assetCategoryListVoList, result.getTotal());
    }



    @PostMapping
    @ApiOperation("新增资产品类")
    public R categoryInsert(@RequestBody AssetCategoryCreate assetCategoryCreate){
        LambdaQueryWrapper<AssetCategory> lambdaQueryWrapper = new LambdaQueryWrapper<>();

        lambdaQueryWrapper
                .eq(AssetCategory::getCategoryName, assetCategoryCreate.getCategoryName())
                .eq(AssetCategory::getCategoryType, assetCategoryCreate.getCategoryType())
                .eq(AssetCategory::getModel, assetCategoryCreate.getModel());

        AssetCategory existing = assetCategoryService.getOne(lambdaQueryWrapper);
        if (existing != null) {
            return R.fail("已存在添加的资产品类，请勿重复添加");
        }
        AssetCategory create = CategoryMapping.INSTANCE.toCreate(assetCategoryCreate);

        int saveSuccess = assetCategoryService.insert(create);
        if (saveSuccess<0) {
            return R.fail("新增失败");
        }
        String s = "ZC" + create.getCategoryId();
        create.setCategoryCode(s);
        boolean b = assetCategoryService.updateById(create);
        return toR(b);
    }

    @GetMapping("/dtl/{categoryId}")
    @ApiOperation("查询资产品类详情")
    public R<AssetCategoryDtl> categoryDtl(@PathVariable Long categoryId){
        AssetCategoryDtl dtl = CategoryMapping.INSTANCE.toDtl(assetCategoryService.getById(categoryId));
        if (dtl!=null){
            return R.ok(dtl);
        }
            return R.fail("不存在此品类");
    }

    @PutMapping
    @ApiOperation("修改资产品类")
    public R categoryUpdate(@RequestBody AssetCategoryUpdate assetCategoryUpdate){

        AssetCategory update = CategoryMapping.INSTANCE.toUpdate(assetCategoryUpdate);
        int assetCategory = assetCategoryService.update(update);
        return toR(assetCategory);
    }


    @ApiOperation("删除资产品类")
    @DeleteMapping("/batch/{categoryIds}")
    public R deleteUnit(@PathVariable("categoryIds") @ApiParam(value = "要删除的资产品类ID列表用逗号分隔如：1,2,3",
                            example = "1,2,3")
                            List<Long> categoryIds){

        List<AssetCategory> assetCategories = assetCategoryService.listByIds(categoryIds);
        //创一个集合用来存储数据库中的资产品类id
        List<Long> exitList = new ArrayList<>();
        for (AssetCategory assetCategory : assetCategories) {
            exitList.add(assetCategory.getCategoryId());
        }
        //创一个集合用来存储数据库中不存在的资产品类id
        List<Long> notexitList = new ArrayList<>();
        for (Long categoryId : categoryIds) {
            if (!exitList.contains(categoryId)){
                notexitList.add(categoryId);
            }
        }
        if (!notexitList.isEmpty()){
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < notexitList.size(); i++) {
                if (i > 0) {
                    sb.append("、");
                }
                sb.append(notexitList.get(i));
            }
            return R.fail("资产品类ID " + sb + " 不存在，请重新删除");
        }

        LambdaQueryWrapper<AssetPurchase> lwq  =new LambdaQueryWrapper<>();
        lwq.in(AssetPurchase::getCategoryId,categoryIds);
        List<AssetPurchase> list = assetPurchaseService.list(lwq);
        // 查询所有的品类id
        List<Long> AssetcategoryIds = new ArrayList<>();
        for (AssetPurchase assetPurchase : list) {
            AssetcategoryIds.add(assetPurchase.getCategoryId());
        }
        //查询使用的品类id
        List<Long>useCategoryIds = new ArrayList<>();
        for (Long categoryId : categoryIds) {
            if (AssetcategoryIds.contains(categoryId))
                useCategoryIds.add(categoryId);
        }
        if (!useCategoryIds.isEmpty()){
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < useCategoryIds.size(); i++) {
                if (i > 0) {
                    sb.append("、");
                }
                sb.append(useCategoryIds.get(i));
            }
            return R.fail("资产采购正在使用删除的资产品类"+sb+"请重新删除");
        }

        boolean b = assetCategoryService.removeBatchByIds(categoryIds);
        return toR(b);
    }



    @ApiOperation("导出资产品类信息为 Excel")
    @Log(title = "资产品类", businessType = BusinessType.EXPORT) // 操作日志
    @GetMapping("/export")
    public void export(HttpServletResponse response) {

        List<AssetCategory> list = assetCategoryService.list();
        List<AssetCategoryListVo> assetCategoryListVos = CategoryMapping.INSTANCE.toAssetCategoryVo(list);

        ExcelUtil<AssetCategoryListVo> util = new ExcelUtil<>(AssetCategoryListVo.class);
        util.exportExcel(response, assetCategoryListVos, "资产品类数据");

    }

    @ApiOperation("导入供应商")
    @GetMapping("/supplier")
    public TableDataInfo<AssetCategoryAndAssetSupplierListVo> importSupplier(String name){
        LambdaQueryWrapper<AssetSupplier> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.like(StringUtil.isNotEmpty(name),AssetSupplier::getSupplierName,name);
        List<AssetSupplier> list = assetSupplierService.list(lambdaQueryWrapper);
        List<AssetCategoryAndAssetSupplierListVo> toImport = CategoryMapping.INSTANCE.toSupplier(list);
        return getDataTable(toImport);
    }

    @ApiOperation("查询仓库名称信息列表")
    @GetMapping("/warehouse")
    public TableDataInfo<AssetCategoryAndWarehouseListVo> importWarehouse(){
        LambdaQueryWrapper<AssetWarehouse> lqw = Wrappers.lambdaQuery();
        lqw.select(AssetWarehouse::getWarehouseId,AssetWarehouse::getWarehouseName);
        List<AssetWarehouse> list = assetWarehouseService.list(lqw);
        List<AssetCategoryAndWarehouseListVo> warehouse = CategoryMapping.INSTANCE.toWarehouse(list);
        return  getDataTable(warehouse);
    }

    @ApiOperation("查询计量单位名称信息列表")
    @GetMapping("/unitId")
    public TableDataInfo<AssetUnitNameListVo> importUnitId(){
        LambdaQueryWrapper<AssetUnit> lqw = Wrappers.lambdaQuery();
        lqw.select(AssetUnit::getUnitId,AssetUnit::getUnitName);
        List<AssetUnit> list = assetUnitService.list(lqw);
        List<AssetUnitNameListVo> select = UnitMapping.INSTANCE.select(list);
        return  getDataTable(select);
    }

    @ApiOperation("查询尺寸单位信息列表")
    @GetMapping("/sizeUnitId")
    public TableDataInfo<AssetUnitNameListVo> importsizeUnitId(){
        LambdaQueryWrapper<AssetUnit> lqw = Wrappers.lambdaQuery();
        lqw.select(AssetUnit::getUnitId,AssetUnit::getUnitName);
        List<AssetUnit> list = assetUnitService.list(lqw);
        List<AssetUnitNameListVo> select = UnitMapping.INSTANCE.select(list);
        return  getDataTable(select);
    }
}

