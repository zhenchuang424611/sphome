package com.ruoyi.mapper;

import java.util.List;
import com.ruoyi.domain.UtcSchedule;

/**
 * 【请填写功能名称】Mapper接口
 *
 * @author ruoyi
 * @date 2024-06-04
 */
public interface UtcScheduleMapper
{
    /**
     * 查询【请填写功能名称】
     *
     * @param scheduleId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public UtcSchedule selectUtcScheduleByScheduleId(Long scheduleId);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param utcSchedule 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<UtcSchedule> selectUtcScheduleList(UtcSchedule utcSchedule);

    /**
     * 根据路口id获取调度计划
     */
    public List<UtcSchedule> selectUtcScheduleByCrossId(Long crossId);

    /**
     * 新增【请填写功能名称】
     *
     * @param utcSchedule 【请填写功能名称】
     * @return 结果
     */
    public int insertUtcSchedule(UtcSchedule utcSchedule);

    /**
     * 修改【请填写功能名称】
     *
     * @param utcSchedule 【请填写功能名称】
     * @return 结果
     */
    public int updateUtcSchedule(UtcSchedule utcSchedule);

    /**
     * 删除【请填写功能名称】
     *
     * @param scheduleId 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteUtcScheduleByScheduleId(Long scheduleId);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param scheduleIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUtcScheduleByScheduleIds(Long[] scheduleIds);
}
