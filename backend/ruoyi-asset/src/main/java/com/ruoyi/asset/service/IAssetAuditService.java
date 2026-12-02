package com.ruoyi.asset.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.asset.domain.entity.AssetAudit;

public interface IAssetAuditService extends IService<AssetAudit> {

    //审核通过
    int pass(Long id);

    //审核退回
    int back(Long id);
}
