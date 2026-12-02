package com.ruoyi.asset.mapping;

import com.ruoyi.asset.domain.entity.AssetSupplier;
import com.ruoyi.asset.domain.param.create.AssetSupplierCreate;
import com.ruoyi.asset.domain.param.update.AssetSupplierUpdate;
import com.ruoyi.asset.domain.vo.AssetSupplierListVo;
import com.ruoyi.asset.domain.vo.AssetSupplierVo;
import com.ruoyi.asset.domain.vo.AssetSupplierexportVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SupplierMapping {
    SupplierMapping INSTANCE = Mappers.getMapper(SupplierMapping.class);
    AssetSupplier to(AssetSupplierCreate create);

    AssetSupplier to(AssetSupplierUpdate update);
    AssetSupplierVo to(AssetSupplier assetSupplier);
    List<AssetSupplierListVo> to(List<AssetSupplier> assetSuppliers);
    List<AssetSupplierexportVo> expor(List<AssetSupplier> assetSuppliers);


}
