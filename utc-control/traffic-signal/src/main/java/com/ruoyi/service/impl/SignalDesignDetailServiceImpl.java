package com.ruoyi.service.impl;

import com.ruoyi.common.annotation.DataScope;
import com.ruoyi.domain.UtcPlan;
import com.ruoyi.domain.UtcPlanScheme;
import com.ruoyi.domain.UtcSchedulPlan;
import com.ruoyi.mapper.*;
import com.ruoyi.service.ISignalDesignDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SignalDesignDetailServiceImpl implements ISignalDesignDetailService {
    @Autowired
    private UtcPhaseMapper utcPhaseMapper;

    @Autowired
    private ItcStagePhaseMapper itcStagePhaseMapper;

    @Autowired
    private UtcStageMapper utcStageMapper;

    @Autowired
    private UtcStageSchemeMapper utcStageSchemeMapper;

    @Autowired
    private UtcSchemeMapper utcSchemeMapper;

    @Autowired
    private UtcPlanSchemeMapper utcPlanSchemeMapper;

    @Autowired
    private UtcPlanMapper utcPlanMapper;

    @Autowired
    private UtcSchedulPlanMapper utcSchedulPlanMapper;

    /**
     * 获取路口当前所有调度计划、日计划、方案、阶段、相位
     */
    @Override
    @DataScope(areaAlias = "sys_area", userAlias = "sys_user")
    public Map<String, Object> getCrossInfoByCrossId(Long crossId) {
        Map<String, Object> result = new HashMap<>();

        // 获取调度计划数据
        List<UtcSchedulPlan> listSchedule = utcSchedulPlanMapper.selectByCrossId(String.valueOf(crossId));
        if (listSchedule == null || listSchedule.isEmpty()){
            return result;
        }
        result.put("schedule", listSchedule);

        // 获取调度计划中涉及到的日计划
        List<UtcPlan> listPlan = new ArrayList<>();
        for (UtcSchedulPlan utcSchedulPlan : listSchedule) {
            if (utcSchedulPlan.getPlanId() != null){
                Long planId = utcSchedulPlan.getPlanId();
                UtcPlan plan = utcPlanMapper.selectUtcPlanByPlanId(planId);
                if (plan != null){
                    listPlan.add(plan);
                }
            }
        }
        if (listPlan == null || listPlan.isEmpty()) {
            return result;
        }
        result.put("plan", listPlan);

        // 获取日计划涉及到的方案
//        List<UtcPlanScheme> listPlanScheme =

        return null;
    }


}
