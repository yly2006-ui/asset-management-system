package com.ruoyi.asset.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class AssetSupplierListVo {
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
    @ApiModelProperty("行政区")
    private String adm;
    @ApiModelProperty("备注")
    private String remark;
    @ApiModelProperty("状态（0停用 1正常）")
    private Long status;


}
