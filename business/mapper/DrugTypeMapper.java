package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.DrugType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 药品类型Mapper接口
 *
 * @author Mr.Chang
 * @date 2026-02
 */
@Mapper
public interface DrugTypeMapper 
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
     * 检查药品类型名称是否唯一
     *
     * @param typeName 类型名称
     * @param typeId 类型ID（修改时排除自身）
     * @return 数量
     */
    public int checkDrugTypeNameUnique(@Param("typeName") String typeName, @Param("typeId") Long typeId);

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
     * 删除药品类型
     * 
     * @param typeId 药品类型主键
     * @return 结果
     */
    public int deleteDrugTypeByTypeId(Long typeId);

    /**
     * 批量删除药品类型
     * 
     * @param typeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDrugTypeByTypeIds(Long[] typeIds);
}
