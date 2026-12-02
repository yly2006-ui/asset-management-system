package com.ruoyi.asset.domain.vo.Warehouse;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@ApiModel("资产仓库 的 新增方法下的：查询管理员对象")
@Data
public class AssetWarehouseInsertByManagerVo {
    @ApiModelProperty(value = "用户名称")
    private  String userName;
    @ApiModelProperty(value = "电话")
    private String phone;


}
