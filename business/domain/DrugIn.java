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
 * 药品入库对象 drug_in
 *
 * @author Mr.Chang
 * @date 2026-02
 */
public class DrugIn extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 入库记录ID */
    private Long inId;

    /** 药品ID */
    @Excel(name = "药品ID")
    @NotNull(message = "药品ID不能为空值")
    private Long drugId;

    /** 入库数量 */
    @Excel(name = "入库数量")
    @Min(value = 1, message = "入库数量应该大于0")
    @NotNull(message = "入库数量不能为空值")
    private Long quantity;

    /** 入库日期 */
    @NotNull(message = "入库日期不能为空值")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入库日期", width = 30, dateFormat = "yyyy-MM-dd")
    @PastOrPresent(message = "入库日期不能选择未来时间")  // 允许今天和过去
    private Date inDate;

    public void setInId(Long inId) 
    {
        this.inId = inId;
    }

    public Long getInId() 
    {
        return inId;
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
    public void setInDate(Date inDate) 
    {
        this.inDate = inDate;
    }

    public Date getInDate() 
    {
        return inDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("inId", getInId())
            .append("drugId", getDrugId())
            .append("quantity", getQuantity())
            .append("inDate", getInDate())
            .toString();
    }
}
