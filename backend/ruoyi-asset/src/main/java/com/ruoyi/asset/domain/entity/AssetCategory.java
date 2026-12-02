package com.ruoyi.asset.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
@Data
@Api(tags = "资产品类管理")
@ApiModel(value = "AssetCategory", description = "资产品类实体类，用于描述资产品类的基本信息")
public class AssetCategory {

  @TableId(type = IdType.AUTO) // 主键自增注解
  @ApiModelProperty(value = "品类ID", example = "1", required = true)
  private Long categoryId;

  @ApiModelProperty(value = "仓库ID", example = "1", required = true)
  private Long warehouseId;
  @ApiModelProperty(value = "品类编码", example = "AC001", required = true)
  private String categoryCode;

  @ApiModelProperty(value = "品类名称", example = "办公设备", required = true)
  private String categoryName;

  @ApiModelProperty(value = "品类类型", example = "电子设备", required = true)
  private String categoryType;

  @ApiModelProperty(value = "型号", example = "Pro M2")
  private String model;

  @ApiModelProperty(value = "规格", example = "16GB+512GB")
  private String specification;

  @ApiModelProperty(value = "尺寸", example = "15.6")
  private String size;

  @ApiModelProperty(value = "材质", example = "铝合金")
  private String material;

  @ApiModelProperty(value = "采购价", example = "9999.00")
  private String purchasePrice;

  @ApiModelProperty(value = "销售价", example = "12999.00")
  private Double salePrice;

  @ApiModelProperty(value = "计量单位id既是资产单位id", example = "1")
  private Long unitId;

  @ApiModelProperty(value = "尺寸单位，传资产单位id", example = "0")
  private Long sizeUnitId;

  @ApiModelProperty(value = "使用范围", example = "行政部门")
  private String useScope;

  @ApiModelProperty(value = "备注", example = "用于办公的高端设备")
  private String remark;

  @ApiModelProperty(value = "状态", example = "1", required = true)
  private Long status;

  @TableField(fill = FieldFill.INSERT) // 插入时自动填充
  @ApiModelProperty(value = "创建时间", example = "2025-10-28 10:00:00")
  private Date createTime;

  @TableField(fill = FieldFill.INSERT_UPDATE) // 插入和更新时自动填充
  @ApiModelProperty(value = "更新时间", example = "2025-10-28 15:30:00")
  private Date updateTime;

  @TableField(fill = FieldFill.INSERT) // 插入时自动填充
  @ApiModelProperty(value = "创建人", example = "admin")
  private String createBy;

  @TableField(fill = FieldFill.INSERT_UPDATE) // 插入和更新时自动填充
  @ApiModelProperty(value = "更新人", example = "admin")
  private String updateBy;

  @ApiModelProperty(value = "物料照", example = "1")
  private String materialPhoto;

  @ApiModelProperty(value = "删除标志", example = "0", required = true)
  private Long delFlag;

  @ApiModelProperty(value = "供应商ID", example = "1")
  private Long supplierId;

}
