package com.ruoyi.business.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.PastOrPresent;

/**
 * 药品出库对象 drug_out
 *
 * @author Mr.Chang
 * @date 2026-02
 */
public class DrugOut extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 出库记录ID */
    private Long outId;

    /** 药品ID */
    @Excel(name = "药品ID")
    @NotNull(message = "药品ID不能为空值")
    private Long drugId;

    /** 出库数量 */
    @Excel(name = "出库数量")
    @Min(value = 1, message = "出库数量应该大于0")
    @NotNull(message = "出库数量不能为空值")
    private Long quantity;

    /** 出库日期 */
    @NotNull(message = "出库日期不能为空值")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出库日期", width = 30, dateFormat = "yyyy-MM-dd")
    @PastOrPresent(message = "出库日期不能选择未来时间")
    private Date outDate;

    public void setOutId(Long outId) 
    {
        this.outId = outId;
    }

    public Long getOutId() 
    {
        return outId;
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
    public void setOutDate(Date outDate) 
    {
        this.outDate = outDate;
    }

    public Date getOutDate() 
    {
        return outDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("outId", getOutId())
            .append("drugId", getDrugId())
            .append("quantity", getQuantity())
            .append("outDate", getOutDate())
            .toString();
    }
}
