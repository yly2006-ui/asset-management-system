package com.ruoyi.asset.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.asset.domain.entity.AssetDetail;
import com.ruoyi.asset.domain.param.create.RepairCreate;
import com.ruoyi.asset.domain.vo.AssetDetailListVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AssetDetailMapper extends BaseMapper<AssetDetail> {
    Page<AssetDetailListVo> queryPage(@Param("page")Page<AssetDetailListVo> assetDetailListVoPage,@Param(Constants.WRAPPER) QueryWrapper<?> qw);

    RepairCreate repair(Integer assetId);
}
