package com.ruoyi.asset.domain.entity;

import lombok.Data;

@Data
public class Area {

  private long id;
  private long parentId;
  private String name;
  private String administrativeRegion;
  private String province;
  private String city;
  private String county;
  private String zoneCode;
  private String postcode;
  private String forShort;
  private String spell;
  private String logogram;
  private String initial;
  private String englishName;
  private String longitude;
  private String latitude;
  private String parentPath;
  private long level;
  private String fullPath;


}
