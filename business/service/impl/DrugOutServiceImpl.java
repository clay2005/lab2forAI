package com.ruoyi.business.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.mapper.DrugOutMapper;
import com.ruoyi.business.mapper.DrugMapper;  // 导入 DrugMapper
import com.ruoyi.business.domain.DrugOut;
import com.ruoyi.business.domain.Drug;  // 导入 Drug
import com.ruoyi.business.service.IDrugOutService;
import com.ruoyi.common.exception.ServiceException;

/**
 * 药品出库Service业务层处理
 *
 * @author Mr.Chang
 * @date 2026-02
 */
@Service
public class DrugOutServiceImpl implements IDrugOutService
{
    @Autowired
    private DrugOutMapper drugOutMapper;

    @Autowired
    private DrugMapper drugMapper;  // 注入 DrugMapper

    /**
     * 查询药品出库
     *
     * @param outId 药品出库主键
     * @return 药品出库
     */
    @Override
    public DrugOut selectDrugOutByOutId(Long outId)
    {
        return drugOutMapper.selectDrugOutByOutId(outId);
    }

    /**
     * 查询药品出库列表
     *
     * @param drugOut 药品出库
     * @return 药品出库
     */
    @Override
    public List<DrugOut> selectDrugOutList(DrugOut drugOut)
    {
        return drugOutMapper.selectDrugOutList(drugOut);
    }

    /**
     * 新增药品出库
     *
     * @param drugOut 药品出库
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertDrugOut(DrugOut drugOut)
    {
        // 1. 检查库存是否充足
        Drug drug = drugMapper.selectDrugByDrugId(drugOut.getDrugId());
        if (drug == null) {
            throw new ServiceException("药品不存在");
        }
        if (drug.getQuantity() < drugOut.getQuantity()) {
            throw new ServiceException("库存不足，当前库存：" + drug.getQuantity());
        }

        // 2. 插入出库记录
        int result = drugOutMapper.insertDrugOut(drugOut);

        // 3. 更新药品库存
        drug.setQuantity(drug.getQuantity() - drugOut.getQuantity());
        drugMapper.updateDrug(drug);

        return result;
    }

    /**
     * 修改药品出库
     *
     * @param drugOut 药品出库
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateDrugOut(DrugOut drugOut)
    {
        // 获取原始出库记录
        DrugOut oldDrugOut = drugOutMapper.selectDrugOutByOutId(drugOut.getOutId());
        if (oldDrugOut == null) {
            throw new ServiceException("出库记录不存在");
        }

        // 计算库存变化差值
        Long quantityDiff = drugOut.getQuantity() - oldDrugOut.getQuantity();

        // 如果数量增加，需要检查库存是否充足
        if (quantityDiff > 0) {
            Drug drug = drugMapper.selectDrugByDrugId(drugOut.getDrugId());
            if (drug.getQuantity() < quantityDiff) {
                throw new ServiceException("库存不足，无法增加出库数量");
            }
        }

        // 更新出库记录
        int result = drugOutMapper.updateDrugOut(drugOut);

        // 更新药品库存（减少差值，因为出库增加意味着库存减少）
        if (quantityDiff != 0) {
            Drug drug = drugMapper.selectDrugByDrugId(drugOut.getDrugId());
            drug.setQuantity(drug.getQuantity() - quantityDiff);
            drugMapper.updateDrug(drug);
        }

        return result;
    }

    /**
     * 批量删除药品出库
     *
     * @param outIds 需要删除的药品出库主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteDrugOutByOutIds(Long[] outIds)
    {
        // 遍历删除每条出库记录，并更新库存
        for (Long outId : outIds) {
            DrugOut drugOut = drugOutMapper.selectDrugOutByOutId(outId);
            if (drugOut != null) {
                // 删除出库记录
                drugOutMapper.deleteDrugOutByOutId(outId);

                // 增加药品库存（因为出库记录被删除了）
                Drug drug = drugMapper.selectDrugByDrugId(drugOut.getDrugId());
                if (drug != null) {
                    drug.setQuantity(drug.getQuantity() + drugOut.getQuantity());
                    drugMapper.updateDrug(drug);
                }
            }
        }

        return outIds.length;
    }

    /**
     * 删除药品出库信息
     *
     * @param outId 药品出库主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteDrugOutByOutId(Long outId)
    {
        // 获取出库记录
        DrugOut drugOut = drugOutMapper.selectDrugOutByOutId(outId);
        if (drugOut == null) {
            return 0;
        }

        // 删除出库记录
        int result = drugOutMapper.deleteDrugOutByOutId(outId);

        // 增加药品库存（因为出库记录被删除了）
        Drug drug = drugMapper.selectDrugByDrugId(drugOut.getDrugId());
        if (drug != null) {
            drug.setQuantity(drug.getQuantity() + drugOut.getQuantity());
            drugMapper.updateDrug(drug);
        }

        return result;
    }
}