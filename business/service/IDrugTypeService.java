package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.DrugType;

/**
 * 药品类型Service接口
 *
 * @author Mr.Chang
 * @date 2026-02
 */
public interface IDrugTypeService 
{
    /**
     * 查询药品类型
     * 
     * @param typeId 药品类型主键
     * @return 药品类型
     */
    public DrugType selectDrugTypeByTypeId(Long typeId);

    /**
     * 查询药品类型列表
     * 
     * @param drugType 药品类型
     * @return 药品类型集合
     */
    public List<DrugType> selectDrugTypeList(DrugType drugType);

    /**
     * 新增药品类型
     * 
     * @param drugType 药品类型
     * @return 结果
     */
    public int insertDrugType(DrugType drugType);

    /**
     * 修改药品类型
     * 
     * @param drugType 药品类型
     * @return 结果
     */
    public int updateDrugType(DrugType drugType);

    /**
     * 批量删除药品类型
     * 
     * @param typeIds 需要删除的药品类型主键集合
     * @return 结果
     */
    public int deleteDrugTypeByTypeIds(Long[] typeIds);

    /**
     * 删除药品类型信息
     * 
     * @param typeId 药品类型主键
     * @return 结果
     */
    public int deleteDrugTypeByTypeId(Long typeId);
}
