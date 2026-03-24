package com.ruoyi.business.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 处方对象 prescription
 *
 * @author Mr.Chang
 * @date 2026-02
 */
public class Prescription extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 处方ID */
    private Long prescriptionId;

    /** 病人ID */
    @Excel(name = "病人ID")
    private Long patientId;

    /** 开药医生ID */
    @Excel(name = "开药医生ID")
    private Long doctorId;

    /** 处方名称 */
    @Excel(name = "处方名称")
    private String prescripName;

    /** 处方总费用 */
    @Excel(name = "处方总费用")
    private BigDecimal totalCost;

    public void setPrescriptionId(Long prescriptionId) 
    {
        this.prescriptionId = prescriptionId;
    }

    public Long getPrescriptionId() 
    {
        return prescriptionId;
    }
    public void setPatientId(Long patientId) 
    {
        this.patientId = patientId;
    }

    public Long getPatientId() 
    {
        return patientId;
    }
    public void setDoctorId(Long doctorId) 
    {
        this.doctorId = doctorId;
    }

    public Long getDoctorId() 
    {
        return doctorId;
    }
    public void setPrescripName(String prescripName)
    {
        this.prescripName = prescripName;
    }

    public String getPrescripName()
    {
        return prescripName;
    }
    public void setTotalCost(BigDecimal totalCost) 
    {
        this.totalCost = totalCost;
    }

    public BigDecimal getTotalCost() 
    {
        return totalCost;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("prescriptionId", getPrescriptionId())
            .append("patientId", getPatientId())
            .append("doctorId", getDoctorId())
            .append("prescripName", getPrescripName())
            .append("totalCost", getTotalCost())
            .toString();
    }
}
