package com.ruoyi.asset.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.asset.domain.entity.AssetPurchase;
import com.ruoyi.asset.domain.vo.Purchase.AssetPurchaseExportList;
import com.ruoyi.asset.domain.vo.Purchase.AssetPurchaseListVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface AssetPurchaseMapper extends BaseMapper<AssetPurchase> {

    Page<AssetPurchaseListVo> getPageList(@Param("page")Page<AssetPurchaseListVo> page,
                                          @Param(Constants.WRAPPER) Wrapper<AssetPurchase> wrapper);




    List<AssetPurchaseExportList>  getLists(@Param("purchaseIds") List<Long> purchaseIds);


    AssetPurchaseListVo getDetail(Long purchaseId);

    /**
     * 根据ID查询采购信息并加锁
     * @param PurchaseId 采购ID
     * @return 采购信息
     */
    AssetPurchase selectByIdForUpdate(@Param("PurchaseId") Long PurchaseId);

}
