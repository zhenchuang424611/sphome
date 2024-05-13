package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.UtcPlanMapper;
import com.ruoyi.system.domain.UtcPlan;
import com.ruoyi.system.service.IUtcPlanService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class UtcPlanServiceImpl implements IUtcPlanService 
{
    @Autowired
    private UtcPlanMapper utcPlanMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public UtcPlan selectUtcPlanByID(Long ID)
    {
        return utcPlanMapper.selectUtcPlanByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param utcPlan 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<UtcPlan> selectUtcPlanList(UtcPlan utcPlan)
    {
        return utcPlanMapper.selectUtcPlanList(utcPlan);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param utcPlan 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertUtcPlan(UtcPlan utcPlan)
    {
        return utcPlanMapper.insertUtcPlan(utcPlan);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param utcPlan 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateUtcPlan(UtcPlan utcPlan)
    {
        utcPlan.setUpdateTime(DateUtils.getNowDate());
        return utcPlanMapper.updateUtcPlan(utcPlan);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUtcPlanByIDs(Long[] IDs)
    {
        return utcPlanMapper.deleteUtcPlanByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUtcPlanByID(Long ID)
    {
        return utcPlanMapper.deleteUtcPlanByID(ID);
    }
}
