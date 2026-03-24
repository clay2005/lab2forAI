package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.Payment;
import org.apache.ibatis.annotations.Mapper;

/**
 * 收费Mapper接口
 *
 * @author Mr.Chang
 * @date 2026-02
 */
@Mapper
public interface PaymentMapper 
{
    /**
     * 查询收费
     * 
     * @param paymentId 收费主键
     * @return 收费
     */
    public Payment selectPaymentByPaymentId(Long paymentId);

    /**
     * 查询收费列表
     * 
     * @param payment 收费
     * @return 收费集合
     */
    public List<Payment> selectPaymentList(Payment payment);

    /**
     * 新增收费
     * 
     * @param payment 收费
     * @return 结果
     */
    public int insertPayment(Payment payment);

    /**
     * 修改收费
     * 
     * @param payment 收费
     * @return 结果
     */
    public int updatePayment(Payment payment);

    /**
     * 删除收费
     * 
     * @param paymentId 收费主键
     * @return 结果
     */
    public int deletePaymentByPaymentId(Long paymentId);

    /**
     * 批量删除收费
     * 
     * @param paymentIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePaymentByPaymentIds(Long[] paymentIds);
}
