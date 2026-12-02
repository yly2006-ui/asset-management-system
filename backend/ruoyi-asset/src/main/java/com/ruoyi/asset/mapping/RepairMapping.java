package com.ruoyi.asset.mapping;

import com.ruoyi.asset.domain.entity.AssetRepair;
import com.ruoyi.asset.domain.vo.AssetRepairListVo;
import com.ruoyi.asset.domain.vo.AssetRepairVo;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface RepairMapping {
    RepairMapping INSTANCE = Mappers.getMapper(RepairMapping.class);
    @Results({
            @Result(column ="repairId" ,property ="repairId" ),
            @Result(column ="assetId" ,property ="assetId" ),
            @Result(column ="assetName" ,property ="assetName" ),
            @Result(column ="type" ,property ="type" ),
            @Result(column ="reporterId" ,property ="reporterId" ),
            @Result(column ="reporter" ,property ="reporter" )
    })
    AssetRepairVo to(AssetRepair assetRepair);
    List<AssetRepairListVo> to(List<AssetRepair> assetRepair);


}
