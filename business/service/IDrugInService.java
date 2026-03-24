package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.DrugIn;

/**
 * 药品入库Service接口
 *
 * @author Mr.Chang
 * @date 2026-02
 */
public interface IDrugInService 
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
     * 批量删除药品入库
     * 
     * @param inIds 需要删除的药品入库主键集合
     * @return 结果
     */
    public int deleteDrugInByInIds(Long[] inIds);

    /**
     * 删除药品入库信息
     * 
     * @param inId 药品入库主键
     * @return 结果
     */
    public int deleteDrugInByInId(Long inId);
}
