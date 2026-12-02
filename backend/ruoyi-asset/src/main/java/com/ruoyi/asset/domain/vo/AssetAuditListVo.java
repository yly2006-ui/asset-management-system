package com.ruoyi.asset.domain.vo;

import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "AssetAuditListVo", description = "资产审核响应类")
public class AssetAuditListVo {

  @Excel(name = "审核ID")
  @ApiModelProperty(value = "审核ID", example = "1")
  private Long auditId;

  @Excel(name = "审核状态", readConverterExp = "0=待审核,1=通过,2=退回")
  @ApiModelProperty(value = "审核状态（如0待审核、1通过、2退回）", example = "0")
  private String auditStatus;

  @Excel(name = "资产名称")
  @ApiModelProperty(value = "资产名称", example = "测试资产")
  private String auditName;

  @Excel(name = "提交状态", readConverterExp = "0=未提交,1=已提交")
  @ApiModelProperty(value = "提交状态（如0未提交1已提交）", example = "1")
  private String submissionStatus;

  @Excel(name = "入库状态", readConverterExp = "0=未入库,1=已入库")
  @ApiModelProperty(value = "入库状态（如0未入库、1已入库）", example = "0")
  private String storageStatus;

  @Excel(name = "资产价格")
  @ApiModelProperty(value = "资产价格", example = "1000.00")
  private Double price;

  @Excel(name = "资产数量及单位")
  @ApiModelProperty(value = "资产数量及单位", example = "1张")
  private String quantity;

  @Excel(name = "资产型号")
  @ApiModelProperty(value = "资产型号", example = "测试型号")
  private String model;

  @Excel(name = "资产规格")
  @ApiModelProperty(value = "资产规格", example = "测试规格")
  private String specification;
}