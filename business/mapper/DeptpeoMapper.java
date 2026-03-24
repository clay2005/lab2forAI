package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.Deptpeo;
import com.ruoyi.business.domain.Pojo;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;
import com.ruoyi.business.domain.Patient;
import com.ruoyi.business.domain.Department;

import java.util.List;

@Mapper
public interface DeptpeoMapper {
    //Employee  getEmployeeName(int id);


    public List<Deptpeo> GetDepartmentAdmissionStats(Pojo pojo);
}