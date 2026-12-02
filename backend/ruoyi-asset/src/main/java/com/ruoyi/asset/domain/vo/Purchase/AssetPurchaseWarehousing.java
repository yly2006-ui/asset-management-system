package com.ruoyi.asset.domain.vo.Purchase;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
@ApiModel("入库方法的  前端传输信息")
@Data
public class AssetPurchaseWarehousing {
    @ApiModelProperty(value = "采购ID")
    private Long purchaseId;

    @ApiModelProperty(value = "可入库数量")
    private long storageNumber;

    @ApiModelProperty("采购日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date purchaseDate;

    @ApiModelProperty(value = "总金额")
    private double totalAmount;

    @ApiModelProperty(value = "仓库ID")
    private  Long warehouseId;




}
