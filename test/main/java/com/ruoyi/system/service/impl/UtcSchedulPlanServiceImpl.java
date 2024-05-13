package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.UtcSchedulPlanMapper;
import com.ruoyi.system.domain.UtcSchedulPlan;
import com.ruoyi.system.service.IUtcSchedulPlanService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class UtcSchedulPlanServiceImpl implements IUtcSchedulPlanService 
{
    @Autowired
    private UtcSchedulPlanMapper utcSchedulPlanMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public UtcSchedulPlan selectUtcSchedulPlanByID(Long ID)
    {
        return utcSchedulPlanMapper.selectUtcSchedulPlanByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param utcSchedulPlan 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<UtcSchedulPlan> selectUtcSchedulPlanList(UtcSchedulPlan utcSchedulPlan)
    {
        return utcSchedulPlanMapper.selectUtcSchedulPlanList(utcSchedulPlan);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param utcSchedulPlan 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertUtcSchedulPlan(UtcSchedulPlan utcSchedulPlan)
    {
        return utcSchedulPlanMapper.insertUtcSchedulPlan(utcSchedulPlan);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param utcSchedulPlan 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateUtcSchedulPlan(UtcSchedulPlan utcSchedulPlan)
    {
        return utcSchedulPlanMapper.updateUtcSchedulPlan(utcSchedulPlan);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUtcSchedulPlanByIDs(Long[] IDs)
    {
        return utcSchedulPlanMapper.deleteUtcSchedulPlanByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUtcSchedulPlanByID(Long ID)
    {
        return utcSchedulPlanMapper.deleteUtcSchedulPlanByID(ID);
    }
}
