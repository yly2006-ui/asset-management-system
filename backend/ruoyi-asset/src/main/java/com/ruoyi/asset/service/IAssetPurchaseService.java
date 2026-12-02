package com.ruoyi.asset.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.asset.domain.entity.AssetPurchase;
import com.ruoyi.asset.domain.quey.AssetPurchaseUpdataQuery;
import com.ruoyi.asset.domain.quey.PageQuery;
import com.ruoyi.asset.domain.vo.Purchase.*;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface IAssetPurchaseService extends IService<AssetPurchase> {

    /**
     *    分页查询  资产采购详情
     * @param pageQuery  分页条件
     * @param assetName 检索条件
     * @return
     */
    Page<AssetPurchaseListVo> getPageLists(PageQuery pageQuery, String assetName );

    /**
     *  新增功能 --- 通过 导入接口的实现
     * @param assetPurchaseInsertVo
     * @return
     */
    int insert(AssetPurchaseInsertVo assetPurchaseInsertVo);


    int updata(AssetPurchaseUpdataQuery assetPurchaseUpdataQuery);

    /**
     *     提交申请功能
     * @param purchaseId
     * @return
     */
    int submitApplication(Long purchaseId);


    /**
     *    入库功能实现
     * @param assetPurchaseWarehousing
     * @return
     */
    int warehosuingById(AssetPurchaseWarehousing assetPurchaseWarehousing);

    /**
     *    导出接口
     * @param purchaseIds
     * @return
     */
    List<AssetPurchaseExportList> getLists(@Param("purchaseIds") List<Long> purchaseIds);


    AssetPurchaseListVo getDetail(Long purchaseId);
}
