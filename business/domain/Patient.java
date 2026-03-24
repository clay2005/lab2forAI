package com.ruoyi.business.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import javax.validation.constraints.Min;
import javax.validation.constraints.Max;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.PastOrPresent;

/**
 * 病人对象 patient
 *
 * @author Mr.Chang
 * @date 2026-02
 */
public class Patient extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 病人ID */
    private Long patientId;

    /** 病人姓名 */
    @Excel(name = "病人姓名")
    @NotNull(message = "病人姓名不能为空")
    private String patientName;

    /** 年龄 - 使用String接收前端传入的值 */
    @Excel(name = "年龄")
    @NotNull(message = "病人年龄不能为空")
    private String ageStr;  // 新增：用于接收前端传入的年龄值

    /** 年龄（实际存储用） */
    private Long age;

    /** 性别 */
    @Excel(name = "性别")
    @NotNull(message = "性别不能为空")
    private String gender;

    /** 部门 */
    @Excel(name = "部门")
    @NotNull(message = "所属科室不能为空")
    private Long deptId;

    /** 入院日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入院日期", width = 30, dateFormat = "yyyy-MM-dd")
    @NotNull(message = "入院日期不能为空")
    @PastOrPresent(message = "入院日期不能选择未来时间")
    private Date checkinDate;

    public void setPatientId(Long patientId)
    {
        this.patientId = patientId;
    }

    public Long getPatientId()
    {
        return patientId;
    }

    public void setPatientName(String patientName)
    {
        this.patientName = patientName;
    }

    public String getPatientName()
    {
        return patientName;
    }

    // age 的 getter/setter
    public Long getAge()
    {
        return age;
    }

    public void setAge(Long age)
    {
        this.age = age;
        if (age != null) {
            this.ageStr = age.toString();
        }
    }

    // ageStr 的 getter/setter
    public String getAgeStr() {
        return ageStr;
    }

    public void setAgeStr(String ageStr) {
        this.ageStr = ageStr;

        // 验证年龄格式 - 空字符串或空白字符串也视为非法
        if (ageStr == null || ageStr.trim().isEmpty()) {
            throw new IllegalArgumentException("年龄不能为空");
        }

        // 去除首尾空格后进行验证
        String trimmedAgeStr = ageStr.trim();

        try {
            // 先尝试解析为Double，检查是否为数字
            double doubleValue = Double.parseDouble(trimmedAgeStr);

            // 检查是否为整数
            if (doubleValue != Math.floor(doubleValue)) {
                throw new IllegalArgumentException("年龄必须为整数");
            }

            // 检查年龄范围
            if (doubleValue < 1) {
                throw new IllegalArgumentException("年龄不能小于1");
            }
            if (doubleValue > 150) {
                throw new IllegalArgumentException("年龄不能大于150");
            }

            this.age = (long) doubleValue;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("年龄必须为数值型");
        }
    }

    public void setGender(String gender)
    {
        this.gender = gender;
    }

    public String getGender()
    {
        return gender;
    }

    public void setDeptId(Long deptId)
    {
        this.deptId = deptId;
    }

    public Long getDeptId()
    {
        return deptId;
    }

    public void setCheckinDate(Date checkinDate)
    {
        this.checkinDate = checkinDate;
    }

    public Date getCheckinDate()
    {
        return checkinDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("patientId", getPatientId())
                .append("patientName", getPatientName())
                .append("age", getAge())
                .append("gender", getGender())
                .append("deptId", getDeptId())
                .append("checkinDate", getCheckinDate())
                .toString();
    }
}