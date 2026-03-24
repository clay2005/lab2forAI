package com.ruoyi.business.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import javax.validation.constraints.PastOrPresent;

/**
 * 收费对象 payment
 *
 * @author Mr.Chang
 * @date 2026-02
 */
public class Payment extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 收费记录ID */
    private Long paymentId;

    /** 处方ID */
    @Excel(name = "处方ID")
    private Long prescriptionId;

    /** 收费日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "收费日期", width = 30, dateFormat = "yyyy-MM-dd")
    @PastOrPresent(message = "收费日期不能选择未来时间")
    private Date paymentDate;

    /** 收费金额 */
    @Excel(name = "收费金额")
    private BigDecimal amount;

    public void setPaymentId(Long paymentId) 
    {
        this.paymentId = paymentId;
    }

    public Long getPaymentId() 
    {
        return paymentId;
    }
    public void setPrescriptionId(Long prescriptionId) 
    {
        this.prescriptionId = prescriptionId;
    }

    public Long getPrescriptionId() 
    {
        return prescriptionId;
    }
    public void setPaymentDate(Date paymentDate) 
    {
        this.paymentDate = paymentDate;
    }

    public Date getPaymentDate() 
    {
        return paymentDate;
    }
    public void setAmount(BigDecimal amount) 
    {
        this.amount = amount;
    }

    public BigDecimal getAmount() 
    {
        return amount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("paymentId", getPaymentId())
            .append("prescriptionId", getPrescriptionId())
            .append("paymentDate", getPaymentDate())
            .append("amount", getAmount())
            .toString();
    }
}
