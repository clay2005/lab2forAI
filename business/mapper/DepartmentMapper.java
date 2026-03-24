package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.Department;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 科室Mapper接口
 * 
 * @author Mr.W
 * @date 2024-06-25
 */
@Mapper
public interface DepartmentMapper 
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
     * 检查科室名称是否唯一
     *
     * @param deptName 科室名称
     * @param deptId 科室ID（修改时排除自身）
     * @return 数量
     */
    public int checkDepartmentNameUnique(@Param("deptName") String deptName, @Param("deptId") Long deptId);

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
     * 删除科室
     * 
     * @param deptId 科室主键
     * @return 结果
     */
    public int deleteDepartmentByDeptId(Long deptId);

    /**
     * 批量删除科室
     * 
     * @param deptIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDepartmentByDeptIds(Long[] deptIds);
}
