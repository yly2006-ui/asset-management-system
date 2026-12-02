package com.ruoyi.asset.domain.vo.Warehouse;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel("新增资产仓库的管理员对象选择表")
@Data
public class AssetWarehouseByManagerVo {
    @ApiModelProperty(value = "用户ID")
    private Long userId;
    @ApiModelProperty(value = "用户名字")
    private  String nickName;
    @ApiModelProperty(value = "账号")
    private  String userName;
    @ApiModelProperty(value = "电话号码")
    private String phonenumber;



}
