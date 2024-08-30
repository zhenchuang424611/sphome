package com.ruoyi.service;

import com.ruoyi.domain.*;

import java.util.List;
import java.util.Map;

public interface IProtocolAnalysisService {

    /**
     * crossInfo获取
     */
    public BaseCrossesDto getCrossInfo(ProtocolObject protocolObject);

    /**
     * crossData获取
     */
    public BaseCrosses getCrossData(ProtocolObject protocolObject);

    /**
     * 根据返回的相位信息，通过协议转换为前端展示可用的数据格式
     */
    public List<UtcPhase> transformPhaseData(ProtocolObject protocolObject);

    /**
     * 根据返回的相位阶段信息，通过协议转换为前端展示可用的数据格式
     */
    public List<ItcStagePhase> transformPhaseStageData(ProtocolObject phaseObject, ProtocolObject stageObject);

    /**
     * 根据返回的阶段信息，通过协议转换为前端展示可用的数据格式
     */
    public List<UtcStage> transformStageData(ProtocolObject protocolObject);

    /**
     * 根据返回的方案阶段信息，通过协议转换为前端展示可用的数据格式
     */
    public List<UtcStageScheme> transformStageSchemeData(ProtocolObject stageObject, ProtocolObject schemeObject);

    /**
     * 根据返回的方案信息，通过协议转换为前端展示可用的数据格式
     */
    public List<UtcScheme> transformSchemeData(ProtocolObject protocolObject);

    /**
     * 根据返回的方案日计划信息，通过协议转换为前端展示可用的数据格式
     */
    public List<UtcPlanScheme> transformPlanSchemeData(ProtocolObject schemeObject, ProtocolObject planObject);

    /**
     * 根据返回的日计划信息，通过协议转换为前端展示可用的数据格式
     */
    public List<UtcPlan> transformPlanData(ProtocolObject protocolObject);

    /**
     * 根据返回的调度计划信息，通过协议转换为前端展示可用的数据格式
     */
    public List<UtcSchedulPlan> transformSchedulePlanData(ProtocolObject planObject, ProtocolObject ScheduleObject);

}
