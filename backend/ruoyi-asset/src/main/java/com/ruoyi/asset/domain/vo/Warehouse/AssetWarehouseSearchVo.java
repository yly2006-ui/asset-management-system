package com.ruoyi.asset.domain.vo.Warehouse;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@ApiModel("资产仓库 的 分页查询对象")
@Data
public class AssetWarehouseSearchVo {

    @ApiModelProperty(value = "仓库名称")
    private String warehouseName;
    @ApiModelProperty(value = "管理员名字")
    private String manager;

}
