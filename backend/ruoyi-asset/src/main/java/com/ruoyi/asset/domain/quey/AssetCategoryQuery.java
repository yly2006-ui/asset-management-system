package com.ruoyi.asset.domain.quey;

import io.swagger.annotations.ApiParam;
import lombok.Data;

@Data
public class AssetCategoryQuery {
    @ApiParam("类型")
    String categoryType;
    @ApiParam("名字")
    String name;
}
