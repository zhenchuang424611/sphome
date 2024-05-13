package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.UtcStagePlan;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface IUtcStagePlanService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param stageplanId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public UtcStagePlan selectUtcStagePlanByStageplanId(Long stageplanId);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param utcStagePlan 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<UtcStagePlan> selectUtcStagePlanList(UtcStagePlan utcStagePlan);

    /**
     * 新增【请填写功能名称】
     * 
     * @param utcStagePlan 【请填写功能名称】
     * @return 结果
     */
    public int insertUtcStagePlan(UtcStagePlan utcStagePlan);

    /**
     * 修改【请填写功能名称】
     * 
     * @param utcStagePlan 【请填写功能名称】
     * @return 结果
     */
    public int updateUtcStagePlan(UtcStagePlan utcStagePlan);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param stageplanIds 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteUtcStagePlanByStageplanIds(Long[] stageplanIds);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param stageplanId 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteUtcStagePlanByStageplanId(Long stageplanId);
}
