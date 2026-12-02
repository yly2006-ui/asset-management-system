package com.ruoyi.asset.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.asset.domain.entity.*;
import com.ruoyi.asset.domain.quey.AssetPurchaseUpdataQuery;
import com.ruoyi.asset.domain.quey.PageQuery;
import com.ruoyi.asset.domain.vo.Purchase.*;
import com.ruoyi.asset.mapper.*;
import com.ruoyi.asset.mapping.AssetDetailMapping;
import com.ruoyi.asset.mapping.AuditMapping;
import com.ruoyi.asset.mapping.PurchaseMapping;
import com.ruoyi.asset.service.IAssetPurchaseService;
import com.ruoyi.common.utils.StringUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@Service
public class AssetPurchaseServiceImpl extends ServiceImpl<AssetPurchaseMapper, AssetPurchase> implements IAssetPurchaseService {

   @Autowired
   private  AssetPurchaseMapper assetPurchaseMapper;

   @Autowired
   private AssetCategoryMapper assetCategoryMapper;
    @Autowired
   private AssetAuditMapper assetAuditMapper;
   @Autowired
   private AssetUnitMapper assetUnitMapper;

   @Autowired
   private AssetDetailMapper assetDetailMapper;
    @Override
    public Page<AssetPurchaseListVo> getPageLists(PageQuery pageQuery, String assetName) {
        // 获取分页对象
        Page<AssetPurchaseListVo> page=new Page<>(pageQuery.getPageNum(),pageQuery.getPageSize());


        // 关键：安全处理输入
        String safeAssetName = null;
        if (StringUtils.isNotBlank(assetName)) {
            safeAssetName = assetName.trim();
            // 可选：防止用户输入 % 或 _ 导致 SQL 模糊符干扰（一般不需要）
            // safeAssetName = safeAssetName.replace("%", "\\%").replace("_", "\\_");
        }

        //获取构造器对象
        QueryWrapper<AssetPurchase> qw= Wrappers.query();
        qw.like(safeAssetName != null, "t1.asset_name", safeAssetName);
        qw.eq("t1.del_flag", 0);

        return assetPurchaseMapper.getPageList(page, qw);
    }

    /**
     *        新增  资产采购
     * @param assetPurchaseInsertVo
     * @return
     */
    @Override
    public int insert(AssetPurchaseInsertVo assetPurchaseInsertVo) {

        AssetPurchase insert = PurchaseMapping.INSTANCE.toInsert(assetPurchaseInsertVo);


        long now = System.currentTimeMillis();
        String timeSuffix = String.valueOf(now % 1000000); // 取后6位时间戳
        String random = RandomStringUtils.randomAlphanumeric(4).toUpperCase(); // 4位随机
        insert.setPurchaseCode("WH" + timeSuffix + random);

        String maxPurchaseNo = assetPurchaseMapper.selectObjs(
                new QueryWrapper<AssetPurchase>()
                        .select("MAX(CAST(purchase_no AS UNSIGNED))")
                        .last("LIMIT 1")
        ).toString();

        // no +1 (采购单号)

        String clean = maxPurchaseNo.replaceAll("[^0-9]", ""); // 去掉所有非数字字符
        int number = Integer.parseInt(clean); // 得到 3
        int nextNo = number + 1;
        String nextPurchaseNo = String.valueOf(nextNo);
         insert.setPurchaseNo(nextPurchaseNo);

        // 使用现代 API 获取当前时间
        LocalDateTime ldt = LocalDateTime.now();

        // 转换为 Date
         Date date = Date.from(ldt.atZone(ZoneId.systemDefault()).toInstant());
         insert.setPurchaseDate(date);

         insert.setStorageStatus("0");
         insert.setAuditStatus("0");
        insert.setSubmissionStatus("0");

        AssetCategory assetCategory = assetCategoryMapper.selectOne(new LambdaQueryWrapper<AssetCategory>()
                .eq(AssetCategory::getCategoryId, assetPurchaseInsertVo.getCategoryId()));

        String purchasePrice = assetCategory.getPurchasePrice();

        /**
         *   数量  采购价
         */
        Integer intValue = (int) Math.round(Double.parseDouble(purchasePrice));
        long purchaseNumber = assetPurchaseInsertVo.getPurchaseNumber();


        insert.setTotalAmount(intValue*purchaseNumber);

        return assetPurchaseMapper.insert(insert);
    }

