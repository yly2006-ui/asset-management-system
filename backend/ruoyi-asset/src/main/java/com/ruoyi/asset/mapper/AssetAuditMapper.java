package com.ruoyi.asset.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.asset.domain.entity.AssetAudit;
import com.ruoyi.asset.domain.entity.AssetPurchase;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AssetAuditMapper extends BaseMapper<AssetAudit> {
    /**
     * 根据ID查询审核信息并加锁
     * @param AuditId 审核ID
     * @return 审核信息
     */
    AssetAudit selectByIdForUpdate(@Param("AuditId") Long AuditId);





}
