package com.ruoyi.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.UtcPlanMapper;
import com.ruoyi.domain.UtcPlan;
import com.ruoyi.service.IUtcPlanService;

/**
 * 日计划Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-28
 */
@Service
public class UtcPlanServiceImpl implements IUtcPlanService
{
    @Autowired
    private UtcPlanMapper utcPlanMapper;

    /**
     * 查询日计划
     *
     * @param planId 日计划主键
     * @return 日计划
     */
    @Override
    public UtcPlan selectUtcPlanByPlanId(Long planId)
    {
        return utcPlanMapper.selectUtcPlanByPlanId(planId);
    }

    /**
     * 查询日计划列表
     *
     * @param utcPlan 日计划
     * @return 日计划
     */
    @Override
    public List<UtcPlan> selectUtcPlanList(UtcPlan utcPlan)
    {
        return utcPlanMapper.selectUtcPlanList(utcPlan);
    }

    /**
     * 根据crossId查询数据
     *
     * @param crossId 路口id
     * @return 结果
     */
    @Override
    public List<UtcPlan> selectUtcPlanByCrossId(Long crossId){
        return utcPlanMapper.selectUtcPlanByCrossId(crossId);
    }

    /**
     * 新增日计划
     *
     * @param utcPlan 日计划
     * @return 结果
     */
    @Override
    public int insertUtcPlan(UtcPlan utcPlan)
    {
        return utcPlanMapper.insertUtcPlan(utcPlan);
    }

    /**
     * 修改日计划
     *
     * @param utcPlan 日计划
     * @return 结果
     */
    @Override
    public int updateUtcPlan(UtcPlan utcPlan)
    {
        return utcPlanMapper.updateUtcPlan(utcPlan);
    }

    /**
     * 批量删除日计划
     *
     * @param planIds 需要删除的日计划主键
     * @return 结果
     */
    @Override
    public int deleteUtcPlanByPlanIds(Long[] planIds)
    {
        return utcPlanMapper.deleteUtcPlanByPlanIds(planIds);
    }

    /**
     * 删除日计划信息
     *
     * @param planId 日计划主键
     * @return 结果
     */
    @Override
    public int deleteUtcPlanByPlanId(Long planId)
    {
        return utcPlanMapper.deleteUtcPlanByPlanId(planId);
    }
}
