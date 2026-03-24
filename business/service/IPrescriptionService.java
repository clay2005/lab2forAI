package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.Prescription;

/**
 * 处方Service接口
 *
 * @author Mr.Chang
 * @date 2026-02
 */
public interface IPrescriptionService 
{
    /**
     * 查询处方
     * 
     * @param prescriptionId 处方主键
     * @return 处方
     */
    public Prescription selectPrescriptionByPrescriptionId(Long prescriptionId);

    /**
     * 查询处方列表
     * 
     * @param prescription 处方
     * @return 处方集合
     */
    public List<Prescription> selectPrescriptionList(Prescription prescription);

    /**
     * 新增处方
     * 
     * @param prescription 处方
     * @return 结果
     */
    public int insertPrescription(Prescription prescription);

    /**
     * 修改处方
     * 
     * @param prescription 处方
     * @return 结果
     */
    public int updatePrescription(Prescription prescription);

    /**
     * 批量删除处方
     * 
     * @param prescriptionIds 需要删除的处方主键集合
     * @return 结果
     */
    public int deletePrescriptionByPrescriptionIds(Long[] prescriptionIds);

    /**
     * 删除处方信息
     * 
     * @param prescriptionId 处方主键
     * @return 结果
     */
    public int deletePrescriptionByPrescriptionId(Long prescriptionId);
}
