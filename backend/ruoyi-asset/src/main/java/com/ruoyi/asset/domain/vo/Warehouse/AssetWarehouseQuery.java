package com.ruoyi.asset.domain.vo.Warehouse;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@ApiModel("资产仓库 的 查询用于导出的仓库列表")
@Data
public class AssetWarehouseQuery {
    @ApiModelProperty(value = "仓库名称")
    private String warehouseName;
    @ApiModelProperty(value = "管理员名称")
    private String manager;
    @ApiModelProperty(value = "状态（1正常 0停用）")
    private Integer status;
}
