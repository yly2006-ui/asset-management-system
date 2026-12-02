package com.ruoyi.asset.mapping;

import com.ruoyi.asset.domain.entity.AssetAudit;
import com.ruoyi.asset.domain.vo.AssetAuditListVo;
import com.ruoyi.asset.domain.vo.Purchase.AssetAuditByPurchaseVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface AuditMapping {
    AuditMapping INSTANCE = Mappers.getMapper(AuditMapping.class);
    //分页查询资产审核列表
    List<AssetAuditListVo> toAssetAuditVo(List<AssetAudit> assetAudits);

    // 提交审核
    AssetAudit byPurchase(AssetAuditByPurchaseVo assetAuditByPurchase);


}
