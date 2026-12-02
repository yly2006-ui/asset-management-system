package com.ruoyi.asset.domain.quey;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class AssetDetailQuery {
    @ApiModelProperty("资产名称")
    private String assetName;
}