    @Override
    public int updata(AssetPurchaseUpdataQuery assetPurchaseUpdataQuery) {



        AssetPurchase updata = PurchaseMapping.INSTANCE.toUpdata(assetPurchaseUpdataQuery);

        Long purchaseId = updata.getPurchaseId();

        AssetPurchase assetPurchase = assetPurchaseMapper.selectOne(new LambdaQueryWrapper<AssetPurchase>()
                .eq(AssetPurchase::getPurchaseId,purchaseId));

        String storageStatus = assetPurchase.getStorageStatus();
        String auditStatus = assetPurchase.getAuditStatus();
        String submissionStatus = assetPurchase.getSubmissionStatus();
        String purchaseCode = assetPurchase.getPurchaseCode();
        String purchaseNo = assetPurchase.getPurchaseNo();
        Date purchaseDate = assetPurchase.getPurchaseDate();
        AssetCategory assetCategory = assetCategoryMapper.selectOne(new LambdaQueryWrapper<AssetCategory>()
                .eq(AssetCategory::getCategoryId, assetPurchaseUpdataQuery.getCategoryId()));

        String purchasePrice = assetCategory.getPurchasePrice();

        /**
         *   数量  采购价
         */
        Integer intValue = (int) Math.round(Double.parseDouble(purchasePrice));
        long purchaseNumber = assetPurchaseUpdataQuery.getPurchaseNumber();


        updata.setPurchaseDate(purchaseDate);
        updata.setTotalAmount(purchaseNumber*intValue);
        updata.setPurchaseCode(purchaseCode);
        updata.setPurchaseNo(purchaseNo);
        updata.setStorageStatus(storageStatus);
       updata.setSubmissionStatus(submissionStatus);
       updata.setAuditStatus(auditStatus);


        return assetPurchaseMapper.updateById(updata);


    }


    /**
     *      提交审查功能
     * @param purchaseId
     * @return
     */
    @Override
    public int submitApplication(Long purchaseId) {


        /**
         *    审核表 所需要的信息
         */
        AssetPurchase assetPurchase = assetPurchaseMapper.selectOne(new LambdaQueryWrapper<AssetPurchase>()
                .eq(AssetPurchase::getPurchaseId,purchaseId));
        assetPurchase.setSubmissionStatus("1");

        long purchaseNumber = assetPurchase.getPurchaseNumber();
        double totalAmount = assetPurchase.getTotalAmount();

        Long categoryId = assetPurchase.getCategoryId();
        AssetCategory assetCategory = assetCategoryMapper.selectOne(new LambdaQueryWrapper<AssetCategory>()
                .eq(AssetCategory::getCategoryId,categoryId));



        AssetUnit assetUnit = assetUnitMapper.selectOne(new LambdaQueryWrapper<AssetUnit>()
                .eq(AssetUnit::getUnitId, assetCategory.getUnitId()));


        String unitName = assetUnit.getUnitName();

        String model = assetCategory.getModel();
        String specification = assetCategory.getSpecification();

        // 入库状态
        String storageStatus = assetPurchase.getStorageStatus();
        // 提交状态
        String submissionStatus = assetPurchase.getSubmissionStatus();

        // 审查状态
        String auditStatus = assetPurchase.getAuditStatus();

        // 数量
        String string = String.valueOf(purchaseNumber);
        String number=string+unitName;


        // 入库状态
        String storage;
        if (storageStatus.equals("0")) {
             storage ="0";
        }else  if (storageStatus.equals("1")){
            storage="1";
        }else{
            storage="2";
        }


        // 提交状态
        String submission;
        if (submissionStatus.equals("0")) {
            submission="0";
        }else if (submissionStatus.equals("1")){
            submission="1";
        }else {
            submission="2";
        }

        // 审查状态
        String aduit;
        if (auditStatus.equals("0")) {
            aduit="0";
        }else if (auditStatus.equals("1")){
            aduit="1";
        }else{
            aduit="2";
        }



        AssetAuditByPurchaseVo assetAuditByPurchase = new AssetAuditByPurchaseVo();


        assetAuditByPurchase.setAuditName(assetPurchase.getAssetName());
        assetAuditByPurchase.setPurchaseId(assetPurchase.getPurchaseId());
        assetAuditByPurchase.setPrice(totalAmount);
        assetAuditByPurchase.setQuantity(number);
        assetAuditByPurchase.setModel(model);
        assetAuditByPurchase.setSpecification(specification);
        assetAuditByPurchase.setAuditStatus(aduit);
        assetAuditByPurchase.setStorageStatus(storage);
        assetAuditByPurchase.setSubmissionStatus(submission);



        assetPurchaseMapper.updateById(assetPurchase);




        return  assetAuditMapper.insert(AuditMapping.INSTANCE.byPurchase(assetAuditByPurchase));

    }


