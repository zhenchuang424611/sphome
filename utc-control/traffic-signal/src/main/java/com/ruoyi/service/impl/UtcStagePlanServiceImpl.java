package com.ruoyi.service.impl;

;
import com.ruoyi.domain.UtcPlan;
import com.ruoyi.domain.UtcStagePlan;
import com.ruoyi.mapper.UtcPlanMapper;
import com.ruoyi.mapper.UtcStagePlanMapper;
import com.ruoyi.service.IUtcStagePlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 阶段方案配时Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-14
 */
@Service
public class UtcStagePlanServiceImpl implements IUtcStagePlanService
{
    @Autowired
    private UtcStagePlanMapper utcStagePlanMapper;

    @Autowired
    private UtcPlanMapper utcPlanMapper;

    /**
     * 查询阶段方案配时
     *
     * @param stageplanId 阶段方案配时主键
     * @return 阶段方案配时
     */
    @Override
    public UtcStagePlan selectUtcStagePlanByStageplanId(Long stageplanId)
    {
        return utcStagePlanMapper.selectUtcStagePlanByStageplanId(stageplanId);
    }

    /**
     * 查询阶段方案配时列表
     *
     * @param utcStagePlan 阶段方案配时
     * @return 阶段方案配时
     */
    @Override
    public List<UtcStagePlan> selectUtcStagePlanList(UtcStagePlan utcStagePlan)
    {
        return utcStagePlanMapper.selectUtcStagePlanList(utcStagePlan);
    }

    /**
     * 根据阶段id获取阶段方案配时列表
     */
    @Override
    public List<UtcStagePlan> selectUtcStagePlansByStageId(Long stageId){
        return utcStagePlanMapper.selectUtcStagePlansByStageId(stageId);
    }

    /**
     * 根据路口id，在utcPlan表获取配时方案后，基于方案的id
     * 寻找utcStagePlan表中的stagePlanId，获取所有数据
     */
    public List<UtcStagePlan> selectUtcStagePlansByCrossId(Long crossId){
        List<UtcPlan> plans = utcPlanMapper.selectUtcPlansByCrossId(crossId);
        if (plans.size() == 0){
            return null;
        }
        Long[] stageplanIds = new Long[plans.size()];
        for (int i = 0; i < plans.size(); i++) {
            stageplanIds[i] = plans.get(i).getId();
        }
        List<UtcStagePlan> results = utcStagePlanMapper.selectUtcStagePlansBystageplanIds(stageplanIds);
        return results;
    }

    /**
     * 新增阶段方案配时
     *
     * @param utcStagePlan 阶段方案配时
     * @return 结果
     */
    @Override
    public int insertUtcStagePlan(UtcStagePlan utcStagePlan)
    {
        return utcStagePlanMapper.insertUtcStagePlan(utcStagePlan);
    }

    /**
     * 修改阶段方案配时
     *
     * @param utcStagePlan 阶段方案配时
     * @return 结果
     */
    @Override
    public int updateUtcStagePlan(UtcStagePlan utcStagePlan)
    {
        return utcStagePlanMapper.updateUtcStagePlan(utcStagePlan);
    }

    /**
     * 批量删除阶段方案配时
     *
     * @param stageplanIds 需要删除的阶段方案配时主键
     * @return 结果
     */
    @Override
    public int deleteUtcStagePlanByStageplanIds(Long[] stageplanIds)
    {
        return utcStagePlanMapper.deleteUtcStagePlanByStageplanIds(stageplanIds);
    }

    /**
     * 删除阶段方案配时信息
     *
     * @param stageplanId 阶段方案配时主键
     * @return 结果
     */
    @Override
    public int deleteUtcStagePlanByStageplanId(Long stageplanId)
    {
        return utcStagePlanMapper.deleteUtcStagePlanByStageplanId(stageplanId);
    }

    /**
     * 根据阶段配时方案id和阶段id删除阶段方案配时数据
     */
    public int deleteUtcStagePlanByStageplanIdAndStageId(Long stageplanId,Long stageId){
        Map<String, Long> params = new HashMap<>();
        params.put("stageplanId",stageplanId);
        params.put("stageId",stageId);
        return utcStagePlanMapper.deleteUtcStagePlanByStageplanIdAndStageId(params);
    }
}
