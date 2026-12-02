package com.ruoyi.asset.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class AssetPurchase {

  @TableId(type = IdType.AUTO)
  @ApiModelProperty(value = "采购ID")
  private Long purchaseId;
  @ApiModelProperty(value = "采购编码")
  private String purchaseCode;
  @ApiModelProperty(value = "资产名称")
  private String assetName;
  @ApiModelProperty(value = "供应商ID")
  private long supplierId;
  @ApiModelProperty(value = "采购单号")
  private String purchaseNo;
  @ApiModelProperty(value = "采购价时间")
  private Date purchaseDate;
  @ApiModelProperty(value = "采购数量")
  private long purchaseNumber;
  @ApiModelProperty(value = "可入库数量")
  private long storageNumber;
  @ApiModelProperty(value = "总金额")
  private double totalAmount;
  @ApiModelProperty(value = "备注")
  private String remark;
  @ApiModelProperty(value = "创建时间")
  @TableField(fill = FieldFill.INSERT)
  private Date createTime;
  @ApiModelProperty(value = "更新时间")
  @TableField(fill = FieldFill.INSERT_UPDATE)
  private Date updateTime;
  @ApiModelProperty(value = "创立者")
  @TableField(fill = FieldFill.INSERT)
  private String createBy;
  @ApiModelProperty(value = "更新者")
  @TableField(fill = FieldFill.INSERT_UPDATE)
  private String updateBy;
  @ApiModelProperty(value = "状态")
  private long status;
  @ApiModelProperty(value = "删除标志")
  private long delFlag;


  @ApiModelProperty(value = "审核状态（0未审核 1已审核）")
  private String auditStatus;
  @ApiModelProperty(value = "提交状态（0未提交 1已提交 2退回提交）")
  private String submissionStatus;
  @ApiModelProperty(value = "入库状态 (0未入库 1已入库 2退回入库)")
  private String storageStatus;

  @ApiModelProperty(value = "品类ID")
  private  Long categoryId;
  @ApiModelProperty(value = "仓库ID")
  private  Long warehouseId;



}
