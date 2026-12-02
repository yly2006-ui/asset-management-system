package com.ruoyi.asset.domain.quey;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@ApiModel("资产采购 的 修改对象需求")
@Data
public class AssetPurchaseUpdataQuery {

    @ApiModelProperty(value = "采购ID",required = true)
    @NotNull(message = "采购ID")
    private Long purchaseId;

    @ApiModelProperty(value = "资产名称",required = true)
    @NotBlank(message = "资产名称")
    private String assetName;
    @ApiModelProperty(value = "供应商ID",required = true)
    @NotNull(message = "供应商ID")
    private Long supplierId;


    @ApiModelProperty(value = "采购数量",required = true)
    @NotNull(message = "采购数量为空")
    private Long purchaseNumber;
    @ApiModelProperty(value = "可入库数量",required = true)
    @NotNull(message = "管理员ID为空")
    private Long storageNumber;

    @ApiModelProperty(value = "备注",required = true)
    @NotBlank(message = "备注为空")
    private String remark;

    @ApiModelProperty(value = "状态（1正常 0停用）",required = true)
    @NotNull(message = "状态为空")
    private Long status;


    @ApiModelProperty(value = "品类ID",required = true)
    @NotNull(message = "品类ID为空")
    private  Long categoryId;
    @ApiModelProperty(value = "仓库ID",required = true)
    @NotNull(message = "仓库ID为空")
    private  Long warehouseId;


}
