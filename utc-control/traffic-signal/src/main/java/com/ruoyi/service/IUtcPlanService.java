package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.UtcPlan;

/**
 * 日计划Service接口
 *
 * @author ruoyi
 * @date 2024-05-28
 */
public interface IUtcPlanService
{
    /**
     * 查询日计划
     *
     * @param planId 日计划主键
     * @return 日计划
     */
    public UtcPlan selectUtcPlanByPlanId(Long planId);

    /**
     * 查询日计划列表
     *
     * @param utcPlan 日计划
     * @return 日计划集合
     */
    public List<UtcPlan> selectUtcPlanList(UtcPlan utcPlan);

    /**
     * 根据crossId查询数据
     *
     * @param crossId 路口id
     * @return 结果
     */
    public List<UtcPlan> selectUtcPlanByCrossId(Long crossId);

    /**
     * 新增日计划
     *
     * @param utcPlan 日计划
     * @return 结果
     */
    public int insertUtcPlan(UtcPlan utcPlan);

    /**
     * 修改日计划
     *
     * @param utcPlan 日计划
     * @return 结果
     */
    public int updateUtcPlan(UtcPlan utcPlan);

    /**
     * 批量删除日计划
     *
     * @param planIds 需要删除的日计划主键集合
     * @return 结果
     */
    public int deleteUtcPlanByPlanIds(Long[] planIds);

    /**
     * 删除日计划信息
     *
     * @param planId 日计划主键
     * @return 结果
     */
    public int deleteUtcPlanByPlanId(Long planId);
}
