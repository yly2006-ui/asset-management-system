package com.ruoyi.asset.domain.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class AssetRepairVo {

    @ApiModelProperty("报修ID")
    private Integer repairId;
    @ApiModelProperty("资产ID")
    private Integer assetId;
    @ApiModelProperty("资产名称")
    private String assetName;
    @ApiModelProperty("仓库名称")
    private String warehouseName;

    @ApiModelProperty("类型")
    private String type;

    @ApiModelProperty("报修人ID")
    private Integer reporterId;
    @ApiModelProperty("报修人")
    private String reporter;

}
