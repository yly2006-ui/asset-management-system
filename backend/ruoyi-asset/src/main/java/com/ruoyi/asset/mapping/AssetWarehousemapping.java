package com.ruoyi.asset.mapping;

import com.ruoyi.asset.domain.entity.AssetWarehouse;
import com.ruoyi.asset.domain.quey.AssetWarehouseCreate;
import com.ruoyi.asset.domain.quey.AssetWarehouseUpdata;
import com.ruoyi.asset.domain.vo.Warehouse.AssetWarehouseInsertByManagerVo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AssetWarehousemapping {
    AssetWarehousemapping INSTANCE = Mappers.getMapper(AssetWarehousemapping.class);



    AssetWarehouse toInsert(AssetWarehouseCreate assetWarehouseCreate);


    /**
     *    编辑对象
     * @param assetWarehouseUpdata
     * @return
     */
    @Mapping(source = "warehouseId", target = "warehouseId")
    AssetWarehouse toUpdate(AssetWarehouseUpdata assetWarehouseUpdata);


}
