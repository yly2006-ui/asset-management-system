package com.ruoyi.asset.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.asset.domain.entity.AssetWarehouse;
import com.ruoyi.asset.domain.quey.AssetWarehouseCreate;
import com.ruoyi.asset.domain.quey.AssetWarehouseDetail;
import com.ruoyi.asset.domain.quey.AssetWarehouseUpdata;
import com.ruoyi.asset.domain.quey.PageQuery;
import com.ruoyi.asset.domain.vo.Warehouse.*;

import java.util.List;

public interface IAssetWarehouseService extends IService<AssetWarehouse> {

    /**
     *    分页查询  资产仓库详情
     * @param pageQuery  分页条件
     * @param assetWarehouseSearchVo 检索条件
     * @return
     */
    Page<AssetWarehouseListVo> getPageLists(PageQuery pageQuery, AssetWarehouseSearchVo assetWarehouseSearchVo);

    /**
     *
     *  查询 管理员对象
     *
     * @return
     */
    List<AssetWarehouseByManagerVo> getManager(Long userId);

    /**
     *  新增功能
     * @param insert
     * @return
     */
    int insert(AssetWarehouse insert);

    /**
     *     编辑功能实现
     * @param update
     * @return
     */
    int updata(AssetWarehouse update);

    /**
     *    查询 资产仓库详情
     * @param warehouseId
     * @return
     */
    AssetWarehouseDetail selectByID(Long warehouseId);

    // 查询用于导出的仓库列表
    List<AssetWarehouseExportVo> getExportList(List<Long> warehouseIds);

}
