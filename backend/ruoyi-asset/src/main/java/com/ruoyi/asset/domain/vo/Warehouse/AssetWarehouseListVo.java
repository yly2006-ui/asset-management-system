package com.ruoyi.asset.domain.vo.Warehouse;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 *   资产仓库首页 的 列表对象
 *
 */
@ApiModel("资产仓库首页 的 列表对象")
@Data
public class AssetWarehouseListVo {

    @ApiModelProperty(value = "仓库ID")
    private Long warehouseId;

    @ApiModelProperty(value = "仓库名称")
    private String warehouseName;

    @ApiModelProperty(value = "地址")
    private String address;
    @ApiModelProperty(value = "管理员名称")
    private String manager;
    @ApiModelProperty(value = "状态（1正常 0停用）")
    private Long status;
    @ApiModelProperty(value = "创建者")
    private String createBy;
    // 输出的数据类型同样想要JsonFormat的注释
    @ApiModelProperty(value = "创建时间", example = "2025-10-26 10:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
