package com.ruoyi.asset.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.asset.domain.entity.AssetWarehouse;
import com.ruoyi.asset.domain.quey.AssetWarehouseDetail;
import com.ruoyi.asset.domain.vo.Warehouse.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
@Mapper
public interface AssetWarehouseMapper extends BaseMapper<AssetWarehouse> {
    /**
     * 分页查询 仓库信息
     * @return
     *
     */
    Page<AssetWarehouseListVo> getPageLists(@Param("page")Page<AssetWarehouseListVo> page,
                                            @Param(Constants.WRAPPER)Wrapper<AssetWarehouse> wrapper);

    /**
     *  新增资产仓库方法 下的选择管理员
     * @return
     */
    List<AssetWarehouseByManagerVo> getManager(Long userId);


    AssetWarehouseDetail  selectByID(Long warehouseId);

    // 查询用于导出的仓库列表
    List<AssetWarehouseExportVo> selectExportList(@Param("purchaseIds")  List<Long> warehouseIds);





}
