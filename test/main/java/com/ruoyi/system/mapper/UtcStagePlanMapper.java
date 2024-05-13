package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.UtcStagePlan;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface UtcStagePlanMapper 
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
     * 删除【请填写功能名称】
     * 
     * @param stageplanId 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteUtcStagePlanByStageplanId(Long stageplanId);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param stageplanIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUtcStagePlanByStageplanIds(Long[] stageplanIds);
}
