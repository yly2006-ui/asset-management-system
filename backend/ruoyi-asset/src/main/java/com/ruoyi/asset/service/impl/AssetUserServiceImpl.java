package com.ruoyi.asset.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.asset.domain.entity.AssetUser;
import com.ruoyi.asset.mapper.AssetUserMapper;
import com.ruoyi.asset.service.IAssetUserService;
import org.springframework.stereotype.Service;

@Service
public class AssetUserServiceImpl extends ServiceImpl<AssetUserMapper, AssetUser> implements IAssetUserService {
}
