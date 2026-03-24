package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import javax.validation.constraints.Min;

/**
 * 处方明细对象 prescription_detail
 *
 * @author Mr.Chang
 * @date 2026-02
 */
public class PrescriptionDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 处方明细ID */
    private Long detailId;

    /** 处方ID */
    @Excel(name = "处方ID")
    private Long prescriptionId;

    /** 药品ID */
    @Excel(name = "药品ID")
    private Long drugId;

    /** 药品数量 */
    @Excel(name = "药品数量")
    @Min(value = 1, message = "药品数量必须大于0")
    private Long quantity;

    public void setDetailId(Long detailId) 
    {
        this.detailId = detailId;
    }

    public Long getDetailId() 
    {
        return detailId;
    }
    public void setPrescriptionId(Long prescriptionId) 
    {
        this.prescriptionId = prescriptionId;
    }

    public Long getPrescriptionId() 
    {
        return prescriptionId;
    }
    public void setDrugId(Long drugId) 
    {
        this.drugId = drugId;
    }

    public Long getDrugId() 
    {
        return drugId;
    }
    public void setQuantity(Long quantity) 
    {
        this.quantity = quantity;
    }

    public Long getQuantity() 
    {
        return quantity;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("detailId", getDetailId())
            .append("prescriptionId", getPrescriptionId())
            .append("drugId", getDrugId())
            .append("quantity", getQuantity())
            .toString();
    }
}
