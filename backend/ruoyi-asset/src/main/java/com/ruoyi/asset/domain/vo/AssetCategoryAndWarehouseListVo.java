package com.ruoyi.asset.domain.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class AssetCategoryAndWarehouseListVo {
    @ApiModelProperty(value = "仓库ID",example = "10")
    private Long warehouseId;

    @ApiModelProperty(value = "仓库名称",example = "10好仓库")
    private String warehouseName;
}
