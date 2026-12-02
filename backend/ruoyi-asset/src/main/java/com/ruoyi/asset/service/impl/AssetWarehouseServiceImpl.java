package com.ruoyi.asset.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.asset.domain.entity.AssetWarehouse;
import com.ruoyi.asset.domain.quey.AssetWarehouseCreate;
import com.ruoyi.asset.domain.quey.AssetWarehouseDetail;
import com.ruoyi.asset.domain.quey.AssetWarehouseUpdata;
import com.ruoyi.asset.domain.quey.PageQuery;
import com.ruoyi.asset.domain.vo.Warehouse.*;
import com.ruoyi.asset.mapper.AssetWarehouseMapper;
import com.ruoyi.asset.mapping.AssetWarehousemapping;
import com.ruoyi.asset.service.IAssetWarehouseService;
import com.ruoyi.common.utils.StringUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetWarehouseServiceImpl extends ServiceImpl<AssetWarehouseMapper, AssetWarehouse> implements IAssetWarehouseService {
    @Autowired
    private  AssetWarehouseMapper assetWarehouseMapper;


    @Override
    public Page<AssetWarehouseListVo> getPageLists(PageQuery pageQuery, AssetWarehouseSearchVo assetWarehouseSearchVo) {


        // 获取分页对象
        Page<AssetWarehouseListVo> page=new Page<>(pageQuery.getPageNum(),pageQuery.getPageSize());

        //获取构造器对象
        QueryWrapper<AssetWarehouse> qw= Wrappers.query();
        qw.like(StringUtils.isNotEmpty(assetWarehouseSearchVo.getWarehouseName()),"warehouse_name",
                assetWarehouseSearchVo.getWarehouseName());
        qw.like(StringUtils.isNotEmpty(assetWarehouseSearchVo.getManager()),"manager",
                assetWarehouseSearchVo.getManager());
        qw.eq("del_flag", 0);

        return assetWarehouseMapper.getPageLists(page, qw);


    }

    @Override
    public List<AssetWarehouseByManagerVo> getManager(Long userId) {
        return assetWarehouseMapper.getManager(userId);

    }

    /**
     *     新增方法 使用 uuid来实现 WarehouseCode 的唯一性
     * @param insert
     * @return
     */
    @Override
    public int insert(AssetWarehouse insert) {





        long now = System.currentTimeMillis();
        String timeSuffix = String.valueOf(now % 1000000); // 取后6位时间戳
        String random = RandomStringUtils.randomAlphanumeric(4).toUpperCase(); // 4位随机
        insert.setWarehouseCode("WH" + timeSuffix + random);

        return assetWarehouseMapper.insert(insert);

    }

    @Override
    public int updata(AssetWarehouse update) {



        return assetWarehouseMapper.updateById(update);

    }

    @Override
    public AssetWarehouseDetail selectByID(Long warehouseId) {
        return assetWarehouseMapper.selectByID(warehouseId);
    }

    @Override
    public List<AssetWarehouseExportVo> getExportList(List<Long> warehouseIds) {
        return assetWarehouseMapper.selectExportList(warehouseIds);
    }


}
