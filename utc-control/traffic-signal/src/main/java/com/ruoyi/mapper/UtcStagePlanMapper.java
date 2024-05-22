package com.ruoyi.mapper;


import com.ruoyi.domain.UtcStagePlan;
import io.lettuce.core.dynamic.annotation.Param;

import java.util.List;
import java.util.Map;

/**
 * 阶段方案配时Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-14
 */
public interface UtcStagePlanMapper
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
     * 基于一组stagePlanId进行查询
     */
    public List<UtcStagePlan> selectUtcStagePlansBystageplanIds(Long[] stageplanIds);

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
     * 删除阶段方案配时
     *
     * @param stageplanId 阶段方案配时主键
     * @return 结果
     */
    public int deleteUtcStagePlanByStageplanId(Long stageplanId);

    /**
     * 批量删除阶段方案配时
     *
     * @param stageplanIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUtcStagePlanByStageplanIds(Long[] stageplanIds);

    /**
     * 根据阶段配时方案id和阶段id删除阶段方案配时数据
     */
    public int deleteUtcStagePlanByStageplanIdAndStageId(@Param("params")Map<String, Long> params);
}
