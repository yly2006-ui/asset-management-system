package com.ruoyi.asset.controller;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.asset.domain.entity.AssetCategory;
import com.ruoyi.asset.domain.entity.AssetUnit;
import com.ruoyi.asset.domain.quey.AssetUnitCreate;
import com.ruoyi.asset.domain.quey.AssetUnitPageQuery;
import com.ruoyi.asset.domain.quey.AssetUnitUpdate;
import com.ruoyi.asset.domain.quey.PageQuery;
import com.ruoyi.asset.domain.vo.AssetUnitDtl;
import com.ruoyi.asset.domain.vo.AssetUnitListVo;
import com.ruoyi.asset.mapping.UnitMapping;
import com.ruoyi.asset.service.IAssetCategoryService;
import com.ruoyi.asset.service.IAssetUnitService;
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
@Api(tags = "资产单位管理")
@RestController
@RequestMapping("/assetUnit")
    public class AssetUnitController extends BaseController {
    @Autowired
    private IAssetUnitService assetUnitService;
    @Autowired
    private IAssetCategoryService assetCategoryService;
    @GetMapping("/list")
    @ApiOperation("分页查询资产单位列表")
    public TableDataInfo<List<AssetUnitListVo>> list(@Validated AssetUnitPageQuery assetUnitPageQuery) {
            LambdaQueryWrapper<AssetUnit> lqw = new LambdaQueryWrapper<>();
            lqw.like(StringUtils.isNotEmpty(assetUnitPageQuery.getUnitName()),
                            AssetUnit::getUnitName, assetUnitPageQuery.getUnitName())
                    .eq(AssetUnit::getDelFlag, Constants.NORMAL)
                    .orderByDesc(AssetUnit::getCreateTime);

            Page<AssetUnit> page = new Page<>(assetUnitPageQuery.getPageNum(),assetUnitPageQuery.getPageSize());
            Page<AssetUnit> assetUnitPage = assetUnitService.page(page, lqw);
            List<AssetUnit> records = assetUnitPage.getRecords();
            List<AssetUnitListVo> assetUnitListVo = UnitMapping.INSTANCE.toAssetUnitVo(records);
            return getDataTable(assetUnitListVo,assetUnitPage.getTotal());
        }


    @ApiOperation("新增资产单位")
    @PostMapping
    public R insertUnit(@RequestBody AssetUnitCreate assetUnitCreate){
        LambdaQueryWrapper<AssetUnit> lambdaQueryWrapper=new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(AssetUnit::getUnitName,assetUnitCreate.getUnitName());

        AssetUnit one = assetUnitService.getOne(lambdaQueryWrapper);
        if (one!=null){
            return R.fail("新增资产单位已存在");
        }
        AssetUnit create = UnitMapping.INSTANCE.toCreate(assetUnitCreate);
        boolean saveSuccess = assetUnitService.save(create);
        if (!saveSuccess) {
            return R.fail("新增失败");
        }
        String unitCode = "DW" + create.getUnitId();
        create.setUnitCode(unitCode);

        boolean b = assetUnitService.updateById(create);
        return toR(b);
    }


    @ApiOperation("查询资产单位详情")
    @GetMapping("/dtl/{unitId}")
    public R<AssetUnitDtl> selectById(@PathVariable  @ApiParam(value = "资产ID")Long unitId){
        AssetUnitDtl dtl = UnitMapping.INSTANCE.toDtl(assetUnitService.getById(unitId));
         if (dtl!=null){
            return R.ok(dtl);
        }
        return R.fail("不存在此单位");
    }


    @ApiOperation("修改资产单位")
    @PutMapping
    public R updateUnit(@RequestBody AssetUnitUpdate assetUnitUpdate){
        LambdaQueryWrapper<AssetUnit> lambdaQueryWrapper=new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(AssetUnit::getUnitName,assetUnitUpdate.getUnitName());
        lambdaQueryWrapper.ne(AssetUnit::getUnitId, assetUnitUpdate.getUnitId());

        AssetUnit one = assetUnitService.getOne(lambdaQueryWrapper);
        if (one!=null){
            return R.fail("修改的资产单位已存在");
        }
        AssetUnit update = UnitMapping.INSTANCE.toUpdate(assetUnitUpdate);
        boolean b = assetUnitService.updateById(update);
        return toR(b);
    }


    @ApiOperation("删除资产单位")
    @DeleteMapping("/batch/{unitIds}")
    public R deleteBatch(@PathVariable("unitIds") @ApiParam(value = "要删除的ID列表用逗号分隔如：1,2,3", example = "1,2,3")
                             List<Long> unitIds) {

        LambdaQueryWrapper<AssetCategory> lwq  =new LambdaQueryWrapper<>();
        lwq.in(AssetCategory::getUnitId,unitIds);
        List<AssetCategory> list = assetCategoryService.list(lwq);
        //传一个所有的单位id集合
        List<Long> assetUnitIds = new ArrayList<>();
        for (AssetCategory assetCategory : list) {
            assetUnitIds.add(assetCategory.getUnitId());
        }
        //创一个使用单位id的集合
        List<Long> useAssetUnitIds = new ArrayList<>();
        for (Long id : unitIds) {
            if (assetUnitIds.contains(id)){
                useAssetUnitIds.add(id);
            }
        }
            if (!useAssetUnitIds.isEmpty()){
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < useAssetUnitIds.size(); i++) {
                    if (i > 0) {
                        sb.append("、");
                    }
                    sb.append(useAssetUnitIds.get(i));
                }
            return R.fail("资产品类正在使用删除的资产单位"+sb+"请重新删除");
            }

        List<AssetUnit> assetUnits = assetUnitService.listByIds(unitIds);
        //创一个集合用来存储数据库中的资产单位id
        List<Long> exitList = new ArrayList<>();
        for (AssetUnit assetUnit : assetUnits) {
            exitList.add(assetUnit.getUnitId());
        }
        //创一个集合用来存储数据库中不存在的资产单位id
        List<Long> notexitList = new ArrayList<>();
        for (Long unitId : unitIds) {
            if (!exitList.contains(unitId)){
                notexitList.add(unitId);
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
            return R.fail("资产单位ID " + sb + " 不存在，请重新删除");
        }
        boolean success = assetUnitService.removeBatchByIds(unitIds);
        return toR(success);
        }


    @ApiOperation("导出资产单位信息为 Excel")
    @Log(title = "资产单位", businessType = BusinessType.EXPORT) // 操作日志
    @GetMapping("/export")
    public void export(HttpServletResponse response) {

            List<AssetUnit> list = assetUnitService.list();
            List<AssetUnitListVo> assetUnitVo = UnitMapping.INSTANCE.toAssetUnitVo(list);

            ExcelUtil<AssetUnitListVo> util = new ExcelUtil<>(AssetUnitListVo.class);
            util.exportExcel(response, assetUnitVo, "资产单位数据");

        }
    }










