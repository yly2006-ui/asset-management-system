package com.ruoyi.asset.mapping;

import com.ruoyi.asset.domain.entity.AssetDetail;
import com.ruoyi.asset.domain.vo.Purchase.AssetDetailByPurchaseVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
@Mapper
public interface AssetDetailMapping {


    AssetDetailMapping INSTANCE = Mappers.getMapper(AssetDetailMapping.class);


    AssetDetail toDetail(AssetDetailByPurchaseVo assetDetailByPurchase);

}
