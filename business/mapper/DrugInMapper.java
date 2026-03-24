package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.DrugIn;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 药品入库Mapper接口
 *
 * @author Mr.Chang
 * @date 2025-03
 */
@Mapper
public interface DrugInMapper
{
    /**
     * 查询药品入库
     *
     * @param inId 药品入库主键
     * @return 药品入库
     */
    public DrugIn selectDrugInByInId(Long inId);

    /**
     * 查询药品入库列表
     *
     * @param drugIn 药品入库
     * @return 药品入库集合
     */
    public List<DrugIn> selectDrugInList(DrugIn drugIn);

    /**
     * 统计指定药品的入库记录数量
     *
     * @param drugId 药品ID
     * @return 入库记录数量
     */
    public int countByDrugId(@Param("drugId") Long drugId);

    /**
     * 新增药品入库
     *
     * @param drugIn 药品入库
     * @return 结果
     */
    public int insertDrugIn(DrugIn drugIn);

    /**
     * 修改药品入库
     *
     * @param drugIn 药品入库
     * @return 结果
     */
    public int updateDrugIn(DrugIn drugIn);

    /**
     * 删除药品入库
     *
     * @param inId 药品入库主键
     * @return 结果
     */
    public int deleteDrugInByInId(Long inId);

    /**
     * 批量删除药品入库
     *
     * @param inIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDrugInByInIds(Long[] inIds);
}