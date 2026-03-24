package com.ruoyi.business.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.business.mapper.PrescriptionMapper;
import com.ruoyi.business.domain.Prescription;
import com.ruoyi.business.service.IPrescriptionService;

/**
 * 处方Service业务层处理
 *
 * @author Mr.Chang
 * @date 2026-02
 */
@Service
public class PrescriptionServiceImpl implements IPrescriptionService 
{
    @Autowired
    private PrescriptionMapper prescriptionMapper;

    /**
     * 查询处方
     * 
     * @param prescriptionId 处方主键
     * @return 处方
     */
    @Override
    public Prescription selectPrescriptionByPrescriptionId(Long prescriptionId)
    {
        return prescriptionMapper.selectPrescriptionByPrescriptionId(prescriptionId);
    }

    /**
     * 查询处方列表
     * 
     * @param prescription 处方
     * @return 处方
     */
    @Override
    public List<Prescription> selectPrescriptionList(Prescription prescription)
    {
        return prescriptionMapper.selectPrescriptionList(prescription);
    }

    /**
     * 新增处方
     * 
     * @param prescription 处方
     * @return 结果
     */
    @Override
    public int insertPrescription(Prescription prescription)
    {
        return prescriptionMapper.insertPrescription(prescription);
    }

    /**
     * 修改处方
     * 
     * @param prescription 处方
     * @return 结果
     */
    @Override
    public int updatePrescription(Prescription prescription)
    {
        return prescriptionMapper.updatePrescription(prescription);
    }

    /**
     * 批量删除处方
     * 
     * @param prescriptionIds 需要删除的处方主键
     * @return 结果
     */
    @Override
    public int deletePrescriptionByPrescriptionIds(Long[] prescriptionIds)
    {
        return prescriptionMapper.deletePrescriptionByPrescriptionIds(prescriptionIds);
    }

    /**
     * 删除处方信息
     * 
     * @param prescriptionId 处方主键
     * @return 结果
     */
    @Override
    public int deletePrescriptionByPrescriptionId(Long prescriptionId)
    {
        return prescriptionMapper.deletePrescriptionByPrescriptionId(prescriptionId);
    }
}
