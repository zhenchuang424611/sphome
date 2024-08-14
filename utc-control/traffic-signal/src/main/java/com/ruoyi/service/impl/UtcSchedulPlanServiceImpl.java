package com.ruoyi.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import com.ruoyi.domain.UtcSchedule;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.UtcSchedulPlanMapper;
import com.ruoyi.domain.UtcSchedulPlan;
import com.ruoyi.service.IUtcSchedulPlanService;

/**
 * 调度计划Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class UtcSchedulPlanServiceImpl implements IUtcSchedulPlanService
{
    @Autowired
    private UtcSchedulPlanMapper utcSchedulPlanMapper;

    /**
     * 查询调度计划
     *
     * @param ID 调度计划主键
     * @return 调度计划
     */
    @Override
    public UtcSchedulPlan selectUtcSchedulPlanByID(Long ID)
    {
        return utcSchedulPlanMapper.selectUtcSchedulPlanByID(ID);
    }

    /**
     * 查询调度计划列表
     *
     * @param utcSchedulPlan 调度计划
     * @return 调度计划
     */
    @Override
    public List<UtcSchedulPlan> selectUtcSchedulPlanList(UtcSchedulPlan utcSchedulPlan)
    {
        return utcSchedulPlanMapper.selectUtcSchedulPlanList(utcSchedulPlan);
    }

    /**
     * 通过路口id获取数据
     *
     */
    @Override
    public List<UtcSchedulPlan> selectByCrossId(String crossId){
        return utcSchedulPlanMapper.selectByCrossId(crossId);
    }

    /**
     * 检测日计划是否存在于调度表中
     */
    @Override
    public boolean checkScheduleExistPlan(Long planId) {
        int result = utcSchedulPlanMapper.checkScheduleExistPlan(planId);
        return result > 0;
    }

    /**
     * 新增调度计划
     *
     * @param utcSchedulPlan 调度计划
     * @return 结果
     */
    @Override
    public int insertUtcSchedulPlan(UtcSchedulPlan utcSchedulPlan)
    {
        if (utcSchedulPlan.getCrossId() == null) {
            return -1;
        }
        // 向utcSchedulePlan中添加scheduleNo属性的值，取值范围1-128
        List<UtcSchedulPlan> listSchedule = utcSchedulPlanMapper.selectByCrossId(utcSchedulPlan.getCrossId());
        List<Long> sortedScheduleNos = listSchedule.stream()
                .sorted((p1, p2) -> Long.compare(p1.getScheduleNo(), p2.getScheduleNo()))
                .map(UtcSchedulPlan::getScheduleNo)
                .collect(Collectors.toList());
        long nextScheduleNo = findMissingSchedulePlanNo(sortedScheduleNos);
        if (nextScheduleNo == -1L) {
            return -1;
        }
        utcSchedulPlan.setScheduleNo(nextScheduleNo);
        return utcSchedulPlanMapper.insertUtcSchedulPlan(utcSchedulPlan);
    }

    /**
     * 修改调度计划
     *
     * @param utcSchedulPlan 调度计划
     * @return 结果
     */
    @Override
    public int updateUtcSchedulPlan(UtcSchedulPlan utcSchedulPlan)
    {
        return utcSchedulPlanMapper.updateUtcSchedulPlan(utcSchedulPlan);
    }

    /**
     * 批量删除调度计划
     *
     * @param IDs 需要删除的调度计划主键
     * @return 结果
     */
    @Override
    public int deleteUtcSchedulPlanByIDs(Long[] IDs)
    {
        return utcSchedulPlanMapper.deleteUtcSchedulPlanByIDs(IDs);
    }

    /**
     * 删除调度计划信息
     *
     * @param ID 调度计划主键
     * @return 结果
     */
    @Override
    public int deleteUtcSchedulPlanByID(Long ID)
    {
        return utcSchedulPlanMapper.deleteUtcSchedulPlanByID(ID);
    }

    @Override
    public int deleteUtcSchedulPlanByIdAndCrossId(UtcSchedulPlan utcSchedulPlan){
        return utcSchedulPlanMapper.deleteUtcSchedulPlanByIdAndCrossId(utcSchedulPlan);
    }

    private long findMissingSchedulePlanNo(List<Long> schedulePlanNos) {
        long expectedSchedulePlanNo = 1L;

        for (long actualSchedulePlanNo : schedulePlanNos) {
            if (actualSchedulePlanNo != expectedSchedulePlanNo) {
                return expectedSchedulePlanNo;
            }
            expectedSchedulePlanNo++;
            if (expectedSchedulePlanNo > 128L) {
                return -1L;
            }
        }
        return Math.min(expectedSchedulePlanNo, 128L);
    }

}
