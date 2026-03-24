package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.DrugOut;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 药品出库Mapper接口
 *
 * @author Mr.Chang
 * @date 2026-02
 */
@Mapper
public interface DrugOutMapper 
{
    /**
     * 查询药品出库
     * 
     * @param outId 药品出库主键
     * @return 药品出库
     */
    public DrugOut selectDrugOutByOutId(Long outId);

    /**
     * 查询药品出库列表
     * 
     * @param drugOut 药品出库
     * @return 药品出库集合
     */
    public List<DrugOut> selectDrugOutList(DrugOut drugOut);

    /**
     * 统计指定药品的出库记录数量
     *
     * @param drugId 药品ID
     * @return 出库记录数量
     */
    public int countByDrugId(@Param("drugId") Long drugId);

    /**
     * 新增药品出库
     * 
     * @param drugOut 药品出库
     * @return 结果
     */
    public int insertDrugOut(DrugOut drugOut);

    /**
     * 修改药品出库
     * 
     * @param drugOut 药品出库
     * @return 结果
     */
    public int updateDrugOut(DrugOut drugOut);

    /**
     * 删除药品出库
     * 
     * @param outId 药品出库主键
     * @return 结果
     */
    public int deleteDrugOutByOutId(Long outId);

    /**
     * 批量删除药品出库
     * 
     * @param outIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDrugOutByOutIds(Long[] outIds);
}
