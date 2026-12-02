package com.ruoyi.asset.domain.quey;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


@Data
public class AssetCategoryCreate {

        @ApiModelProperty(value = "品类名称", example = "apple", required = true)
        private String categoryName;

        @ApiModelProperty(value = "品类类型", example = "电子设备", required = true)
        private String categoryType;

        @ApiModelProperty(value = "规格", example = "16GB+512GB", required = true)
        private String specification;

        @ApiModelProperty(value = "型号", example = "Pro M2", required = true)
        private String model;

        @ApiModelProperty(value = "尺寸", example = "15.6", required = true)
        private String size;

        @ApiModelProperty(value = "材质", example = "铝合金")
        private String material;

        @ApiModelProperty(value = "计量单位id既是资产单位id", example = "1")
        private Long unitId;

        @ApiModelProperty(value = "尺寸单位，传资产单位id", example = "0")
        private Long sizeUnitId;

        @ApiModelProperty(value = "使用范围", example = "行政部门")
        private String useScope;

        @ApiModelProperty(value = "默认仓库id", example = "1")
        private Long warehouseId;

        @ApiModelProperty(value = "采购价", example = "9999.00", required = true)
        private String purchasePrice;

        @ApiModelProperty(value = "销售价", example = "12999.00")
        private Double salePrice;

        @ApiModelProperty(value = "供应商ID", example = "1")
        private Long supplierId;

        @ApiModelProperty(value = "物料照片", example = "1", required = true)
        private String materialPhoto;

        @ApiModelProperty(value = "备注", example = "用于办公的高端设备")
        private String remark;

        @ApiModelProperty(value = "状态", example = "1", required = true)
        private Long status;
    }
