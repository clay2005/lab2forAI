package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.Drug;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 药品信息Mapper接口
 *
 * @author Mr.Chang
 * @date 2026-02
 */
@Mapper
public interface DrugMapper
{
    /**
     * 查询药品信息
     *
     * @param drugId 药品信息主键
     * @return 药品信息
     */
    public Drug selectDrugByDrugId(Long drugId);

    /**
     * 查询药品信息列表
     *
     * @param drug 药品信息
     * @return 药品信息集合
     */
    public List<Drug> selectDrugList(Drug drug);

    /**
     * 检查药品名称是否唯一
     *
     * @param drug 药品信息
     * @return 结果
     */
    public int checkDrugNameUnique(Drug drug);

    /**
     * 新增药品信息
     *
     * @param drug 药品信息
     * @return 结果
     */
    public int insertDrug(Drug drug);

    /**
     * 修改药品信息
     *
     * @param drug 药品信息
     * @return 结果
     */
    public int updateDrug(Drug drug);

    /**
     * 删除药品信息
     *
     * @param drugId 药品信息主键
     * @return 结果
     */
    public int deleteDrugByDrugId(Long drugId);

    /**
     * 批量删除药品信息
     *
     * @param drugIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDrugByDrugIds(Long[] drugIds);

    /**
     * 统计指定药品类型下的药品数量
     *
     * @param typeId 药品类型ID
     * @return 药品数量
     */
    public int countByTypeId(@Param("typeId") Long typeId);
}