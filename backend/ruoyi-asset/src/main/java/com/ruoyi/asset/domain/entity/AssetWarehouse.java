package com.ruoyi.asset.domain.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "资产仓库实体", description = "用于管理资产仓库信息")
public class AssetWarehouse {
    @ApiModelProperty("仓库ID")
    @TableId(type = IdType.AUTO)
    private Long warehouseId;
    @ApiModelProperty("仓库编码")
    private String warehouseCode;
    @ApiModelProperty("仓库名称")
    private String warehouseName;
    @ApiModelProperty("地址")
    private String address;
    @ApiModelProperty("管理员")
    private String manager;
    @ApiModelProperty("电话")
    private String phone;
    @ApiModelProperty("备注")
    private String remark;
    @ApiModelProperty(value = "创建时间", example = "2025-10-26 10:00:00")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @ApiModelProperty(value = "更新时间", example = "2025-10-26 11:00:00")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    @ApiModelProperty(value = "创建者", example = "admin")
    @TableField(fill = FieldFill.INSERT)

    private String createBy;

    @ApiModelProperty(value = "更新者", example = "admin")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateBy;
    @ApiModelProperty(value = "状态（1正常 0停用）")
    private Long status;
    @ApiModelProperty(value = "删除标志（0未删除 2已删除）", required = true, example = "0")
    private Long delFlag;

}
