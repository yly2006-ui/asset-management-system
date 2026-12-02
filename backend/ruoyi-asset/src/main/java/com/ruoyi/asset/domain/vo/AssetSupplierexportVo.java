package com.ruoyi.asset.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class AssetSupplierexportVo {
    @Excel(name ="供应商ID" )
    @ApiModelProperty("供应商ID")
    private Long supplierId;
    @Excel(name ="供应商名称" )
    @ApiModelProperty("供应商名称")
    private String supplierName;
    @Excel(name ="供应商类型" )
    @ApiModelProperty("供应商类型")
    private String type;//类型
    @Excel(name ="供应商链接" )
    @ApiModelProperty("供应商链接")
    private String Link;//链接
    @Excel(name ="地址" )
    @ApiModelProperty("地址")
    private String address;
    @Excel(name ="电话" )
    @ApiModelProperty("电话")
    private String phone;
    @Excel(name ="行政区" )
    @ApiModelProperty("行政区")
    private String adm;
    @Excel(name ="备注" )
    @ApiModelProperty("备注")
    private String remark;
    @Excel(name ="状态",readConverterExp = "0=停用,1=正常")
    @ApiModelProperty("状态（0停用 1正常）")
    private Long status;
    @Excel(name = "创建时间",dateFormat = "yyyy-MM-dd")
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    @ApiModelProperty("更新时间")
    @Excel(name = "更新时间",dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
    @Excel(name = "创建者")
    @ApiModelProperty("创建者")
    private String createBy;
    @Excel(name = "更新者")
    @ApiModelProperty("更新者")
    private String updateBy;

}
