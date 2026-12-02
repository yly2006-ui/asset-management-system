package com.ruoyi.asset.domain.param.update;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("修改供应商数据")
public class AssetSupplierUpdate {
    @ApiModelProperty(value = "供应商ID",required = true)
    @NotNull(message = "供应商ID不能为空")
    private Long supplierId;
    @NotBlank(message = "供应商名称不能为空")
    @ApiModelProperty(value = "供应商名称",required = true)
    private String supplierName;
    @ApiModelProperty("供应商类型")
    private String type;//类型
    @ApiModelProperty("供应商链接")
    private String link;//链接
    @ApiModelProperty("地址")
    private String address;
    @ApiModelProperty("电话")
    private String phone;
    @ApiModelProperty("备注")
    private String remark;
    @ApiModelProperty("行政区")
    private String adm;
    @ApiModelProperty(value = "状态（1正常 0停用）",example="状态")
    private Long status;
}
