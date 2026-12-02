package com.ruoyi.asset.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class AssetUnitListVo {

    @Excel(name = "单位ID", cellType = Excel.ColumnType.NUMERIC)
    @ApiModelProperty(value = "单位ID", example = "1")
    private Long unitId;
    @ApiModelProperty(value = "单位编码", example = "DW1")
    @Excel(name = "单位编码")
    private String unitCode;
    @ApiModelProperty(value = "单位名称", example = "台")
    @Excel(name = "单位名称")
    private String unitName;
    @ApiModelProperty(value = "备注", example = "用于计量设备数量")
    @Excel(name = "备注")
    private String remark;
    @ApiModelProperty(value = "状态（1正常 0停用）",  example = "1")
    @Excel(name = "状态", readConverterExp = "0=停用,1=正常")
    private Long status;
    @ApiModelProperty(value = "创建时间", example = "2025-10-26 10:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Excel(name = "创建时间",dateFormat  = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    @ApiModelProperty(value = "创建人", example = "admin")
    @Excel(name = "创建者")
    private String createBy;





}
