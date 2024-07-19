package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.UtcSignalAlarm;

/**
 * 信号机报警记录Service接口
 *
 * @author ruoyi
 * @date 2024-07-19
 */
public interface IUtcSignalAlarmService
{
    /**
     * 查询信号机报警记录
     *
     * @param ID 信号机报警记录主键
     * @return 信号机报警记录
     */
    public UtcSignalAlarm selectUtcSignalAlarmById(Long id);

    /**
     * 查询信号机报警记录列表
     *
     * @param utcSignalAlarm 信号机报警记录
     * @return 信号机报警记录集合
     */
    public List<UtcSignalAlarm> selectUtcSignalAlarmList(UtcSignalAlarm utcSignalAlarm);

    /**
     * 新增信号机报警记录
     *
     * @param utcSignalAlarm 信号机报警记录
     * @return 结果
     */
    public int insertUtcSignalAlarm(UtcSignalAlarm utcSignalAlarm);

    /**
     * 修改信号机报警记录
     *
     * @param utcSignalAlarm 信号机报警记录
     * @return 结果
     */
    public int updateUtcSignalAlarm(UtcSignalAlarm utcSignalAlarm);

    /**
     * 批量删除信号机报警记录
     *
     * @param IDs 需要删除的信号机报警记录主键集合
     * @return 结果
     */
    public int deleteUtcSignalAlarmByIDs(Long[] IDs);

    /**
     * 删除信号机报警记录信息
     *
     * @param ID 信号机报警记录主键
     * @return 结果
     */
    public int deleteUtcSignalAlarmById(Long id);
}
