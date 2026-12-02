package com.ruoyi.asset.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.asset.domain.entity.AssetDetail;
import com.ruoyi.asset.domain.param.create.RepairCreate;
import com.ruoyi.asset.domain.vo.AssetDetailListVo;

public interface IAssetDetailService extends IService<AssetDetail> {
    Page<AssetDetailListVo> queryPage(Page<AssetDetailListVo> assetDetailListVoPage, QueryWrapper<?> qw);

    RepairCreate repair(Integer assetId);

}
