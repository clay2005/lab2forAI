package com.ruoyi.business.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.mapper.DrugMapper;
import com.ruoyi.business.mapper.DrugInMapper;  // 导入
import com.ruoyi.business.mapper.DrugOutMapper;  // 导入
import com.ruoyi.business.mapper.PrescriptionDetailMapper;  // 导入
import com.ruoyi.business.domain.Drug;
import com.ruoyi.business.service.IDrugService;
import com.ruoyi.common.exception.ServiceException;

/**
 * 药品信息Service业务层处理
 *
 * @author Mr.Chang
 * @date 2026-02
 */
@Service
public class DrugServiceImpl implements IDrugService
{
    @Autowired
    private DrugMapper drugMapper;

    @Autowired
    private DrugInMapper drugInMapper;  // 注入

    @Autowired
    private DrugOutMapper drugOutMapper;  // 注入

    @Autowired
    private PrescriptionDetailMapper prescriptionDetailMapper;  // 注入

    /**
     * 查询药品信息
     *
     * @param drugId 药品信息主键
     * @return 药品信息
     */
    @Override
    public Drug selectDrugByDrugId(Long drugId)
    {
        return drugMapper.selectDrugByDrugId(drugId);
    }

    /**
     * 查询药品信息列表
     *
     * @param drug 药品信息
     * @return 药品信息
     */
    @Override
    public List<Drug> selectDrugList(Drug drug)
    {
        return drugMapper.selectDrugList(drug);
    }

    /**
     * 新增药品信息
     */
    @Override
    public int insertDrug(Drug drug)
    {
        // 药品名称唯一性校验
        if (drug.getDrugName() != null) {
            Drug checkDrug = new Drug();
            checkDrug.setDrugName(drug.getDrugName());
            int count = drugMapper.checkDrugNameUnique(checkDrug);
            if (count > 0) {
                throw new ServiceException("药品名称 '" + drug.getDrugName() + "' 已存在");
            }
        }

        return drugMapper.insertDrug(drug);
    }

    /**
     * 修改药品信息
     */
    @Override
    public int updateDrug(Drug drug)
    {
        // 药品名称唯一性校验（排除自身）
        if (drug.getDrugName() != null) {
            Drug checkDrug = new Drug();
            checkDrug.setDrugName(drug.getDrugName());
            checkDrug.setDrugId(drug.getDrugId());
            int count = drugMapper.checkDrugNameUnique(checkDrug);
            if (count > 0) {
                throw new ServiceException("药品名称 '" + drug.getDrugName() + "' 已存在");
            }
        }

        return drugMapper.updateDrug(drug);
    }

    /**
     * 批量删除药品信息
     *
     * @param drugIds 需要删除的药品信息主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteDrugByDrugIds(Long[] drugIds)
    {
        // 检查每个药品是否被引用
        for (Long drugId : drugIds) {
            checkDrugCanBeDeleted(drugId);
        }

        return drugMapper.deleteDrugByDrugIds(drugIds);
    }

    /**
     * 删除药品信息信息
     *
     * @param drugId 药品信息主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteDrugByDrugId(Long drugId)
    {
        // 检查药品是否可以被删除
        checkDrugCanBeDeleted(drugId);

        return drugMapper.deleteDrugByDrugId(drugId);
    }

    /**
     * 检查药品是否可以被删除
     * @param drugId 药品ID
     */
    private void checkDrugCanBeDeleted(Long drugId) {
        Drug drug = drugMapper.selectDrugByDrugId(drugId);
        if (drug == null) {
            throw new ServiceException("药品不存在");
        }

        // 1. 检查是否有入库记录
        int inCount = drugInMapper.countByDrugId(drugId);
        if (inCount > 0) {
            throw new ServiceException("药品【" + drug.getDrugName() + "】存在 " + inCount + " 条入库记录，无法删除");
        }

        // 2. 检查是否有出库记录
        int outCount = drugOutMapper.countByDrugId(drugId);
        if (outCount > 0) {
            throw new ServiceException("药品【" + drug.getDrugName() + "】存在 " + outCount + " 条出库记录，无法删除");
        }

        // 3. 检查是否有处方明细引用
        int detailCount = prescriptionDetailMapper.countByDrugId(drugId);
        if (detailCount > 0) {
            throw new ServiceException("药品【" + drug.getDrugName() + "】存在于 " + detailCount + " 条处方明细中，无法删除");
        }
    }
}