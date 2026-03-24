package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.Patient;

/**
 * 病人Service接口
 *
 * @author Mr.Chang
 * @date 2026-02
 */
public interface IPatientService 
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
     * 批量删除病人
     * 
     * @param patientIds 需要删除的病人主键集合
     * @return 结果
     */
    public int deletePatientByPatientIds(Long[] patientIds);

    /**
     * 删除病人信息
     * 
     * @param patientId 病人主键
     * @return 结果
     */
    public int deletePatientByPatientId(Long patientId);
}
