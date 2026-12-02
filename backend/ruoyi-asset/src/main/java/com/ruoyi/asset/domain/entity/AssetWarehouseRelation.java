package com.ruoyi.asset.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;

@Data
public class AssetWarehouseRelation {

    @TableId(type = IdType.AUTO)
    private Long relationId;
    private String relationCode;
    private Long purchaseId;
    private Long warehouseId;
    private Long quantity;
    private Date inTime;
    private String remark;
    private Date createTime;
    private Date updateTime;
    private String createBy;
    private String updateBy;
    private Long delFlag;
}
