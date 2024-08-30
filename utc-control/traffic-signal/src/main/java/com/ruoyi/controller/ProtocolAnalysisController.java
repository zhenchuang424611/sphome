package com.ruoyi.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.domain.*;
import com.ruoyi.service.IProtocolAnalysisService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 协议解析Controller
 */
@Api(tags = "协议解析")
@RestController
@RequestMapping("/system/protocolAnalysis")
public class ProtocolAnalysisController extends BaseController {
    @Autowired
    private IProtocolAnalysisService protocolAnalysisService;

    /**
     * 获取路口数据
     */
    @ApiOperation(value="获取路口数据")
    @PreAuthorize("@ss.hasPermi('system:protocol:cross')")
    @PostMapping("/cross")
    public AjaxResult getCross(@RequestBody ProtocolObjectMap protocolObjectMap) {
        // 需要2个属性，一个crossInfo，对应/crossDetail/crossId
        // 一个crossData，对应/crosses/crossId
        ProtocolObject protocolObject = protocolObjectMap.getPhaseObject();
        if (protocolObject == null) {
            return warn("未获取到路口数据");
        }
        Map<String, Object> result = new HashMap<>();
        BaseCrossesDto crossInfo = protocolAnalysisService.getCrossInfo(protocolObject);
        BaseCrosses crossData = protocolAnalysisService.getCrossData(protocolObject);
        result.put("crossInfo", crossInfo);
        result.put("crossData", crossData);
        return AjaxResult.success(result);
    }

    /**
     * 获取相位数据
     */
    @ApiOperation(value="获取相位数据")
    @PreAuthorize("@ss.hasPermi('system:protocol:phase')")
    @PostMapping("/phase")
    public AjaxResult getPhase(@RequestBody ProtocolObjectMap protocolObjectMap) {
        // 一个phaseNowList，对应/phase/crossPhase/?crossId=xxx
        ProtocolObject protocolObject = protocolObjectMap.getPhaseObject();
        Map<String, Object> result = new HashMap<>();
        List<UtcPhase> phaseNowList = protocolAnalysisService.transformPhaseData(protocolObject);
        result.put("phaseNowList", phaseNowList);
        return AjaxResult.success(result);
    }

    /**
     * 获取相位阶段数据
     */
    @ApiOperation(value="获取相位阶段数据")
    @PreAuthorize("@ss.hasPermi('system:protocol:stagePhase')")
    @PostMapping("/stagePhase")
    public AjaxResult getStagePhase(@RequestBody ProtocolObjectMap protocolObjectMap) {
        ProtocolObject phaseObject = protocolObjectMap.getPhaseObject();
        ProtocolObject stageObject = protocolObjectMap.getStageObject();
        Map<String, Object> result = new HashMap<>();
        List<ItcStagePhase> phaseList = protocolAnalysisService.transformPhaseStageData(phaseObject, stageObject);
        result.put("stagePhaseList", phaseList);
        return success(result);
    }

    /**
     * 获取阶段数据
     */
    @ApiOperation(value="获取阶段数据")
    @PreAuthorize("@ss.hasPermi('system:protocol:stage')")
    @PostMapping("/stage")
    public AjaxResult getStage(@RequestBody ProtocolObjectMap protocolObjectMap) {
        ProtocolObject protocolObject = protocolObjectMap.getStageObject();
        if (protocolObject == null) {
            return AjaxResult.warn("未获取到阶段数据");
        }
        Map<String, Object> result = new HashMap<>();
        List<UtcStage> stageList = protocolAnalysisService.transformStageData(protocolObject);
        result.put("stageList", stageList);
        return success(result);
    }

    /**
     * 获取阶段方案数据
     */
    @ApiOperation(value="获取阶段方案数据")
    @PreAuthorize("@ss.hasPermi('system:protocol:stageScheme')")
    @PostMapping("/stageScheme")
    public AjaxResult getStageScheme(@RequestBody ProtocolObjectMap protocolObjectMap) {
        ProtocolObject stageObject = protocolObjectMap.getStageObject();
        ProtocolObject schemeObject = protocolObjectMap.getSchemeObject();
        if (stageObject == null || schemeObject == null) {
            return AjaxResult.warn("未获取到阶段方案数据");
        }
        Map<String, Object> result = new HashMap<>();
        List<UtcStageScheme> schemeList = protocolAnalysisService.transformStageSchemeData(stageObject, schemeObject);
        result.put("stageSchemeList", schemeList);
        return success(result);
    }

    /**
     * 获取方案数据
     */
    @ApiOperation(value="获取方案数据")
    @PreAuthorize("@ss.hasPermi('system:protocol:scheme')")
    @PostMapping("/scheme")
    public AjaxResult getScheme(@RequestBody ProtocolObjectMap protocolObjectMap) {
        ProtocolObject protocolObject = protocolObjectMap.getSchemeObject();
        if (protocolObject == null) {
            return AjaxResult.warn("未获取到方案数据");
        }
        Map<String, Object> result = new HashMap<>();
        List<UtcScheme> schemeList = protocolAnalysisService.transformSchemeData(protocolObject);
        result.put("schemeList", schemeList);
        return success(result);
    }

    /**
     * 获取方案日计划数据
     */
    @ApiOperation(value="获取方案日计划数据")
    @PreAuthorize("@ss.hasPermi('system:protocol:planScheme')")
    @PostMapping("/planScheme")
    public AjaxResult getPlanScheme(@RequestBody ProtocolObjectMap protocolObjectMap) {
        ProtocolObject schemeObject = protocolObjectMap.getSchemeObject();
        ProtocolObject planObject = protocolObjectMap.getPlanObject();
        if (schemeObject == null || planObject == null) {
            return AjaxResult.warn("未获取到方案日计划数据");
        }
        Map<String, Object> result = new HashMap<>();
        List<UtcPlanScheme> schemeList = protocolAnalysisService.transformPlanSchemeData(schemeObject, planObject);
        result.put("planSchemeList", schemeList);
        return success(result);
    }

    /**
     * 获取日计划数据
     */
    @ApiOperation(value="获取日计划数据")
    @PreAuthorize("@ss.hasPermi('system:protocol:plan')")
    @PostMapping("/plan")
    public AjaxResult getPlan(@RequestBody ProtocolObjectMap protocolObjectMap) {
        ProtocolObject protocolObject = protocolObjectMap.getPlanObject();
        if (protocolObject == null) {
            return AjaxResult.warn("未获取到日计划数据");
        }
        Map<String, Object> result = new HashMap<>();
        List<UtcPlan> planList = protocolAnalysisService.transformPlanData(protocolObject);
        result.put("planList", planList);
        return success(result);
    }

    /**
     * 获取调度计划数据
     */
    @ApiOperation(value="获取调度计划数据")
    @PreAuthorize("@ss.hasPermi('system:protocol:schedulePlan')")
    @PostMapping("/schedulePlan")
    public AjaxResult getSchedulePlan(@RequestBody ProtocolObjectMap protocolObjectMap) {
        ProtocolObject planObject = protocolObjectMap.getPlanObject();
        ProtocolObject scheduleObject = protocolObjectMap.getScheduleObject();
        if (planObject == null || scheduleObject == null) {
            return AjaxResult.warn("未获取到调度计划数据");
        }
        Map<String, Object> result = new HashMap<>();
        List<UtcSchedulPlan> planList = protocolAnalysisService.transformSchedulePlanData(planObject, scheduleObject);
        result.put("schedulePlanList", planList);
        return success(result);
    }

}
