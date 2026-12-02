package com.ruoyi.asset.domain.param.create;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

@Data
@ApiModel("添加供应商参数")
public class AssetSupplierCreate {
    @NotBlank(message = "供应商名称不能为空")
    @ApiModelProperty(value = "供应商名称",required = true)
    private String supplierName;
    @ApiModelProperty("供应商类型（0设备 1资产）")
    @Pattern(regexp = "^0|1$", message = "类型只能0或1")
    private String type;//类型
    @ApiModelProperty("供应商链接")
    private String Link;//链接
    @ApiModelProperty("地址")
    private String address;
    @ApiModelProperty("电话")
    private String phone;
    @ApiModelProperty("备注")
    private String remark;
    @ApiModelProperty("行政区")
    private String adm;
    @Max(value = 1, message = "最大只能为1,1为正常")
    @Min(value = 0, message = "最小只能为0,0为停用")
    @ApiModelProperty(value = "状态（1正常 0停用）",example="状态")
    private Long status;
}
