package com.ruoyi.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.UtcSchedulPlanMapper;
import com.ruoyi.domain.UtcSchedulPlan;
import com.ruoyi.service.IUtcSchedulPlanService;

/**
 * 调度计划Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class UtcSchedulPlanServiceImpl implements IUtcSchedulPlanService
{
    @Autowired
    private UtcSchedulPlanMapper utcSchedulPlanMapper;

    /**
     * 查询调度计划
     *
     * @param ID 调度计划主键
     * @return 调度计划
     */
    @Override
    public UtcSchedulPlan selectUtcSchedulPlanByID(Long ID)
    {
        return utcSchedulPlanMapper.selectUtcSchedulPlanByID(ID);
    }

    /**
     * 查询调度计划列表
     *
     * @param utcSchedulPlan 调度计划
     * @return 调度计划
     */
    @Override
    public List<UtcSchedulPlan> selectUtcSchedulPlanList(UtcSchedulPlan utcSchedulPlan)
    {
        return utcSchedulPlanMapper.selectUtcSchedulPlanList(utcSchedulPlan);
    }

    /**
     * 通过路口id获取数据
     *
     */
    @Override
    public List<UtcSchedulPlan> selectByCrossId(String crossId){
        return utcSchedulPlanMapper.selectByCrossId(crossId);
    }

    /**
     * 检测日计划是否存在于调度表中
     */
    @Override
    public boolean checkScheduleExistPlan(Long planId) {
        int result = utcSchedulPlanMapper.checkScheduleExistPlan(planId);
        return result > 0;
    }

    /**
     * 新增调度计划
     *
     * @param utcSchedulPlan 调度计划
     * @return 结果
     */
    @Override
    public int insertUtcSchedulPlan(UtcSchedulPlan utcSchedulPlan)
    {
        return utcSchedulPlanMapper.insertUtcSchedulPlan(utcSchedulPlan);
    }

    /**
     * 修改调度计划
     *
     * @param utcSchedulPlan 调度计划
     * @return 结果
     */
    @Override
    public int updateUtcSchedulPlan(UtcSchedulPlan utcSchedulPlan)
    {
        return utcSchedulPlanMapper.updateUtcSchedulPlan(utcSchedulPlan);
    }

    /**
     * 批量删除调度计划
     *
     * @param IDs 需要删除的调度计划主键
     * @return 结果
     */
    @Override
    public int deleteUtcSchedulPlanByIDs(Long[] IDs)
    {
        return utcSchedulPlanMapper.deleteUtcSchedulPlanByIDs(IDs);
    }

    /**
     * 删除调度计划信息
     *
     * @param ID 调度计划主键
     * @return 结果
     */
    @Override
    public int deleteUtcSchedulPlanByID(Long ID)
    {
        return utcSchedulPlanMapper.deleteUtcSchedulPlanByID(ID);
    }

    @Override
    public int deleteUtcSchedulPlanByIdAndCrossId(UtcSchedulPlan utcSchedulPlan){
        return utcSchedulPlanMapper.deleteUtcSchedulPlanByIdAndCrossId(utcSchedulPlan);
    }

}
