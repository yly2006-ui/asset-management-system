package com.ruoyi.asset.domain.param.create;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class RepairCreate {

    @ApiModelProperty("类型")
    private String type;//类型
    @ApiModelProperty("资产ID")
    private Integer assetId;
    @ApiModelProperty("仓库ID")
    private Integer warehouseId;

    @ApiModelProperty("资产名称")
    private String assetName;
}
