package com.ruoyi.asset.mapping;

import com.ruoyi.asset.domain.entity.AssetCategory;
import com.ruoyi.asset.domain.entity.AssetSupplier;
import com.ruoyi.asset.domain.entity.AssetWarehouse;
import com.ruoyi.asset.domain.param.update.AssetCategoryUpdate;
import com.ruoyi.asset.domain.quey.AssetCategoryCreate;
import com.ruoyi.asset.domain.vo.AssetCategoryAndAssetSupplierListVo;
import com.ruoyi.asset.domain.vo.AssetCategoryAndWarehouseListVo;
import com.ruoyi.asset.domain.vo.AssetCategoryDtl;
import com.ruoyi.asset.domain.vo.AssetCategoryListVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CategoryMapping {
    CategoryMapping INSTANCE = Mappers.getMapper(CategoryMapping.class);
    //分页查询资产单位列表
    List<AssetCategoryListVo> toAssetCategoryVo(List<AssetCategory> assetCategories);

    //创建资产单位
    AssetCategory toCreate (AssetCategoryCreate assetCategoryCreate);
    //修改资产单位
    AssetCategory toUpdate (AssetCategoryUpdate assetCategoryUpdate);
    //班级详情
    AssetCategoryDtl toDtl (AssetCategory assetCategory);
    //导入供应商
    List<AssetCategoryAndAssetSupplierListVo> toSupplier (List<AssetSupplier> assetSuppliers);
    //下拉框仓库
    List<AssetCategoryAndWarehouseListVo> toWarehouse (List<AssetWarehouse> assetWarehouses);
}
