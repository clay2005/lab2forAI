package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.Patient;
import org.apache.ibatis.annotations.Mapper;

/**
 * 病人Mapper接口
 *
 * @author Mr.Chang
 * @date 2026-02
 */
@Mapper
public interface PatientMapper 
{
    /**
     * 查询病人
     * 
     * @param patientId 病人主键
     * @return 病人
     */
    public Patient selectPatientByPatientId(Long patientId);

    /**
     * 查询病人列表
     * 
     * @param patient 病人
     * @return 病人集合
     */
    public List<Patient> selectPatientList(Patient patient);

    /**
     * 新增病人
     * 
     * @param patient 病人
     * @return 结果
     */
    public int insertPatient(Patient patient);

    /**
     * 修改病人
     * 
     * @param patient 病人
     * @return 结果
     */
    public int updatePatient(Patient patient);

    /**
     * 删除病人
     * 
     * @param patientId 病人主键
     * @return 结果
     */
    public int deletePatientByPatientId(Long patientId);

    /**
     * 批量删除病人
     * 
     * @param patientIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePatientByPatientIds(Long[] patientIds);
}
