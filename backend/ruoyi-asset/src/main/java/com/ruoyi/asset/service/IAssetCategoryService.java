package com.ruoyi.asset.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.asset.domain.entity.AssetCategory;

public interface IAssetCategoryService extends IService<AssetCategory> {

    //新增资产品类
    int insert(AssetCategory assetCategory);

    //修改资产品类
    int update(AssetCategory assetCategory);



}
