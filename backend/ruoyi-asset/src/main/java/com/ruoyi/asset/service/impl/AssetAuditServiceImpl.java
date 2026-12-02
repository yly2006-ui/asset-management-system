package com.ruoyi.asset.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.asset.domain.entity.AssetAudit;
import com.ruoyi.asset.domain.entity.AssetPurchase;
import com.ruoyi.asset.mapper.AssetAuditMapper;
import com.ruoyi.asset.mapper.AssetPurchaseMapper;
import com.ruoyi.asset.service.IAssetAuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AssetAuditServiceImpl extends ServiceImpl<AssetAuditMapper, AssetAudit> implements IAssetAuditService {
    @Autowired
    AssetAuditMapper assetAuditMapper;
    @Autowired
    AssetPurchaseMapper assetPurchaseMapper;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public int pass(Long AuditId) {
        AssetAudit assetAudit = assetAuditMapper.selectByIdForUpdate(AuditId);
        if (assetAudit==null){
             throw new RuntimeException("不存在审核信息");
        }
        if (assetAudit.getAuditStatus().equals("2")){
            throw new RuntimeException("审核已退回，需重新提交");
        }
        if (assetAudit.getAuditStatus().equals("1")){
            throw new RuntimeException("审核已通过，无需再次审核");
        }
        assetAudit.setAuditStatus("1");
        assetAuditMapper.updateById(assetAudit);
        AssetPurchase assetPurchase = assetPurchaseMapper.selectByIdForUpdate(assetAudit.getPurchaseId());
        if (assetPurchase==null){
            throw new RuntimeException("不存在采购信息");
        }
        assetPurchase.setAuditStatus("1");
        int i = assetPurchaseMapper.updateById(assetPurchase);
        return i;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public int back(Long AuditId) {
        AssetAudit assetAudit = assetAuditMapper.selectByIdForUpdate(AuditId);
        if (assetAudit == null) {
            throw new RuntimeException("不存在审核信息");
        }

        if (assetAudit.getAuditStatus().equals("1")){
            throw new RuntimeException("审核已通过，无法退回");
        }
        if (assetAudit.getAuditStatus().equals("2")){
            throw new RuntimeException("已审核不通过，请勿重复审核");
        }
        assetAudit.setAuditStatus("2");
        assetAuditMapper.updateById(assetAudit);

        AssetPurchase assetPurchase = assetPurchaseMapper.selectByIdForUpdate(assetAudit.getPurchaseId());
        if (assetPurchase == null) {
            throw new RuntimeException("采购记录不存在");
        }
        assetPurchase.setAuditStatus("0");
        int i = assetPurchaseMapper.updateById(assetPurchase);
        return i;

    }
}


