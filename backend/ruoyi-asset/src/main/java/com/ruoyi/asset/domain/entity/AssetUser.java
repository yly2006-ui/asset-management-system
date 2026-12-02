package com.ruoyi.asset.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
public class AssetUser {

    @TableId(type = IdType.AUTO)
    private Long userId;
    private String userCode;
    private String userName;
    private String dept;
    private String position;
    private String phone;
    private String remark;
    private Date createTime;
    private Date updateTime;
    private String createBy;
    private String updateBy;
    private Long status;
    private Long delFlag;
}
