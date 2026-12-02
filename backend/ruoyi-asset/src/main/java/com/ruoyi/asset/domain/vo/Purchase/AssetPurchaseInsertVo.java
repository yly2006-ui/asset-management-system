package com.ruoyi.asset.domain.vo.Purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@ApiModel("资产采购 的 新增对象")
@Data
public class AssetPurchaseInsertVo {


    @ApiModelProperty(value = "资产名称", required = true)
    @NotBlank(message = "资产名称")
    private String assetName;

    @ApiModelProperty(value = "供应商ID", required = true)
    @NotNull(message = "采购数量为空")
    private Long supplierId;

    @ApiModelProperty(value = "品类ID", required = true)
    @NotNull(message = "采购数量为空")
    private  Integer categoryId;

    @ApiModelProperty(value = "采购数量", required = true)
    @NotNull(message = "采购数量为空")
    private Long purchaseNumber;


    @ApiModelProperty(value = "仓库ID", required = true)
    @NotNull(message = "采购数量为空")
    private  Integer warehouseId;



    @ApiModelProperty(value = "备注:采购原因", required = true)
    @NotBlank(message = "资产名称")
    private  String remark;

}
