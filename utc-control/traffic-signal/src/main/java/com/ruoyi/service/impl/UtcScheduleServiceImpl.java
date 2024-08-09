package com.ruoyi.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import com.ruoyi.domain.UtcPhase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.UtcScheduleMapper;
import com.ruoyi.domain.UtcSchedule;
import com.ruoyi.service.IUtcScheduleService;

/**
 * 调度计划Service业务层处理
 *
 * @author ruoyi
 * @date 2024-06-04
 */
@Service
public class UtcScheduleServiceImpl implements IUtcScheduleService
{
    @Autowired
    private UtcScheduleMapper utcScheduleMapper;

    /**
     * 查询调度计划
     *
     * @param scheduleId 调度计划主键
     * @return 调度计划
     */
    @Override
    public UtcSchedule selectUtcScheduleByScheduleId(Long scheduleId)
    {
        return utcScheduleMapper.selectUtcScheduleByScheduleId(scheduleId);
    }

    /**
     * 查询调度计划列表
     *
     * @param utcSchedule 调度计划
     * @return 调度计划
     */
    @Override
    public List<UtcSchedule> selectUtcScheduleList(UtcSchedule utcSchedule)
    {
        return utcScheduleMapper.selectUtcScheduleList(utcSchedule);
    }

    /**
     * 根据路口id获取调度计划
     */
    @Override
    public List<UtcSchedule> selectUtcScheduleByCrossId(Long crossId){
        return utcScheduleMapper.selectUtcScheduleByCrossId(crossId);
    }

    /**
     * 新增调度计划
     *
     * @param utcSchedule 调度计划
     * @return 结果
     */
    @Override
    public int insertUtcSchedule(UtcSchedule utcSchedule)
    {
        if (utcSchedule.getCrossId() == null) {
            return -1;
        }
        // 向utcSchedule中添加scheduleNo属性的值，取值范围1-128
        List<UtcSchedule> listSchedule = utcScheduleMapper.selectUtcScheduleByCrossId(Long.valueOf(utcSchedule.getCrossId()));
        List<Long> sortedScheduleNos = listSchedule.stream()
                .sorted((p1, p2) -> Long.compare(p1.getScheduleNo(), p2.getScheduleNo()))
                .map(UtcSchedule::getScheduleNo)
                .collect(Collectors.toList());
        long nextScheduleNo = findMissingScheduleNo(sortedScheduleNos);
        if (nextScheduleNo == -1L) {
            return -1;
        }
        utcSchedule.setScheduleNo(nextScheduleNo);
        return utcScheduleMapper.insertUtcSchedule(utcSchedule);
    }

    /**
     * 修改调度计划
     *
     * @param utcSchedule 调度计划
     * @return 结果
     */
    @Override
    public int updateUtcSchedule(UtcSchedule utcSchedule)
    {
        return utcScheduleMapper.updateUtcSchedule(utcSchedule);
    }

    /**
     * 批量删除调度计划
     *
     * @param scheduleIds 需要删除的调度计划主键
     * @return 结果
     */
    @Override
    public int deleteUtcScheduleByScheduleIds(Long[] scheduleIds)
    {
        return utcScheduleMapper.deleteUtcScheduleByScheduleIds(scheduleIds);
    }

    /**
     * 删除调度计划信息
     *
     * @param scheduleId 调度计划主键
     * @return 结果
     */
    @Override
    public int deleteUtcScheduleByScheduleId(Long scheduleId)
    {
        return utcScheduleMapper.deleteUtcScheduleByScheduleId(scheduleId);
    }


    private long findMissingScheduleNo(List<Long> scheduleNos) {
        long expectedScheduleNo = 1L;

        for (long actualScheduleNo : scheduleNos) {
            if (actualScheduleNo != expectedScheduleNo) {
                return expectedScheduleNo;
            }
            expectedScheduleNo++;
            if (expectedScheduleNo > 128L) {
                return -1L;
            }
        }
        return Math.min(expectedScheduleNo, 128L);
    }
}
