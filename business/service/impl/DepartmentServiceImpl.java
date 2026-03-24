package com.ruoyi.business.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.business.mapper.DepartmentMapper;
import com.ruoyi.business.domain.Department;
import com.ruoyi.business.service.IDepartmentService;
import com.ruoyi.common.exception.ServiceException;  // 导入

/**
 * 科室Service业务层处理
 *
 * @author Mr.Chang
 * @date 2026-03
 */
@Service
public class DepartmentServiceImpl implements IDepartmentService
{
    @Autowired
    private DepartmentMapper departmentMapper;

    /**
     * 查询科室
     *
     * @param deptId 科室主键
     * @return 科室
     */
    @Override
    public Department selectDepartmentByDeptId(Long deptId)
    {
        return departmentMapper.selectDepartmentByDeptId(deptId);
    }

    /**
     * 查询科室列表
     *
     * @param department 科室
     * @return 科室
     */
    @Override
    public List<Department> selectDepartmentList(Department department)
    {
        return departmentMapper.selectDepartmentList(department);
    }

    /**
     * 新增科室
     *
     * @param department 科室
     * @return 结果
     */
    @Override
    public int insertDepartment(Department department)
    {
        // 检查科室名称是否为空
        if (department.getDeptName() == null || department.getDeptName().trim().isEmpty()) {
            throw new ServiceException("科室名称不能为空");
        }

        // 检查科室名称是否唯一
        int count = departmentMapper.checkDepartmentNameUnique(department.getDeptName(), null);
        if (count > 0) {
            throw new ServiceException("科室名称 '" + department.getDeptName() + "' 已存在");
        }

        return departmentMapper.insertDepartment(department);
    }

    /**
     * 修改科室
     *
     * @param department 科室
     * @return 结果
     */
    @Override
    public int updateDepartment(Department department)
    {
        // 检查科室名称是否为空
        if (department.getDeptName() == null || department.getDeptName().trim().isEmpty()) {
            throw new ServiceException("科室名称不能为空");
        }

        // 检查科室名称是否唯一（排除自身）
        int count = departmentMapper.checkDepartmentNameUnique(department.getDeptName(), department.getDeptId());
        if (count > 0) {
            throw new ServiceException("科室名称 '" + department.getDeptName() + "' 已存在");
        }

        return departmentMapper.updateDepartment(department);
    }

    /**
     * 批量删除科室
     *
     * @param deptIds 需要删除的科室主键
     * @return 结果
     */
    @Override
    public int deleteDepartmentByDeptIds(Long[] deptIds)
    {
        return departmentMapper.deleteDepartmentByDeptIds(deptIds);
    }

    /**
     * 删除科室信息
     *
     * @param deptId 科室主键
     * @return 结果
     */
    @Override
    public int deleteDepartmentByDeptId(Long deptId)
    {
        return departmentMapper.deleteDepartmentByDeptId(deptId);
    }
}