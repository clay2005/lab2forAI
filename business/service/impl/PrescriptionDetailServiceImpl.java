package com.ruoyi.business.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.business.mapper.PrescriptionDetailMapper;
import com.ruoyi.business.domain.PrescriptionDetail;
import com.ruoyi.business.service.IPrescriptionDetailService;

/**
 * 处方明细Service业务层处理
 *
 * @author Mr.Chang
 * @date 2026-02
 */
@Service
public class PrescriptionDetailServiceImpl implements IPrescriptionDetailService 
{
    @Autowired
    private PrescriptionDetailMapper prescriptionDetailMapper;

    /**
     * 查询处方明细
     * 
     * @param detailId 处方明细主键
     * @return 处方明细
     */
    @Override
    public PrescriptionDetail selectPrescriptionDetailByDetailId(Long detailId)
    {
        return prescriptionDetailMapper.selectPrescriptionDetailByDetailId(detailId);
    }

    /**
     * 查询处方明细列表
     * 
     * @param prescriptionDetail 处方明细
     * @return 处方明细
     */
    @Override
    public List<PrescriptionDetail> selectPrescriptionDetailList(PrescriptionDetail prescriptionDetail)
    {
        return prescriptionDetailMapper.selectPrescriptionDetailList(prescriptionDetail);
    }

    /**
     * 新增处方明细
     * 
     * @param prescriptionDetail 处方明细
     * @return 结果
     */
    @Override
    public int insertPrescriptionDetail(PrescriptionDetail prescriptionDetail)
    {
        return prescriptionDetailMapper.insertPrescriptionDetail(prescriptionDetail);
    }

    /**
     * 修改处方明细
     * 
     * @param prescriptionDetail 处方明细
     * @return 结果
     */
    @Override
    public int updatePrescriptionDetail(PrescriptionDetail prescriptionDetail)
    {
        return prescriptionDetailMapper.updatePrescriptionDetail(prescriptionDetail);
    }

    /**
     * 批量删除处方明细
     * 
     * @param detailIds 需要删除的处方明细主键
     * @return 结果
     */
    @Override
    public int deletePrescriptionDetailByDetailIds(Long[] detailIds)
    {
        return prescriptionDetailMapper.deletePrescriptionDetailByDetailIds(detailIds);
    }

    /**
     * 删除处方明细信息
     * 
     * @param detailId 处方明细主键
     * @return 结果
     */
    @Override
    public int deletePrescriptionDetailByDetailId(Long detailId)
    {
        return prescriptionDetailMapper.deletePrescriptionDetailByDetailId(detailId);
    }
}
