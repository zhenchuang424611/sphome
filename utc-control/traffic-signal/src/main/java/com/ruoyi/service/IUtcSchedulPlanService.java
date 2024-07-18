package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.UtcSchedulPlan;

/**
 * 调度计划Service接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface IUtcSchedulPlanService
{
    /**
     * 查询调度计划
     *
     * @param ID 调度计划主键
     * @return 调度计划
     */
    public UtcSchedulPlan selectUtcSchedulPlanByID(Long ID);

    /**
     * 查询调度计划列表
     *
     * @param utcSchedulPlan 调度计划
     * @return 调度计划集合
     */
    public List<UtcSchedulPlan> selectUtcSchedulPlanList(UtcSchedulPlan utcSchedulPlan);

    /**
     * 通过路口id获取数据
     *
     */
    public List<UtcSchedulPlan> selectByCrossId(String crossId);

    /**
     * 检测日计划是否存在于调度表中
     */
    public boolean checkScheduleExistPlan(Long planId);

    /**
     * 新增调度计划
     *
     * @param utcSchedulPlan 调度计划
     * @return 结果
     */
    public int insertUtcSchedulPlan(UtcSchedulPlan utcSchedulPlan);

    /**
     * 修改调度计划
     *
     * @param utcSchedulPlan 调度计划
     * @return 结果
     */
    public int updateUtcSchedulPlan(UtcSchedulPlan utcSchedulPlan);

    /**
     * 批量删除调度计划
     *
     * @param IDs 需要删除的调度计划主键集合
     * @return 结果
     */
    public int deleteUtcSchedulPlanByIDs(Long[] IDs);

    /**
     * 删除调度计划信息
     *
     * @param ID 调度计划主键
     * @return 结果
     */
    public int deleteUtcSchedulPlanByID(Long ID);

    public int deleteUtcSchedulPlanByIdAndCrossId(UtcSchedulPlan utcSchedulPlan);
}
