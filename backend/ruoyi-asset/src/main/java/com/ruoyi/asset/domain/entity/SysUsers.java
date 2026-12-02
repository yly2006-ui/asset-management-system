package com.ruoyi.asset.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("sys_user")
public class SysUsers {

  private long userId;
  private long deptId;
  private String userName;
  private String nickName;
  private String userType;
  private String email;
  private String phonenumber;
  private String sex;
  private String avatar;
  private String password;
  private String status;
  private String delFlag;
  private String loginIp;
  private Date loginDate;
  private String createBy;
  private Date createTime;
  private String updateBy;
  private Date updateTime;
  private String remark;
  private Date pwdUpdateDate;




}
