package com.ruoyi.asset.domain.vo.Purchase;

import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel("资产采购 的 导出信息对象")
@Data
public class AssetPurchaseExportList {

    @ApiModelProperty(value = "采购Id")
    @Excel(name = "采购ID")
    private Long purchaseId;

    @ApiModelProperty(value = "采购单号")
    @Excel(name = "采购单号")
    private String purchaseNo;
    @ApiModelProperty(value = "资产名称")
    @Excel(name = "资产名称")
    private String assetName;

    @ApiModelProperty(value = "供应商ID")
    @Excel(name = "供应商ID")
    private long supplierId;

    @ApiModelProperty(value = "采购数量")
    @Excel(name = "采购数量")
    private long purchaseNumber;

    @ApiModelProperty(value = "可入库数量")
    @Excel(name = "可入库数量")
    private long storageNumber;

    @ApiModelProperty(value = "材料")
    @Excel(name = "材料")
    private String material;
    @ApiModelProperty(value = "尺寸")
    @Excel(name = "尺寸")
    private String size;
    @ApiModelProperty(value = "资产单位名称")
    @Excel(name = "资产单位名称")
    private String  unitName;
    @ApiModelProperty(value = "采购价")
    @Excel(name = "采购价")
    private String purchasePrice;
    @ApiModelProperty(value = "销售价")
    @Excel(name = "销售价")
    private Double salePrice;
    @ApiModelProperty(value = "规格")
    @Excel(name = "规格")
    private String specification;


    @ApiModelProperty(value = "审核状态 ")
    @Excel(name = "审核状态" ,readConverterExp = "0=未审核,1=已审核")
    private String auditStatus;
    @ApiModelProperty(value = "提交状态")
    @Excel(name = "提交状态", readConverterExp = "0=未提交,1=已提交, 2 = 退回提交")
    private String submissionStatus;
    @ApiModelProperty(value = "入库状态 ")
    @Excel(name = "入库状态" ,readConverterExp = "0=未入库,1=已入库,2=退回入库")
    private String storageStatus;

}
