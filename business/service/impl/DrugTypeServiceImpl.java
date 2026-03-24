package com.ruoyi.business.service.impl;

import java.util.List;

import com.ruoyi.business.mapper.DrugMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.business.mapper.DrugTypeMapper;
import com.ruoyi.business.domain.DrugType;
import com.ruoyi.business.service.IDrugTypeService;
import com.ruoyi.common.exception.ServiceException;  // 导入

/**
 * 药品类型Service业务层处理
 *
 * @author Mr.Chang
 * @date 2026-02
 */
@Service
public class DrugTypeServiceImpl implements IDrugTypeService
{
    @Autowired
    private DrugTypeMapper drugTypeMapper;

    @Autowired
    private DrugMapper drugMapper;
    /**
     * 查询药品类型
     *
     * @param typeId 药品类型主键
     * @return 药品类型
     */
    @Override
    public DrugType selectDrugTypeByTypeId(Long typeId)
    {
        return drugTypeMapper.selectDrugTypeByTypeId(typeId);
    }

    /**
     * 查询药品类型列表
     *
     * @param drugType 药品类型
     * @return 药品类型
     */
    @Override
    public List<DrugType> selectDrugTypeList(DrugType drugType)
    {
        return drugTypeMapper.selectDrugTypeList(drugType);
    }

    /**
     * 新增药品类型
     *
     * @param drugType 药品类型
     * @return 结果
     */
    @Override
    public int insertDrugType(DrugType drugType)
    {
        // 检查类型名称是否为空
        if (drugType.getTypeName() == null || drugType.getTypeName().trim().isEmpty()) {
            throw new ServiceException("药品类型名称不能为空");
        }

        // 检查类型名称是否唯一
        int count = drugTypeMapper.checkDrugTypeNameUnique(drugType.getTypeName(), null);
        if (count > 0) {
            throw new ServiceException("药品类型名称 '" + drugType.getTypeName() + "' 已存在");
        }

        return drugTypeMapper.insertDrugType(drugType);
    }

    /**
     * 修改药品类型
     *
     * @param drugType 药品类型
     * @return 结果
     */
    @Override
    public int updateDrugType(DrugType drugType)
    {
        // 检查类型名称是否为空
        if (drugType.getTypeName() == null || drugType.getTypeName().trim().isEmpty()) {
            throw new ServiceException("药品类型名称不能为空");
        }

        // 检查类型名称是否唯一（排除自身）
        int count = drugTypeMapper.checkDrugTypeNameUnique(drugType.getTypeName(), drugType.getTypeId());
        if (count > 0) {
            throw new ServiceException("药品类型名称 '" + drugType.getTypeName() + "' 已存在");
        }

        return drugTypeMapper.updateDrugType(drugType);
    }

    /**
     * 批量删除药品类型
     *
     * @param typeIds 需要删除的药品类型主键
     * @return 结果
     */
    @Override
    public int deleteDrugTypeByTypeIds(Long[] typeIds)
    {
        // 检查是否有药品关联此类型
        for (Long typeId : typeIds) {
             // 这里可以添加检查逻辑，如果有药品引用此类型，则不允许删除
             int count = drugMapper.countByTypeId(typeId);
             if (count > 0) {
                 throw new ServiceException("该药品类型已被药品引用，无法删除");
             }
        }

        return drugTypeMapper.deleteDrugTypeByTypeIds(typeIds);
    }

    /**
     * 删除药品类型信息
     *
     * @param typeId 药品类型主键
     * @return 结果
     */
    @Override
    public int deleteDrugTypeByTypeId(Long typeId)
    {
        // 可选：检查是否有药品关联此类型
         int count = drugMapper.countByTypeId(typeId);
         if (count > 0) {
             throw new ServiceException("该药品类型已被药品引用，无法删除");
         }

        return drugTypeMapper.deleteDrugTypeByTypeId(typeId);
    }
}