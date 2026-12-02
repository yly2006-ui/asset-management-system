package com.ruoyi.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.pagehelper.util.StringUtil;
import com.ruoyi.asset.domain.entity.AssetAudit;
import com.ruoyi.asset.domain.quey.PageQuery;
import com.ruoyi.asset.domain.vo.AssetAuditListVo;
import com.ruoyi.asset.mapping.AuditMapping;
import com.ruoyi.asset.service.IAssetAuditService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
@Slf4j
@Api(tags = "资产审核管理")
@RestController
@RequestMapping("/assetAudit")
public class AssetAuditController extends BaseController {

    @Autowired
    private IAssetAuditService assetAuditService;

    @GetMapping
    @ApiOperation("分页查询资产审核列表")
//    @ApiImplicitParam(name ="name",value = "资产名称")
    public TableDataInfo<List<AssetAuditListVo>> list (@Validated PageQuery  pageQuery,
                                                       @RequestParam(value = "auditName",
                                                               required = false)@ApiParam("资产审核名称") String name) {

        LambdaQueryWrapper<AssetAudit> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.like(StringUtil.isNotEmpty(name), AssetAudit::getAuditName, name);
        lambdaQueryWrapper.orderByDesc(AssetAudit::getAuditId);
        Page<AssetAudit> page = new Page<>(pageQuery.getPageNum(),pageQuery.getPageSize());
        Page<AssetAudit> auditPage = assetAuditService.page(page, lambdaQueryWrapper);
        List<AssetAudit> records = auditPage.getRecords();
        List<AssetAuditListVo> assetAuditListVo = AuditMapping.INSTANCE.toAssetAuditVo(records);
        return getDataTable(assetAuditListVo,auditPage.getTotal());

    }

    @PutMapping("/pass")
    @ApiOperation("审核通过")
    public R pass(@RequestParam("auditId") @ApiParam("资产审核id") Long id) {
        int pass = assetAuditService.pass(id);
        return toR(pass);
    }

    @PutMapping("/back")
    @ApiOperation("审核退回")
    public R back(@RequestParam("auditId") @ApiParam("资产审核id") Long id) {
        int back = assetAuditService.back(id);
        return toR(back);
    }


    @ApiOperation("条件导出资产审核数据")
    @Log(title = "资产审核", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public void export(
                HttpServletResponse response,
                @RequestParam(required = false) @ApiParam("审核状态：0-待审核,1-通过,2-退回") String auditStatus,
                @RequestParam(required = false) @ApiParam("是否出库：0-未出库,1-已出库") String isOutbound) {

            try {
                // 1. 构建查询条件
                LambdaQueryWrapper<AssetAudit> queryWrapper = new LambdaQueryWrapper<>();

                if (StringUtil.isNotEmpty(auditStatus)) {
                    queryWrapper.eq(AssetAudit::getAuditStatus, auditStatus);
                }

                if (StringUtil.isNotEmpty(isOutbound)) {
                    queryWrapper.eq(AssetAudit::getStorageStatus, isOutbound);
                }

                // 按创建时间倒序
                queryWrapper.orderByDesc(AssetAudit::getAuditId);

                // 2. 查询数据
                List<AssetAudit> list = assetAuditService.list(queryWrapper);
                List<AssetAuditListVo> exportData = AuditMapping.INSTANCE.toAssetAuditVo(list);

                // 3. 生成动态文件名
                String fileName = generateExportFileName(auditStatus, isOutbound);
                String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
                String fullFileName = URLEncoder.encode(fileName + "_" + timestamp, "UTF-8").replaceAll("\\+", "%20");

                // 4. 设置响应头
                response.setHeader("Content-Disposition", "attachment; filename*=utf-8''" + fullFileName + ".xlsx");
                response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

                // 5. 导出Excel
                ExcelUtil<AssetAuditListVo> util = new ExcelUtil<>(AssetAuditListVo.class);
                util.exportExcel(response, exportData, fileName);

                log.info("导出成功：{}，记录数：{}", fileName, exportData.size());

            } catch (IOException e) {
                log.error("导出资产审核Excel失败", e);
                throw new RuntimeException("导出失败");
            }
        }


         //根据筛选条件生成文件名

        private String generateExportFileName(String auditStatus, String isOutbound) {
            StringBuilder fileName = new StringBuilder("资产审核");

            // 审核状态描述
            if (StringUtil.isNotEmpty(auditStatus)) {
                switch (auditStatus) {
                    case "0":
                        fileName.append("_待审核");
                        break;
                    case "1":
                        fileName.append("_已通过");
                        break;
                    case "2":
                        fileName.append("_已退回");
                        break;
                    default:
                        fileName.append("_全部状态");
                }
            } else {
                fileName.append("_全部状态");
            }

            // 出库状态描述
            if (StringUtil.isNotEmpty(isOutbound)) {
                switch (isOutbound) {
                    case "0":
                        fileName.append("_未出库");
                        break;
                    case "1":
                        fileName.append("_已出库");
                        break;
                    default:
                        fileName.append("_全部出库状态");
                }
            } else {
                fileName.append("_全部出库状态");
            }

            return fileName.toString();
        }
    }
