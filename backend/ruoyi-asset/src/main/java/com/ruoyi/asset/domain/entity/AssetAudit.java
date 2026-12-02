package com.ruoyi.asset.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "AssetAudit", description = "资产审核实体类")
public class AssetAudit {

  @TableId(type = IdType.AUTO) // 主键自增注解
  @ApiModelProperty(value = "审核ID", example = "1")
  private Long auditId;

  @ApiModelProperty(value = "采购ID（关联资产采购表）", example = "1001")
  private Long purchaseId;

  @ApiModelProperty(value = "审核状态（如待审核、通过、退回）", example = "待审核")
  private String auditStatus;

  @ApiModelProperty(value = "删除标志（0未删除 1已删除）", example = "0")
  private Long delFlag;

  @ApiModelProperty(value = "资产名称", example = "测试资产")
  private String auditName;

  @ApiModelProperty(value = "提交状态（如0未提交，1已提交）", example = "1已提交")
  private String submissionStatus;

  @ApiModelProperty(value = "入库状态（如0未入库、1已入库）", example = "0未入库")
  private String storageStatus;

  @ApiModelProperty(value = "资产价格", example = "1000.00")
  private Double price;

  @ApiModelProperty(value = "资产数量及单位", example = "1张")
  private String quantity;

  @ApiModelProperty(value = "资产型号", example = "测试型号")
  private String model;

  @ApiModelProperty(value = "资产规格", example = "测试规格")
  private String specification;
}
