package com.ruoyi.service;

import com.ruoyi.domain.UtcStagePlan;

import java.util.List;

/**
 * 阶段方案配时Service接口
 *
 * @author ruoyi
 * @date 2024-05-14
 */
public interface IUtcStagePlanService
{
    /**
     * 查询阶段方案配时
     *
     * @param stageplanId 阶段方案配时主键
     * @return 阶段方案配时
     */
    public UtcStagePlan selectUtcStagePlanByStageplanId(Long stageplanId);

    /**
     * 查询阶段方案配时列表
     *
     * @param utcStagePlan 阶段方案配时
     * @return 阶段方案配时集合
     */
    public List<UtcStagePlan> selectUtcStagePlanList(UtcStagePlan utcStagePlan);

    /**
     * 根据阶段id获取阶段方案配时列表
     */
    public List<UtcStagePlan> selectUtcStagePlansByStageId(Long stageId);

    /**
     * 根据路口id，在utcPlan表获取配时方案后，基于方案的id
     * 寻找utcStagePlan表中的stagePlanId，获取所有数据
     */
    public List<UtcStagePlan> selectUtcStagePlansByCrossId(Long crossId);

    /**
     * 新增阶段方案配时
     *
     * @param utcStagePlan 阶段方案配时
     * @return 结果
     */
    public int insertUtcStagePlan(UtcStagePlan utcStagePlan);

    /**
     * 修改阶段方案配时
     *
     * @param utcStagePlan 阶段方案配时
     * @return 结果
     */
    public int updateUtcStagePlan(UtcStagePlan utcStagePlan);

    /**
     * 批量删除阶段方案配时
     *
     * @param stageplanIds 需要删除的阶段方案配时主键集合
     * @return 结果
     */
    public int deleteUtcStagePlanByStageplanIds(Long[] stageplanIds);

    /**
     * 删除阶段方案配时信息
     *
     * @param stageplanId 阶段方案配时主键
     * @return 结果
     */
    public int deleteUtcStagePlanByStageplanId(Long stageplanId);

    /**
     * 根据阶段配时方案id和阶段id删除阶段方案配时数据
     */
    public int deleteUtcStagePlanByStageplanIdAndStageId(Long stageplanId,Long stageId);
}
