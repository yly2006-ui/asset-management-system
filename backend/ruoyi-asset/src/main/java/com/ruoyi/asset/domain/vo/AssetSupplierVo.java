package com.ruoyi.asset.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("供应商详情响应数据")
public class AssetSupplierVo {
    @ApiModelProperty("供应商ID")
    private Long supplierId;
    @ApiModelProperty("供应商名称")
    private String supplierName;
    @ApiModelProperty("供应商类型")
    private String type;//类型
    @ApiModelProperty("供应商链接")
    private String Link;//链接
    @ApiModelProperty("地址")
    private String address;
    @ApiModelProperty("电话")
    private String phone;

    @ApiModelProperty("备注")
    private String remark;
    @ApiModelProperty("状态")
    private Long status;
}







