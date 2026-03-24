package com.ruoyi.business.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 药品信息对象 drug
 *
 * @author Mr.Chang
 * @date 2026-02
 */
public class Drug extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 药品ID */
    private Long drugId;

    /** 药品名称 */
    @Excel(name = "药品名称")
    @NotBlank(message = "药品名称不能为空")
    private String drugName;

    /** 药品类型ID */
    @Excel(name = "药品类型ID")
    @NotNull(message = "药品类型ID不能为空")
    private Long typeId;

    /** 当前库存量（用于前端接收） */
    @Excel(name = "当前库存量")
    private String quantityStr;

    /** 当前库存量（实际存储用） */
    private Long quantity;

    /** 单价 */
    @Excel(name = "单价")
    @DecimalMin(value = "0.01", message = "单价必须大于0")
    @NotNull(message = "单价不能为空值")
    private BigDecimal price;

    public void setDrugId(Long drugId)
    {
        this.drugId = drugId;
    }

    public Long getDrugId()
    {
        return drugId;
    }

    public void setDrugName(String drugName)
    {
        this.drugName = drugName;
    }

    public String getDrugName()
    {
        return drugName;
    }

    public void setTypeId(Long typeId)
    {
        this.typeId = typeId;
    }

    public Long getTypeId()
    {
        return typeId;
    }

    // quantity 的 getter/setter
    public Long getQuantity()
    {
        return quantity;
    }

    public void setQuantity(Long quantity)
    {
        this.quantity = quantity;
        if (quantity != null) {
            this.quantityStr = quantity.toString();
        }
    }

    // quantityStr 的 getter/setter - 用于前端接收
    public String getQuantityStr() {
        return quantityStr;
    }

    public void setQuantityStr(String quantityStr) {
        this.quantityStr = quantityStr;
        // 尝试将字符串转换为整数
        if (quantityStr != null && !quantityStr.trim().isEmpty()) {
            try {
                // 先尝试解析为Double，检查是否为整数
                double doubleValue = Double.parseDouble(quantityStr);
                if (doubleValue != Math.floor(doubleValue)) {
                    throw new IllegalArgumentException("库存量必须为整数");  // 抛出IllegalArgumentException
                }
                // 检查是否为负数
                if (doubleValue < 0) {
                    throw new IllegalArgumentException("库存量不能为负数");  // 抛出IllegalArgumentException
                }
                this.quantity = (long) doubleValue;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("库存量格式不正确");  // 抛出IllegalArgumentException
            }
        } else {
            this.quantity = null;
        }
    }

    public void setPrice(BigDecimal price)
    {
        this.price = price;
    }

    public BigDecimal getPrice()
    {
        return price;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("drugId", getDrugId())
                .append("drugName", getDrugName())
                .append("typeId", getTypeId())
                .append("quantity", getQuantity())
                .append("price", getPrice())
                .toString();
    }
}