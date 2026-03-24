package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.Department;

/**
 * 科室Service接口
 *
 * @author Mr.Chang
 * @date 2026-02
 */
public interface IDepartmentService 
{
    /**
     * 查询科室
     * 
     * @param deptId 科室主键
     * @return 科室
     */
    public Department selectDepartmentByDeptId(Long deptId);

    /**
     * 查询科室列表
     * 
     * @param department 科室
     * @return 科室集合
     */
    public List<Department> selectDepartmentList(Department department);

    /**
     * 新增科室
     * 
     * @param department 科室
     * @return 结果
     */
    public int insertDepartment(Department department);

    /**
     * 修改科室
     * 
     * @param department 科室
     * @return 结果
     */
    public int updateDepartment(Department department);

    /**
     * 批量删除科室
     * 
     * @param deptIds 需要删除的科室主键集合
     * @return 结果
     */
    public int deleteDepartmentByDeptIds(Long[] deptIds);

    /**
     * 删除科室信息
     * 
     * @param deptId 科室主键
     * @return 结果
     */
    public int deleteDepartmentByDeptId(Long deptId);
}
