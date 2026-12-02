package com.ruoyi.asset.domain.vo.Purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel("资产采购 的 列表对象")
@Data
public class AssetPurchaseListVo {

    @ApiModelProperty(value = "采购Id")
    private Long purchaseId;
    @ApiModelProperty(value = "采购单号")
    private String purchaseNo;
    @ApiModelProperty(value = "资产名称")
    private String assetName;

    @ApiModelProperty(value = "供应商ID")
    private long supplierId;

    @ApiModelProperty(value = "采购数量")
    private long purchaseNumber;
    @ApiModelProperty(value = "可入库数量")
    private long storageNumber;

    @ApiModelProperty(value = "材料")
    private String material;
    @ApiModelProperty(value = "尺寸")
    private String size;
    @ApiModelProperty(value = "资产单位名称")
    private String  unitName;
    @ApiModelProperty(value = "采购价")
    private String purchasePrice;
    @ApiModelProperty(value = "销售价")
    private Double salePrice;
    @ApiModelProperty(value = "规格")
    private String specification;



    @ApiModelProperty(value = "审核状态（0未审核 1已审核）")
    private String auditStatus;
    @ApiModelProperty(value = "提交状态（0未提交 1已提交 2退回提交）")
    private String submissionStatus;
    @ApiModelProperty(value = "入库状态 (0未入库 1已入库 2退回入库)")
    private String storageStatus;


}
