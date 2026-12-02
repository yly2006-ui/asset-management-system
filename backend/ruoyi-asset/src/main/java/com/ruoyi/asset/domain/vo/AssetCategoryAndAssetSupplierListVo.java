package com.ruoyi.asset.domain.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class AssetCategoryAndAssetSupplierListVo {
    @ApiModelProperty("供应商id")
    private Long supplierId;
    @ApiModelProperty("供应商名称")
    private String supplierName;
    @ApiModelProperty("供应商类型")
    private String type;
    @ApiModelProperty("地址")
    private String address;
    @ApiModelProperty("地狱地址")
    private String adm;
    @ApiModelProperty("备注")
    private String remark;

}
