package com.ruoyi.asset.domain.quey;

import com.ruoyi.asset.domain.vo.Warehouse.AssetWarehouseInsertByManagerVo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@ApiModel("资产仓库新增 对象")
@Data
public class AssetWarehouseDetail {

    @ApiModelProperty(value = "仓库Id",required = true)
    @NotBlank(message = "仓库Id不能为空")
     private Long warehouseId;
    @ApiModelProperty(value = "仓库名字",required = true)
    @NotBlank(message = "仓库名字不能为空")
    private String warehouseName;
    @ApiModelProperty(value = "地址名字",required = true)
    @NotBlank(message = "地址不能为空")
    private String address;

    @ApiModelProperty(value = "负责人信息", required = true)
    @NotNull(message = "负责人不能为空")
    @Valid  // 关键：触发嵌套对象的校验
    private AssetWarehouseInsertByManagerVo manager;

    @ApiModelProperty(value = "备注",required = true)
    @NotBlank(message = "备注不能为空")
    private String remark;
    @ApiModelProperty(value = "状态（1正常 0停用）",required = true)
    @NotNull(message = "状态不能为空")
    private Long status;



}
