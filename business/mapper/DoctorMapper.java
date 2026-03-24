package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.Doctor;
import org.apache.ibatis.annotations.Mapper;

/**
 * 医生Mapper接口
 *
 * @author Mr.Chang
 * @date 2026-02
 */
@Mapper
public interface DoctorMapper 
{
    /**
     * 查询医生
     * 
     * @param doctorId 医生主键
     * @return 医生
     */
    public Doctor selectDoctorByDoctorId(Long doctorId);

    /**
     * 查询医生列表
     * 
     * @param doctor 医生
     * @return 医生集合
     */
    public List<Doctor> selectDoctorList(Doctor doctor);

    /**
     * 新增医生
     * 
     * @param doctor 医生
     * @return 结果
     */
    public int insertDoctor(Doctor doctor);

    /**
     * 修改医生
     * 
     * @param doctor 医生
     * @return 结果
     */
    public int updateDoctor(Doctor doctor);

    /**
     * 删除医生
     * 
     * @param doctorId 医生主键
     * @return 结果
     */
    public int deleteDoctorByDoctorId(Long doctorId);

    /**
     * 批量删除医生
     * 
     * @param doctorIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDoctorByDoctorIds(Long[] doctorIds);
}
