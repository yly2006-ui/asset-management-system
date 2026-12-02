package com.ruoyi.asset.domain.quey;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("分页条件")
public class PageQuery {
    @ApiModelProperty(value = "页码,默认为1")
    @Min(1)
    private Integer pageNum=1;
    @ApiModelProperty(value = "当前页,默认为100")
    @Max(100)
    private Integer pageSize=100;
}
