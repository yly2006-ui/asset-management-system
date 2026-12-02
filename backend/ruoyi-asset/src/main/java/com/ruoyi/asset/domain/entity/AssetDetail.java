package com.ruoyi.asset.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class AssetDetail {
  @TableId(type = IdType.AUTO)
  @ApiModelProperty("资产ID")
  private Integer assetId;

  @ApiModelProperty("品类ID")
  private Integer categoryId;

  @ApiModelProperty("单位ID")
  private Integer unitId;

  @ApiModelProperty("仓库ID")
  private Integer warehouseId;

  @ApiModelProperty("资产名称")
  private String assetName;

  @ApiModelProperty("采购日期")
  private Date purchaseDate;

  @ApiModelProperty("状态（1在用 2闲置 3维修 4报废）")
  private Integer status;

  @ApiModelProperty("备注")
  private String remark;

  @ApiModelProperty(value = "创建时间", example = "2025-10-26 10:00:00")
  @TableField(fill = FieldFill.INSERT)
  private Date createTime;

  @ApiModelProperty(value = "更新时间", example = "2025-10-26 11:00:00")
  @TableField(fill = FieldFill.INSERT_UPDATE)
  private Date updateTime;

  @ApiModelProperty(value = "创建者", example = "admin")
  @TableField(fill = FieldFill.INSERT)
  private String createBy;

  @ApiModelProperty(value = "更新者", example = "admin")
  @TableField(fill = FieldFill.INSERT_UPDATE)
  private String updateBy;

  @ApiModelProperty("采购ID")
  private Integer purchaseId;

  @ApiModelProperty("领用人名称")
  private String userName;

  @ApiModelProperty("出库情况（0未出库 1出库）")
  private String stockStatus;


}
