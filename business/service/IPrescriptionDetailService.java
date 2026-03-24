package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.PrescriptionDetail;

/**
 * 处方明细Service接口
 *
 * @author Mr.Chang
 * @date 2026-02
 */
public interface IPrescriptionDetailService 
{
    /**
     * 查询处方明细
     * 
     * @param detailId 处方明细主键
     * @return 处方明细
     */
    public PrescriptionDetail selectPrescriptionDetailByDetailId(Long detailId);

    /**
     * 查询处方明细列表
     * 
     * @param prescriptionDetail 处方明细
     * @return 处方明细集合
     */
    public List<PrescriptionDetail> selectPrescriptionDetailList(PrescriptionDetail prescriptionDetail);

    /**
     * 新增处方明细
     * 
     * @param prescriptionDetail 处方明细
     * @return 结果
     */
    public int insertPrescriptionDetail(PrescriptionDetail prescriptionDetail);

    /**
     * 修改处方明细
     * 
     * @param prescriptionDetail 处方明细
     * @return 结果
     */
    public int updatePrescriptionDetail(PrescriptionDetail prescriptionDetail);

    /**
     * 批量删除处方明细
     * 
     * @param detailIds 需要删除的处方明细主键集合
     * @return 结果
     */
    public int deletePrescriptionDetailByDetailIds(Long[] detailIds);

    /**
     * 删除处方明细信息
     * 
     * @param detailId 处方明细主键
     * @return 结果
     */
    public int deletePrescriptionDetailByDetailId(Long detailId);
}
