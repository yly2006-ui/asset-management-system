package com.ruoyi.asset.domain.quey;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class AssetUnitUpdate {

    @ApiModelProperty(value = "状态（1正常 0停用）", required = true, example = "1")
    private Long status;
    @ApiModelProperty(value = "单位名称", required = true, example = "台")
    private String unitName;
    @ApiModelProperty(value = "备注", example = "用于计量设备数量")
    private String remark;
    @ApiModelProperty(value = "单位ID", required = true, example = "1")
    private Long unitId;
}
