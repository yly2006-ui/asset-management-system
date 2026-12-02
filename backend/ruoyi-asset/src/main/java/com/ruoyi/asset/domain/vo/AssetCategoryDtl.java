package com.ruoyi.asset.domain.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


@Data
public class AssetCategoryDtl {

    @ApiModelProperty(value = "品类ID", example = "1", required = true,
            notes = "主键，自动增长，唯一标识资产品类")
    private Long categoryId;

    @ApiModelProperty(value = "品类名称", example = "办公设备", required = true, notes = "资产品类的名称")
    private String categoryName;

    @ApiModelProperty(value = "品类类型", example = "电子设备", required = true, notes = "资产品类的分类")
    private String categoryType;

    @ApiModelProperty(value = "规格", example = "16GB+512GB", notes = "资产品类的规格参数")
    private String specification;

    @ApiModelProperty(value = "型号", example = "Pro M2", notes = "资产品类的具体型号")
    private String model;

    @ApiModelProperty(value = "尺寸", example = "15.6", notes = "资产品类的尺寸数值")
    private String size;

    @ApiModelProperty(value = "材质", example = "铝合金", notes = "资产品类的制作材质")
    private String material;

    @ApiModelProperty(value = "计量单位id既是资产单位id", example = "1")
    private Long unitId;

    @ApiModelProperty(value = "尺寸单位，传资产单位id", example = "0")
    private Long sizeUnitId;

    @ApiModelProperty(value = "使用范围", example = "行政部门")
    private String useScope;

    @ApiModelProperty(value = "默认仓库id", example = "1")
    private Long warehouseId;

    @ApiModelProperty(value = "采购价", example = "9999.00")
    private String purchasePrice;

    @ApiModelProperty(value = "销售价", example = "12999.00")
    private Double salePrice;

    @ApiModelProperty(value = "供应商ID", example = "1")
    private Long supplierId;

    @ApiModelProperty(value = "物料照片", example = "1")
    private String materialPhoto;

    @ApiModelProperty(value = "备注", example = "用于办公的高端设备")
    private String remark;

    @ApiModelProperty(value = "状态1正常0停用", example = "1", required = true)
    private Long status;
}
