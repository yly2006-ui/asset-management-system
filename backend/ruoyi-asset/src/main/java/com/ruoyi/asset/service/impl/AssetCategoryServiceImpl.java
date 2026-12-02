package com.ruoyi.asset.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.asset.domain.entity.AssetCategory;
import com.ruoyi.asset.domain.entity.AssetUnit;
import com.ruoyi.asset.mapper.AssetCategoryMapper;
import com.ruoyi.asset.mapper.AssetUnitMapper;
import com.ruoyi.asset.service.IAssetCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class AssetCategoryServiceImpl extends ServiceImpl<AssetCategoryMapper, AssetCategory> implements IAssetCategoryService {
    @Autowired
    private AssetUnitMapper assetUnitMapper;
    @Autowired
    private AssetCategoryMapper assetCategoryMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insert(AssetCategory assetCategory) {
        // 判断计量单位是否存在
        if (assetCategory.getUnitId() != null) {
            LambdaQueryWrapper<AssetUnit> unitQuery = new LambdaQueryWrapper<>();
            unitQuery.eq(AssetUnit::getUnitId, assetCategory.getUnitId());
            AssetUnit assetUnit = assetUnitMapper.selectOne(unitQuery);
            if (assetUnit == null) {
                throw new RuntimeException("不存在此计量单位");
            }
        }

        // 判断尺寸单位是否存在
        if (assetCategory.getSizeUnitId() != null) {
            LambdaQueryWrapper<AssetUnit> sizeUnitQuery = new LambdaQueryWrapper<>();
            sizeUnitQuery.eq(AssetUnit::getUnitId, assetCategory.getSizeUnitId());
            AssetUnit sizeUnit = assetUnitMapper.selectOne(sizeUnitQuery);
            if (sizeUnit == null) {
                throw new RuntimeException("不存在此尺寸单位");
            }
        }
        int insert = assetCategoryMapper.insert(assetCategory);
        if (insert<0) {
            throw new RuntimeException("新增资产品类失败");
        }

        return insert;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int update(AssetCategory assetCategory) {
        //判断品类是否存在
        AssetCategory category = assetCategoryMapper.selectById(assetCategory.getCategoryId());
        if (category==null){
            throw  new RuntimeException("不存在此资产品类");
        }
        // 判断计量单位是否存在
        if (assetCategory.getUnitId() != null) {
            LambdaQueryWrapper<AssetUnit> unitQuery = new LambdaQueryWrapper<>();
            unitQuery.eq(AssetUnit::getUnitId, assetCategory.getUnitId());
            AssetUnit assetUnit = assetUnitMapper.selectOne(unitQuery);
            if (assetUnit == null) {
                throw new RuntimeException("不存在此计量单位");
            }
        }

        // 判断尺寸单位是否存在
        if (assetCategory.getSizeUnitId() != null) {
            LambdaQueryWrapper<AssetUnit> sizeUnitQuery = new LambdaQueryWrapper<>();
            sizeUnitQuery.eq(AssetUnit::getUnitId, assetCategory.getSizeUnitId());
            AssetUnit sizeUnit = assetUnitMapper.selectOne(sizeUnitQuery);
            if (sizeUnit == null) {
                throw new RuntimeException("不存在此尺寸单位");
            }
        }

        int i = assetCategoryMapper.updateById(assetCategory);
        if (i<0) {
            throw new RuntimeException("修改资产品类失败");
        }

        return i;
    }
}
