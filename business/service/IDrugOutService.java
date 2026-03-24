package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.DrugOut;

/**
 * 药品出库Service接口
 *
 * @author Mr.Chang
 * @date 2026-02
 */
public interface IDrugOutService 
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
     * 批量删除药品出库
     * 
     * @param outIds 需要删除的药品出库主键集合
     * @return 结果
     */
    public int deleteDrugOutByOutIds(Long[] outIds);

    /**
     * 删除药品出库信息
     * 
     * @param outId 药品出库主键
     * @return 结果
     */
    public int deleteDrugOutByOutId(Long outId);
}
