package com.ruoyi.business.service.impl;

import java.util.List;

import com.ruoyi.business.domain.Drug;
import com.ruoyi.business.mapper.DrugMapper;
import com.ruoyi.common.exception.ServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.mapper.DrugInMapper;
import com.ruoyi.business.domain.DrugIn;
import com.ruoyi.business.service.IDrugInService;

/**
 * 药品入库Service业务层处理
 *
 * @author Mr.Chang
 * @date 2026-02
 */
@Service
public class DrugInServiceImpl implements IDrugInService
{
    @Autowired
    private DrugInMapper drugInMapper;
    @Autowired
    private DrugMapper drugMapper;

    // 不再需要 DrugMapper，因为触发器处理库存

    /**
     * 查询药品入库
     *
     * @param inId 药品入库主键
     * @return 药品入库
     */
    @Override
    public DrugIn selectDrugInByInId(Long inId)
    {
        return drugInMapper.selectDrugInByInId(inId);
    }

    /**
     * 查询药品入库列表
     *
     * @param drugIn 药品入库
     * @return 药品入库
     */
    @Override
    public List<DrugIn> selectDrugInList(DrugIn drugIn)
    {
        return drugInMapper.selectDrugInList(drugIn);
    }

    /**
     * 新增药品入库
     *
     * @param drugIn 药品入库
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertDrugIn(DrugIn drugIn)
    {
        // 只插入入库记录，触发器会自动更新库存
        return drugInMapper.insertDrugIn(drugIn);
    }

    /**
     * 修改药品入库
     *
     * @param drugIn 药品入库
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateDrugIn(DrugIn drugIn)
    {
        // 获取原始入库记录
        DrugIn oldDrugIn = drugInMapper.selectDrugInByInId(drugIn.getInId());
        if (oldDrugIn == null) {
            throw new ServiceException("入库记录不存在");
        }

        // 计算库存变化差值（新数量 - 旧数量）
        Long quantityDiff = drugIn.getQuantity() - oldDrugIn.getQuantity();

        // 更新入库记录
        int result = drugInMapper.updateDrugIn(drugIn);

        // 如果数量有变化，手动更新药品库存
        if (quantityDiff != 0) {
            // 获取当前药品
            Drug drug = drugMapper.selectDrugByDrugId(drugIn.getDrugId());
            if (drug == null) {
                throw new ServiceException("药品不存在");
            }

            // 更新库存（入库增加库存，所以加上差值）
            // 如果 quantityDiff 为正，表示增加库存；为负，表示减少库存
            Long newStock = drug.getQuantity() + quantityDiff;

            // 确保库存不为负数
            if (newStock < 0) {
                throw new ServiceException("修改后会导致库存为负数，当前库存：" + drug.getQuantity() +
                        "，修改差值：" + quantityDiff);
            }

            drug.setQuantity(newStock);

            // 更新药品库存
            drugMapper.updateDrug(drug);

        }

        return result;
    }

    /**
     * 批量删除药品入库
     *
     * @param inIds 需要删除的药品入库主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteDrugInByInIds(Long[] inIds)
    {
        // 注意：删除操作需要手动处理库存，因为触发器可能只处理 INSERT
        // 方案1：先查询再删除（需要保留 DrugMapper）
        // 方案2：在数据库中也创建 DELETE 触发器

        return drugInMapper.deleteDrugInByInIds(inIds);
    }

    /**
     * 删除药品入库信息
     *
     * @param inId 药品入库主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteDrugInByInId(Long inId)
    {
        return drugInMapper.deleteDrugInByInId(inId);
    }
}