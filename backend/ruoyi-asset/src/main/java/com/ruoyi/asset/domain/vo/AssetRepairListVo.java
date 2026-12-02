package com.ruoyi.asset.domain.vo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class AssetRepairListVo {
    @Excel(name = "报修ID")
    @ApiModelProperty("报修ID")
    private Integer repairId;
    @Excel(name = "资产ID")
    @ApiModelProperty("资产ID")
    private Integer assetId;
    @Excel(name = "资产名称")
    @ApiModelProperty("资产名称")
    private String assetName;
    @Excel(name = "仓库ID")
    @ApiModelProperty("仓库ID")
    private Integer warehouseId;
    @Excel(name = "类型")
    @ApiModelProperty("类型")
    private String type;

    @Excel(name = "报修人ID")
    @ApiModelProperty("报修人ID")
    private Integer reporterId;
    @Excel(name = "报修人")
    @ApiModelProperty("报修人")
    private String reporter;
    @Excel(name = "创建时间",dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty("创建时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    @Excel(name = "创建者")
    @ApiModelProperty("创建者")
    @TableField(fill = FieldFill.INSERT)
    private String createBy;
}
