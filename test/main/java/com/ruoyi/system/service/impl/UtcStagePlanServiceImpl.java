package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.UtcStagePlanMapper;
import com.ruoyi.system.domain.UtcStagePlan;
import com.ruoyi.system.service.IUtcStagePlanService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class UtcStagePlanServiceImpl implements IUtcStagePlanService 
{
    @Autowired
    private UtcStagePlanMapper utcStagePlanMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param stageplanId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public UtcStagePlan selectUtcStagePlanByStageplanId(Long stageplanId)
    {
        return utcStagePlanMapper.selectUtcStagePlanByStageplanId(stageplanId);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param utcStagePlan 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<UtcStagePlan> selectUtcStagePlanList(UtcStagePlan utcStagePlan)
    {
        return utcStagePlanMapper.selectUtcStagePlanList(utcStagePlan);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param utcStagePlan 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertUtcStagePlan(UtcStagePlan utcStagePlan)
    {
        return utcStagePlanMapper.insertUtcStagePlan(utcStagePlan);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param utcStagePlan 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateUtcStagePlan(UtcStagePlan utcStagePlan)
    {
        return utcStagePlanMapper.updateUtcStagePlan(utcStagePlan);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param stageplanIds 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUtcStagePlanByStageplanIds(Long[] stageplanIds)
    {
        return utcStagePlanMapper.deleteUtcStagePlanByStageplanIds(stageplanIds);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param stageplanId 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUtcStagePlanByStageplanId(Long stageplanId)
    {
        return utcStagePlanMapper.deleteUtcStagePlanByStageplanId(stageplanId);
    }
}
