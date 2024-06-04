package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.UtcSchedule;

/**
 * 调度计划Service接口
 *
 * @author ruoyi
 * @date 2024-06-04
 */
public interface IUtcScheduleService
{
    /**
     * 查询调度计划
     *
     * @param scheduleId 调度计划主键
     * @return 调度计划
     */
    public UtcSchedule selectUtcScheduleByScheduleId(Long scheduleId);

    /**
     * 查询调度计划列表
     *
     * @param utcSchedule 调度计划
     * @return 调度计划集合
     */
    public List<UtcSchedule> selectUtcScheduleList(UtcSchedule utcSchedule);

    /**
     * 根据路口id获取调度计划
     */
    public List<UtcSchedule> selectUtcScheduleByCrossId(Long crossId);

    /**
     * 新增调度计划
     *
     * @param utcSchedule 调度计划
     * @return 结果
     */
    public int insertUtcSchedule(UtcSchedule utcSchedule);

    /**
     * 修改调度计划
     *
     * @param utcSchedule 调度计划
     * @return 结果
     */
    public int updateUtcSchedule(UtcSchedule utcSchedule);

    /**
     * 批量删除调度计划
     *
     * @param scheduleIds 需要删除的调度计划主键集合
     * @return 结果
     */
    public int deleteUtcScheduleByScheduleIds(Long[] scheduleIds);

    /**
     * 删除调度计划信息
     *
     * @param scheduleId 调度计划主键
     * @return 结果
     */
    public int deleteUtcScheduleByScheduleId(Long scheduleId);
}
