package com.ruoyi.asset.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class AssetDetailListVo {

    @Excel(name = "资产ID")
    @ApiModelProperty("资产ID")
    private Integer assetId;

    @Excel(name = "资产名称")
    @ApiModelProperty("资产名称")
    private String assetName;

    @Excel(name = "采购价")
    @ApiModelProperty("采购价")
    private String purchasePrice;

    @Excel(name = "计量单位")
    @ApiModelProperty("计量单位")
    private String unitName;

    @Excel(name = "采购日期",dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty("采购日期")
    private Date purchaseDate;

    @Excel(name = "出库情况")
    @ApiModelProperty("出库情况")
    private String stockStatus;

    @Excel(name = "资产状态")
    @ApiModelProperty("资产状态（1在用 2闲置 3维修 4报废）")
    private Integer status;
    @Excel(name = "资产状态")
    @ApiModelProperty("资产状态")
    private String statusDesc;

    @Excel(name = "领用人")
    @ApiModelProperty("领用人")
    private String userName;
}
