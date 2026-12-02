package com.ruoyi.asset.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class AssetSupplier {

    @TableId(type = IdType.AUTO)
    @ApiModelProperty("供应商ID")
    private Long supplierId;
    @ApiModelProperty("供应商名称")
    private String supplierName;
    @ApiModelProperty("供应商类型")
    private String type;//类型
    @ApiModelProperty("供应商链接")
    private String Link;//链接
    @ApiModelProperty("地址")
    private String address;
    @ApiModelProperty("电话")
    private String phone;
    @ApiModelProperty("行政区")
    private String adm;
    @ApiModelProperty("备注")
    private String remark;
    @ApiModelProperty("创建时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    @ApiModelProperty("更新时间")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
    @ApiModelProperty("创建者")
    @TableField(fill = FieldFill.INSERT)
    private String createBy;
    @ApiModelProperty("更新者")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateBy;
    @ApiModelProperty("状态（0停用 1正常）")
    private Long status;
    @ApiModelProperty("删除标志（0存在 2删除）")
    private Long delFlag;
}
