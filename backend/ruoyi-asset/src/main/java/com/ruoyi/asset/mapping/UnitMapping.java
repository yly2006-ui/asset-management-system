package com.ruoyi.asset.mapping;

import com.ruoyi.asset.domain.entity.AssetUnit;
import com.ruoyi.asset.domain.quey.AssetUnitCreate;
import com.ruoyi.asset.domain.quey.AssetUnitUpdate;
import com.ruoyi.asset.domain.vo.AssetUnitDtl;
import com.ruoyi.asset.domain.vo.AssetUnitNameListVo;
import com.ruoyi.asset.domain.vo.AssetUnitListVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
@Mapper
public interface UnitMapping {
    UnitMapping INSTANCE = Mappers.getMapper(UnitMapping.class);
    //分页查询资产单位列表
    List<AssetUnitListVo> toAssetUnitVo(List<AssetUnit> assetUnitList);

    //创建资产单位
    AssetUnit toCreate (AssetUnitCreate assetUnitCreate);
    //修改资产单位
    AssetUnit toUpdate (AssetUnitUpdate assetUnitUpdate);
    //班级详情
    AssetUnitDtl toDtl (AssetUnit assetUnit);


    //下拉框获取资产单位
    List<AssetUnitNameListVo> select(List<AssetUnit> assetUnitList);
}
