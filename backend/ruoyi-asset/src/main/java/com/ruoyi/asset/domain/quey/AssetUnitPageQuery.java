package com.ruoyi.asset.domain.quey;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
@Data
public class AssetUnitPageQuery extends PageQuery {
    @ApiModelProperty(value = "单位名称")
    private String unitName;
}