    /**
     *    入库功能
     * @param assetPurchaseWarehousing
     * @return
     */
    @Override
    public int warehosuingById(AssetPurchaseWarehousing assetPurchaseWarehousing) {

        Long purchaseId = assetPurchaseWarehousing.getPurchaseId();

        AssetPurchase assetPurchase = assetPurchaseMapper.selectOne(new LambdaQueryWrapper<AssetPurchase>()
                .eq(AssetPurchase::getPurchaseId,purchaseId));




            assetPurchase.setPurchaseDate(assetPurchaseWarehousing.getPurchaseDate());
            assetPurchase.setTotalAmount(assetPurchaseWarehousing.getTotalAmount());
            assetPurchase.setWarehouseId(assetPurchaseWarehousing.getWarehouseId());
            assetPurchase.setStorageNumber(assetPurchaseWarehousing.getStorageNumber());
            assetPurchase.setStorageStatus("1");

        String createBy = assetPurchase.getCreateBy();
        String assetName = assetPurchase.getAssetName();
        Long warehouseId = assetPurchase.getWarehouseId();
        Long categoryId = assetPurchase.getCategoryId();
        Date createTime = assetPurchase.getCreateTime();

        AssetCategory assetCategory = assetCategoryMapper.selectOne(new LambdaQueryWrapper<AssetCategory>()
                .eq(AssetCategory::getCategoryId,categoryId));

        AssetUnit assetUnit = assetUnitMapper.selectOne(new LambdaQueryWrapper<AssetUnit>()
                .eq(AssetUnit::getUnitId, assetCategory.getUnitId()));

        Long unitId = assetUnit.getUnitId();


        AssetDetailByPurchaseVo assetDetailByPurchase = new AssetDetailByPurchaseVo();

        assetDetailByPurchase.setAssetName(assetName);
        assetDetailByPurchase.setCategoryId(categoryId.intValue());
        assetDetailByPurchase.setUnitId(unitId.intValue());
        assetDetailByPurchase.setUserName(createBy);
        assetDetailByPurchase.setWarehouseId(warehouseId.intValue());
        assetDetailByPurchase.setPurchaseId(purchaseId.intValue());
        assetDetailByPurchase.setPurchaseDate(createTime);
        assetDetailByPurchase.setStockStatus("0");
        AssetDetail detail = AssetDetailMapping.INSTANCE.toDetail(assetDetailByPurchase);

        assetPurchaseMapper.updateById(assetPurchase);

        return   assetDetailMapper.insert(detail);


    }

    @Override
    public List<AssetPurchaseExportList> getLists(List<Long> purchaseIds) {
        return assetPurchaseMapper.getLists(purchaseIds);
    }

    @Override
    public AssetPurchaseListVo getDetail(Long purchaseId) {
        return assetPurchaseMapper.getDetail(purchaseId);
    }


}


