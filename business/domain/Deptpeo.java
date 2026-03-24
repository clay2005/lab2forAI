package com.ruoyi.business.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;


public class Deptpeo {
    private String DepartmentName;
    private int TotalVisits;
    private int AdmissionsDuringPeriod;

    public String getDepartmentName() {
        return DepartmentName;
    }

    public void setDepartmentName(String departmentName) {
        DepartmentName = departmentName;
    }

    public int getTotalVisits() {
        return TotalVisits;
    }

    public void setTotalVisits(int totalVisits) {
        TotalVisits = totalVisits;
    }

    public int getAdmissionsDuringPeriod() {
        return AdmissionsDuringPeriod;
    }

    public void setAdmissionsDuringPeriod(int admissionsDuringPeriod) {
        AdmissionsDuringPeriod = admissionsDuringPeriod;
    }

    @Override
    public String toString() {
        return "Deptpeo{" +
                "DepartmentName='" + DepartmentName + '\'' +
                ", TotalVisits=" + TotalVisits +
                ", AdmissionsDuringPeriod=" + AdmissionsDuringPeriod +
                '}';
    }
}
