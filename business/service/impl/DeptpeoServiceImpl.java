package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.Deptpeo;
import com.ruoyi.business.domain.Pojo;
import com.ruoyi.business.mapper.DeptpeoMapper;
import com.ruoyi.business.mapper.DoctorMapper;
import com.ruoyi.business.service.DeptpeoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeptpeoServiceImpl implements DeptpeoService{
    @Autowired
    private DeptpeoMapper deptpeoMapper;

    @Override
    public List<Deptpeo> GetDepartmentAdmissionStats(Pojo pojo){
        return deptpeoMapper.GetDepartmentAdmissionStats(pojo);
    }
}
