package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.PrescriptionDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 处方明细Mapper接口
 *
 * @author Mr.Chang
 * @date 2026-02
 */
@Mapper
public interface PrescriptionDetailMapper 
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
     * 统计指定药品的处方明细数量
     *
     * @param drugId 药品ID
     * @return 处方明细数量
     */
    public int countByDrugId(@Param("drugId") Long drugId);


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
     * 删除处方明细
     * 
     * @param detailId 处方明细主键
     * @return 结果
     */
    public int deletePrescriptionDetailByDetailId(Long detailId);

    /**
     * 批量删除处方明细
     * 
     * @param detailIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePrescriptionDetailByDetailIds(Long[] detailIds);
}
