package com.ruoyi.asset.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.asset.domain.entity.AssetDetail;
import com.ruoyi.asset.domain.param.create.RepairCreate;
import com.ruoyi.asset.domain.vo.AssetDetailListVo;
import com.ruoyi.asset.mapper.AssetDetailMapper;
import com.ruoyi.asset.service.IAssetDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AssetDetailServiceImpl extends ServiceImpl<AssetDetailMapper, AssetDetail> implements IAssetDetailService {

    @Autowired
    private AssetDetailMapper mapper;

    @Override
    public Page<AssetDetailListVo> queryPage(Page<AssetDetailListVo> assetDetailListVoPage, QueryWrapper<?> qw) {
        return mapper.queryPage(assetDetailListVoPage,qw);
    }

    @Override
    public RepairCreate repair(Integer assetId) {
        return mapper.repair(assetId);
    }

}
