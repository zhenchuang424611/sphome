package com.ruoyi.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.UtcSignalAlarmMapper;
import com.ruoyi.domain.UtcSignalAlarm;
import com.ruoyi.service.IUtcSignalAlarmService;

/**
 * 信号机报警记录Service业务层处理
 *
 * @author ruoyi
 * @date 2024-07-19
 */
@Service
public class UtcSignalAlarmServiceImpl implements IUtcSignalAlarmService
{
    @Autowired
    private UtcSignalAlarmMapper utcSignalAlarmMapper;

    /**
     * 查询信号机报警记录
     *
     * @param id 信号机报警记录主键
     * @return 信号机报警记录
     */
    @Override
    public UtcSignalAlarm selectUtcSignalAlarmById(Long id)
    {
        return utcSignalAlarmMapper.selectUtcSignalAlarmById(id);
    }

    /**
     * 查询信号机报警记录列表
     *
     * @param utcSignalAlarm 信号机报警记录
     * @return 信号机报警记录
     */
    @Override
    public List<UtcSignalAlarm> selectUtcSignalAlarmList(UtcSignalAlarm utcSignalAlarm)
    {
        return utcSignalAlarmMapper.selectUtcSignalAlarmList(utcSignalAlarm);
    }

    /**
     * 新增信号机报警记录
     *
     * @param utcSignalAlarm 信号机报警记录
     * @return 结果
     */
    @Override
    public int insertUtcSignalAlarm(UtcSignalAlarm utcSignalAlarm)
    {
        utcSignalAlarm.setCreateTime(DateUtils.getNowDate());
        return utcSignalAlarmMapper.insertUtcSignalAlarm(utcSignalAlarm);
    }

    /**
     * 修改信号机报警记录
     *
     * @param utcSignalAlarm 信号机报警记录
     * @return 结果
     */
    @Override
    public int updateUtcSignalAlarm(UtcSignalAlarm utcSignalAlarm)
    {
        utcSignalAlarm.setUpdateTime(DateUtils.getNowDate());
        return utcSignalAlarmMapper.updateUtcSignalAlarm(utcSignalAlarm);
    }

    /**
     * 批量删除信号机报警记录
     *
     * @param IDs 需要删除的信号机报警记录主键
     * @return 结果
     */
    @Override
    public int deleteUtcSignalAlarmByIDs(Long[] IDs)
    {
        return utcSignalAlarmMapper.deleteUtcSignalAlarmByIDs(IDs);
    }

    /**
     * 删除信号机报警记录信息
     *
     * @param ID 信号机报警记录主键
     * @return 结果
     */
    @Override
    public int deleteUtcSignalAlarmById(Long id)
    {
        return utcSignalAlarmMapper.deleteUtcSignalAlarmById(id);
    }
}
