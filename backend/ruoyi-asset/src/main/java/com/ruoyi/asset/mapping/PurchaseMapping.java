package com.ruoyi.asset.mapping;

import com.ruoyi.asset.domain.entity.AssetPurchase;
import com.ruoyi.asset.domain.quey.AssetPurchaseUpdataQuery;
import com.ruoyi.asset.domain.vo.Purchase.AssetPurchaseInsertVo;
import com.ruoyi.asset.domain.vo.Purchase.AssetPurchaseUpdataVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
@Mapper
public interface PurchaseMapping {
    PurchaseMapping INSTANCE = Mappers.getMapper(PurchaseMapping.class);

    /**
     *   新增 方法的 对象转换
     * @param assetPurchaseInsertVo
     * @return
     */
    AssetPurchase toInsert(AssetPurchaseInsertVo assetPurchaseInsertVo);

    /**
     *    修改 方法的对象转换
     * @param assetPurchaseUpdataQuery
     * @return
     */
    AssetPurchase toUpdata(AssetPurchaseUpdataQuery assetPurchaseUpdataQuery);

}
