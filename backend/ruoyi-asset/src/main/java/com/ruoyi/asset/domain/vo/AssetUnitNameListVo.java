package com.ruoyi.asset.domain.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class AssetUnitNameListVo {
    @ApiModelProperty(value = "单位名称", example = "台")
    private String unitName;

    @ApiModelProperty(value = "单位ID", example = "1")
    private Long unitId;
}
