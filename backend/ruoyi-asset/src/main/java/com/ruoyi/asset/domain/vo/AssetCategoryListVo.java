package com.ruoyi.asset.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Api(tags = "资产品类管理")
@ApiModel(value = "资产品类实体", description = "用于描述资产品类的基本信息")
@Data
public class AssetCategoryListVo {


    @Excel(name = "品类ID")
    @ApiModelProperty(value = "品类ID", example = "1", required = true)
    private Long categoryId;

    @Excel(name = "品类编码")
    @ApiModelProperty(value = "品类编码", example = "ZC001", required = true)
    private String categoryCode;

    @Excel(name = "品类名称")
    @ApiModelProperty(value = "品类名称", example = "办公设备", required = true)
    private String categoryName;

    @Excel(name = "型号")
    @ApiModelProperty(value = "型号", example = "Pro M2")
    private String model;

    @Excel(name = "规格")
    @ApiModelProperty(value = "规格", example = "16GB+512GB")
    private String specification;

    @Excel(name = "尺寸")
    @ApiModelProperty(value = "尺寸", example = "15.6")
    private String size;

    @Excel(name = "采购价")
    @ApiModelProperty(value = "采购价", example = "9999.00")
    private String purchasePrice;

    @Excel(name = "创建时间",dateFormat  = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "创建时间", example = "2025-10-28 10:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @Excel(name = "创建人")
    @ApiModelProperty(value = "创建人", example = "admin")
    private String createBy;

    @Excel(name = "物料照片")
    @ApiModelProperty(value = "物料照片", example = "pro/reesa/sasd")
    private String materialPhoto;



}
