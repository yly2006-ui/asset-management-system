package com.ruoyi.asset.domain.vo.Warehouse;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.Date;

@ApiModel("资产仓库 的 导出信息对象")
@Data
public class AssetWarehouseExportVo extends BaseEntity {

    @Excel(name = "仓库Id")
    private String warehouseId;
    @Excel(name = "仓库编码")
    private String warehouseCode;
    @Excel(name = "仓库名称") // ✅ 使用 @Excel 注解定义表头
    private String warehouseName;

    @Excel(name = "仓库地址")
    private String address;

    // ✅ 将嵌套对象扁平化
    @Excel(name = "负责人姓名")
    private String manager;

    @Excel(name = "负责人电话")
    private String phone;

    @Excel(name = "创立时间",dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @Excel(name = "创立者")
    private String createBy;


    @Excel(name = "状态（1正常 0停用）", readConverterExp = "0=停用,1=正常")
    private Long status;


}
