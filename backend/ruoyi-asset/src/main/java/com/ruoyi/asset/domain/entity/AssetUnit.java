package com.ruoyi.asset.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "资产单位实体", description = "用于管理资产的计量单位信息")
public class AssetUnit {

    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "单位ID", required = true, example = "1")
    private Long unitId;

    @ApiModelProperty(value = "单位编码", required = true, example = "DW1")
    private String unitCode;

    @ApiModelProperty(value = "单位名称", required = true, example = "台")
    private String unitName;

    @ApiModelProperty(value = "备注", example = "用于计量设备数量")
    private String remark;

    @ApiModelProperty(value = "创建时间", example = "2025-10-26 10:00:00")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @ApiModelProperty(value = "更新时间", example = "2025-10-26 11:00:00")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    @ApiModelProperty(value = "创建人", example = "admin")
    private String createBy;

    @ApiModelProperty(value = "更新人", example = "admin")
    private String updateBy;

    @ApiModelProperty(value = "状态（1正常 0停用）", required = true, example = "1")
    private Long status;

    @ApiModelProperty(value = "删除标志（0未删除 2已删除）", required = true, example = "0")
    private Long delFlag;
}
