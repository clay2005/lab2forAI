package com.ruoyi.business.controller;

import com.ruoyi.business.domain.Deptpeo;
import com.ruoyi.business.domain.Doctor;
import com.ruoyi.business.domain.Pojo;
import com.ruoyi.business.service.DeptpeoService;
import com.ruoyi.business.service.IDoctorService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.framework.web.domain.server.Sys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.controller.BaseController;

import java.util.List;

@RestController
@RequestMapping("/business/GetDepartmentAdmissionStats")
public class DeptpeoController extends BaseController{
    @Autowired
    private DeptpeoService deptpeoService;

    @PreAuthorize("@ss.hasPermi('business:GetDepartmentAdmissionStats:list')")
    @GetMapping("/list")
    public TableDataInfo GetDepartmentAdmissionStats(Pojo pojo)
    {
        System.out.println("pojo = " + pojo);

        List<Deptpeo> list = deptpeoService.GetDepartmentAdmissionStats(pojo);
        return getDataTable(list);
    }
}
