package com.ruoyi.asset.domain.vo.Purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
@ApiModel("资产采购 的 入库方法的入库对象  ")
@Data
public class AssetDetailByPurchaseVo {



    @ApiModelProperty("品类ID")
    private Integer categoryId;

    @ApiModelProperty("单位ID")
    private Integer unitId;

    @ApiModelProperty("仓库ID")
    private Integer warehouseId;

    @ApiModelProperty("资产名称")
    private String assetName;




    @ApiModelProperty("采购ID")
    private Integer purchaseId;

    @ApiModelProperty("领用人名称")
    private String userName;

    @ApiModelProperty("采购日期")
    private Date purchaseDate;



    @ApiModelProperty("出库情况")
    private String stockStatus;

}
