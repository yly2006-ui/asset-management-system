package com.ruoyi.asset.domain.quey;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("分页查询参数")
public class AssetSupplierQuery {
    @ApiModelProperty("名称")
    private String supplierName;
    @ApiModelProperty("类型")
    private String type;
}
