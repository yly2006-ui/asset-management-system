package com.ruoyi.asset.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class AssetRepair {

    @TableId(type = IdType.AUTO)
    @ApiModelProperty("报修ID")
    private Integer repairId;
    @ApiModelProperty("资产ID")
    private Integer assetId;
    @ApiModelProperty("资产名称")
    private String assetName;
    @ApiModelProperty("仓库ID")
    private Integer warehouseId;
    @ApiModelProperty("类型")
    private String type;

    @ApiModelProperty("报修人ID")
    private Integer reporterId;
    @ApiModelProperty("报修人")
    private String reporter;
    @ApiModelProperty("创建时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    @ApiModelProperty("创建者")
    @TableField(fill = FieldFill.INSERT)
    private String createBy;


}
