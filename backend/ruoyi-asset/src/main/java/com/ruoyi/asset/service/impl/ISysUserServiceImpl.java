package com.ruoyi.asset.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.ruoyi.asset.domain.entity.SysUsers;
import com.ruoyi.asset.mapper.SysUsersMapper;

import com.ruoyi.asset.service.ISysUserService;
import org.springframework.stereotype.Service;

@Service
public class ISysUserServiceImpl extends ServiceImpl<SysUsersMapper, SysUsers> implements ISysUserService {
}
