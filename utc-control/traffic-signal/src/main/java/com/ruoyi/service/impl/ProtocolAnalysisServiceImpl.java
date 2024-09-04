package com.ruoyi.service.impl;

import com.ruoyi.domain.*;
import com.ruoyi.mapper.BaseCrossesMapper;
import com.ruoyi.mapper.EmsTsControlersMapper;
import com.ruoyi.service.IBaseCrossesService;
import com.ruoyi.service.IProtocolAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ProtocolAnalysisServiceImpl implements IProtocolAnalysisService {

    @Autowired
    private EmsTsControlersMapper emsTsControlersMapper;

    @Autowired
    private BaseCrossesMapper baseCrossesMapper;

    @Autowired
    private IBaseCrossesService baseCrossesService;

    /**
     * crossInfo获取
     */
    @Override
    public BaseCrossesDto getCrossInfo(ProtocolObject protocolObject) {
        boolean check = checkObjectLegal(protocolObject);
        if (!check) {
            return null;
        }
        Long signalId = protocolObject.getSignalId();
        String ipv4Str = intToIp(signalId);
        EmsTsControlers emsTsControlers = emsTsControlersMapper.selectEmsTsControlersByIp(ipv4Str);

        BaseCrosses baseCrosses = baseCrossesMapper.selectCrossIdBySignalIp(emsTsControlers.getSignalIp());
        BaseCrossesDto crossDto = baseCrossesService.selectBaseCrossDtoById(baseCrosses.getId());
        return crossDto;
    }

    /**
     * crossData获取
     */
    @Override
    public BaseCrosses getCrossData(ProtocolObject protocolObject){
        boolean check = checkObjectLegal(protocolObject);
        if (!check) {
            return null;
        }
        Long signalId = protocolObject.getSignalId();
        String ipv4Str = intToIp(signalId);
        EmsTsControlers emsTsControlers = emsTsControlersMapper.selectEmsTsControlersByIp(ipv4Str);

        BaseCrosses baseCrosses = baseCrossesMapper.selectCrossIdBySignalIp(emsTsControlers.getSignalIp());
        return baseCrosses;
    }

    /**
     * 根据返回的相位信息，通过协议转换为前端展示可用的数据格式
     */
    @Override
    public List<UtcPhase> transformPhaseData(ProtocolObject protocolObject) {
        boolean check = checkObjectLegal(protocolObject);
        if (!check) {
            return null;
        }

        // 基础数据准备
        Long signalId = protocolObject.getSignalId();
        String ipv4Str = intToIp(signalId);
        // 获取到信号机的详细数据
        EmsTsControlers emsTsControlers = emsTsControlersMapper.selectEmsTsControlersByIp(ipv4Str);

        List<UtcPhase> phaseNowList = new ArrayList<>();
        // crossInfo获取
        BaseCrosses baseCrosses = baseCrossesMapper.selectCrossIdBySignalIp(emsTsControlers.getSignalIp());

        // phaseNowList获取
        List<HashMap> phaseInfo = (List<HashMap>) protocolObject.getDataInfo().get("phaseInfo");
        if (phaseInfo == null || phaseInfo.isEmpty()) {
            return new ArrayList<>();
        } else {
            for (HashMap phaseInfoDto : phaseInfo) {
                UtcPhase utcPhase = new UtcPhase();
                // 相位基础信息
                Integer phaseNo = (Integer) phaseInfoDto.get("phaseId");
                Long longObj = Long.valueOf(phaseNo);
                utcPhase.setId(longObj);
                utcPhase.setCrossId(String.valueOf(baseCrosses.getId()));
                utcPhase.setPhaseName("");
                // 最小绿、延迟绿、最大绿12
                Integer minGreen = (Integer) phaseInfoDto.get("minGreen");
                Integer delayGreen = (Integer) phaseInfoDto.get("delayGreen");
                Integer maxGreen1 = (Integer) phaseInfoDto.get("maxGreen1");
                Integer maxGreen2 = (Integer) phaseInfoDto.get("maxGreen2");
                Long minGreenLong = minGreen == null ? -1L : Long.valueOf(minGreen);
                Long delayGreenLong = delayGreen == null ? -1L : Long.valueOf(delayGreen) / 10;
                Long maxGreen1Long = maxGreen1 == null ? -1L : Long.valueOf(maxGreen1);
                Long maxGreen2Long = maxGreen2 == null ? -1L : Long.valueOf(maxGreen2);
                utcPhase.setMinGreen(minGreenLong);
                utcPhase.setDelayGreen(delayGreenLong);
                utcPhase.setMaxGreen1(maxGreen1Long);
                utcPhase.setMaxGreen2(maxGreen2Long);
                // 绿闪时间
                HashMap clearTrans1 = (HashMap) phaseInfoDto.get("clearTrans1");
                Integer lightTimeGreen = (Integer) clearTrans1.get("lightTime");
                Long lightTimeGreenLong = lightTimeGreen == null ? -1L : Long.valueOf(lightTimeGreen);
                utcPhase.setFlashGreen(lightTimeGreenLong);
                // 黄灯时间
                HashMap clearTrans2 = (HashMap) phaseInfoDto.get("clearTrans2");
                Integer lightTimeYellow = (Integer) clearTrans2.get("lightTime");
                Long lightTimeYellowLong = lightTimeYellow == null ? -1L : Long.valueOf(lightTimeYellow);
                utcPhase.setYellow(lightTimeYellowLong);
                // 全红时间
                HashMap clearTrans3 = (HashMap) phaseInfoDto.get("clearTrans3");
                Integer lightTimeRed = (Integer) clearTrans3.get("lightTime");
                Long lightTimeRedLong = lightTimeRed == null ? -1L : Long.valueOf(lightTimeRed);
                utcPhase.setAllRed(lightTimeRedLong);
                // 红闪时间
                HashMap enterTrans1 = (HashMap) phaseInfoDto.get("enterTrans1");
                Integer lightTimeFlashRed = (Integer) enterTrans1.get("lightTime");
                Long lightTimeFlashRedLong = lightTimeFlashRed == null ? -1L : Long.valueOf(lightTimeFlashRed);
                utcPhase.setFlashRed(lightTimeFlashRedLong);
                // 渠化信息
                List<Integer> phaseLight = (List<Integer>) phaseInfoDto.get("phaseLight");
//                Long[] phaseLight = phaseInfoDto.getPhaseLight();
                String channelization = getChannelizationByPhaseLight(phaseLight);
                utcPhase.setChannelization(channelization);
                phaseNowList.add(utcPhase);
            }
        }


        return phaseNowList;
    }

    /**
     * 根据返回的相位阶段信息，通过协议转换为前端展示可用的数据格式
     */
    @Override
    public List<ItcStagePhase> transformPhaseStageData(ProtocolObject phaseObject, ProtocolObject stageObject){
        // stagePhase数据需要一个对应stagePhase/cross/?crossId=接口的数据
        // 其功能为传入一个crossId，找到数据库里包含的phase，然后再获取到itc_stage_phase对应的数据
        // 回传的是一个List<ItcStagePhase>
        List<ItcStagePhase> itcStagePhaseList = new ArrayList<>();

        // 先判断两个包体是否为同一个信号机传来的
        Long phaseSignalId = phaseObject.getSignalId();
        Long stageSignalId = stageObject.getSignalId();
        if (!phaseSignalId.equals(stageSignalId)) {
            return null;
        }

        // 获取相位包体的dataInfo
        List<HashMap> phaseInfo = (List<HashMap>) phaseObject.getDataInfo().get("phaseInfo");
        Map<Integer, HashMap<String, Object>> phaseIdToPhaseMap = new HashMap<>();
        for (HashMap phaseMap : phaseInfo) {
            // 检查phaseId是否存在
            if (phaseMap.containsKey("phaseId") && phaseMap.get("phaseId") instanceof Integer) {
                Integer phaseId = (Integer) phaseMap.get("phaseId");
                phaseIdToPhaseMap.put(phaseId, phaseMap);
            }
        }
        // 获取阶段包体的dataInfo
        List<HashMap> stageInfo = (List<HashMap>) stageObject.getDataInfo().get("groupConfig");

        if (phaseInfo == null || phaseInfo.isEmpty() || stageInfo == null || stageInfo.isEmpty()) {
            return new ArrayList<>();
        } else {
            for (HashMap stageMap : stageInfo) {
                // 获取阶段涉及了哪些相位
                List<Integer> groupPhase = (List<Integer>) stageMap.get("groupPhase");
                List<Integer> phaseNoList = new ArrayList<>();
                // groupPhase共有64bit数据
                for (int i = 0; i < 8; i++) {
                    Integer phaseNo = groupPhase.get(i);
                    // 严格获取8bit的数据
                    phaseNo = phaseNo & 0xFF;
                    for (int j = 0; j < 8; j++) {
                        // 获取为1的值
                        if ((phaseNo & (1 << j)) != 0L) {
                            // 相位的No是从1开始的，所以需要+1
                            phaseNoList.add(i * 8 + j + 1);
                        }
                    }
                }
                // 寻找phaseInfo中对应phaseNo的数据，获取晚启动、早结束、渠化信息
                List<Integer> laterTime = (List<Integer>) stageMap.get("laterTime");
                List<Integer> earlyTime = (List<Integer>) stageMap.get("earlyTime");
                for (Integer phaseNo : phaseNoList) {
                    Map<String, Object> phase = phaseIdToPhaseMap.get(phaseNo);
                    if (phase != null) {
                        ItcStagePhase itcStagePhase = new ItcStagePhase();
                        // 获取渠化信息
                        List<Integer> phaseLight = (List<Integer>) phase.get("phaseLight");
                        String channelization = getChannelizationByPhaseLight(phaseLight);
                        itcStagePhase.setChannelization(channelization);
                        // 晚启动时间、早结束时间
                        Integer deferSyTimeInteger = laterTime.get(phaseNo - 1);
                        Integer earlyEndTimeInteger = earlyTime.get(phaseNo - 1);
                        itcStagePhase.setDeferSyTime(deferSyTimeInteger);
                        itcStagePhase.setEarlyEndTime(earlyEndTimeInteger);
                        // stageId和phaseId用相应的No替补
                        itcStagePhase.setPhaseId(Long.valueOf(phaseNo));
                        Integer stageIdInteger = (Integer) stageMap.get("groupId");
                        Long stageId = stageIdInteger == null ? -1L : Long.valueOf(stageIdInteger);
                        itcStagePhase.setStageId(stageId);
                        itcStagePhaseList.add(itcStagePhase);
                    }
                }

            }
        }

        return itcStagePhaseList;
    }

    /**
     * 根据返回的阶段信息，通过协议转换为前端展示可用的数据格式
     */
    @Override
    public List<UtcStage> transformStageData(ProtocolObject protocolObject){
        // stage数据需要一个对应stage/cross?crossId=接口的数据
        // 其吧protocolObject中的数据转化为UtcStage的对象，只需要stageNo
        // 回传的是一个List<UtcStage>
        boolean check = checkObjectLegal(protocolObject);
        if (!check) {
            return null;
        }

        List<UtcStage> stageList = new ArrayList<>();

        List<HashMap> groupConfig = (List<HashMap>) protocolObject.getDataInfo().get("groupConfig");
        if (groupConfig == null || groupConfig.isEmpty()) {
            return new ArrayList<>();
        } else {
            for (HashMap stageMap : groupConfig) {
                Integer stageNo = (Integer) stageMap.get("groupId");
                Long stageNoLong = stageNo == null ? -1L : Long.valueOf(stageNo);
                UtcStage utcStage = new UtcStage();
                utcStage.setId(stageNoLong);
                stageList.add(utcStage);
            }
        }
        return stageList;
    }

    /**
     * 根据返回的方案阶段信息，通过协议转换为前端展示可用的数据格式
     */
    @Override
    public List<UtcStageScheme> transformStageSchemeData(ProtocolObject stageObject, ProtocolObject schemeObject){
        // 等效于/utcscheme/scheme/cross?crossId=接口的数据
        // 需要获得一个List<UtcStageScheme>
        // 其中需要的数据为stageSchemeId——planId、stageId——groupId、stageSn——通过for获取设定、stageTime——groupTime转换过来

        List<UtcStageScheme> stageList = new ArrayList<>();

        // 判断两个包体是否来源同一台信号机
        Long stageSignalId = stageObject.getSignalId();
        Long schemeSignalId = schemeObject.getSignalId();
        if (!stageSignalId.equals(schemeSignalId)) {
            return  null;
        }

        // 获取阶段包体的dataInfo
        List<HashMap> stageInfo = (List<HashMap>) stageObject.getDataInfo().get("groupConfig");
        Map<Integer, HashMap<String, Object>> stageIdToStageMap = new HashMap<>();
        for (HashMap stageMap : stageInfo) {
            // 检查groupId是否存在
            if (stageMap.containsKey("groupId") && stageMap.get("groupId") instanceof Integer) {
                Integer stageId = (Integer) stageMap.get("groupId");
                stageIdToStageMap.put(stageId, stageMap);
            }
        }

        // 获取方案包体的dataInfo
        List<HashMap> schemeInfo = (List<HashMap>) schemeObject.getDataInfo().get("planList");

        if (stageInfo == null || stageInfo.isEmpty() || schemeInfo == null || schemeInfo.isEmpty()) {
            return new ArrayList<>();
        } else {
            for (HashMap schemeMap : schemeInfo) {
                // 获取方案包含了哪些阶段
                List<Integer> phaseGroup = (List<Integer>) schemeMap.get("phaseGroup");
                List<Integer> stageNoList = new ArrayList<>();
                // 最多有16个阶段，当出现0时默认后续没有阶段
                for (int i = 0;i < 16; i++) {
                    Integer stageNo = phaseGroup.get(i);
                    if (stageNo != 0) {
                        stageNoList.add(stageNo);
                    } else {
                        break;
                    }
                }
                // 相位阶段时间链获取
                List<Integer> groupTime = (List<Integer>) schemeMap.get("groupTime");
                Integer stageSn = 1;  // 排序
                // 寻找对应的阶段数据
                for (Integer stageNo : stageNoList) {
                    Map<String, Object> stage = stageIdToStageMap.get(stageNo);
                    if (stage != null) {
                        UtcStageScheme utcStageScheme = new UtcStageScheme();
                        utcStageScheme.setStageSn(stageSn);
                        // 计算阶段时间
                        if (groupTime != null && groupTime.size() > 0) {
                            Integer stageTime = groupTime.get(stageSn - 1);
                            Integer low8Bits = stageTime & 0xFF;
                            Integer mid9To16Bits = (stageTime >> 8) & 0xFF;
                            Integer dbStageTime = (low8Bits << 8) + mid9To16Bits;
                            utcStageScheme.setStageTime(dbStageTime);
                        }
                        Integer schemeNo = (Integer) schemeMap.get("planId");
                        Long schemeNoLong = schemeNo == null ? -1L : Long.valueOf(schemeNo);
                        utcStageScheme.setStageSchemeId(schemeNoLong);
                        utcStageScheme.setStageId(Long.valueOf(stageNo));
                        stageSn++;
                        stageList.add(utcStageScheme);
                    }
                }

            }
        }

        return stageList;
    }

    /**
     * 根据返回的方案信息，通过协议转换为前端展示可用的数据格式
     */
    @Override
    public List<UtcScheme> transformSchemeData(ProtocolObject protocolObject){
        // 等效于/system/scheme/cross?crossId=接口的数据
        // 需要获得一个List<UtcScheme>
        // 其中需要的数据为crossId、schemeNo、cycleLen、coordPhaseNo、offset
        boolean check = checkObjectLegal(protocolObject);
        if (!check) {
            return null;
        }

        List<UtcScheme> schemeList = new ArrayList<>();

        List<HashMap> planList = (List<HashMap>) protocolObject.getDataInfo().get("planList");
        if (planList == null && planList.isEmpty()) {
            return new ArrayList<>();
        } else {
            for (HashMap schemeMap : planList) {
                UtcScheme utcScheme = new UtcScheme();
                Integer planId = (Integer) schemeMap.get("planId");
                Long schemeNo = planId == null ? -1L : Long.valueOf(planId);
                utcScheme.setId(schemeNo);
                Integer cycleLenInteger = (Integer) schemeMap.get("cycleLen");
                Long cycleLen = cycleLenInteger == null ? -1L : Long.valueOf(cycleLenInteger);
                utcScheme.setCycleLen(cycleLen);
                Integer coordNo = (Integer) schemeMap.get("coordNo");
                Long coordPhaseNo = coordNo == null ? -1L : Long.valueOf(coordNo);
                utcScheme.setCoordPhaseNo(coordPhaseNo);
                Integer offsetTimeInteger = (Integer) schemeMap.get("offsetTime");
                Long offset = offsetTimeInteger == null ? -1L : Long.valueOf(offsetTimeInteger);
                utcScheme.setOffSet(offset);
                schemeList.add(utcScheme);
            }
        }
        return schemeList;
    }

    /**
     * 根据返回的方案日计划信息，通过协议转换为前端展示可用的数据格式
     */
    @Override
    public List<UtcPlanScheme> transformPlanSchemeData(ProtocolObject schemeObject, ProtocolObject planObject){
        // 等效于/system/planScheme/{crossId}接口的数据
        // 需要获得一个List<UtcPlanScheme>
        //
        List<UtcPlanScheme> schemeList = new ArrayList<>();
        // 判断两个包体是否来源同一台信号机
        Long schemeSignalId = schemeObject.getSignalId();
        Long planSignalId = planObject.getSignalId();
        if (!schemeSignalId.equals(planSignalId)) {
            return null;
        }

        // 获取方案包体的dataInfo
        List<HashMap> schemeInfo = (List<HashMap>) schemeObject.getDataInfo().get("planList");
        Map<Integer, HashMap<String, Object>> schemeIdToSchemeMap = new HashMap<>();
        for (HashMap schemeMap : schemeInfo) {
            // 检查id是否存在
            if (schemeMap.containsKey("planId") && schemeMap.get("planId") instanceof Integer) {
                Integer schemeId = (Integer) schemeMap.get("planId");
                schemeIdToSchemeMap.put(schemeId, schemeMap);
            }
        }
        // 获取日计划包体的dataInfo
        List<HashMap> planInfo = (List<HashMap>) planObject.getDataInfo().get("dayplanList");

        // 非空判断
        if (schemeInfo == null || schemeInfo.isEmpty() || planInfo == null || planInfo.isEmpty()) {
            return new ArrayList<>();
        } else {
            for (HashMap planMap : planInfo) {
                // 获取日计划涉及到了哪些方案
                List<Integer> planNum = (List<Integer>) planMap.get("planNum");
                List<Integer> schemeNoList = new ArrayList<>();
                // 方案最多48个，遇0结束
                for (int i = 0; i < 48; i++) {
                    Integer schemeNo = planNum.get(i);
                    if (schemeNo != 0) {
                        schemeNoList.add(schemeNo);
                    } else {
                        break;
                    }
                }
                // 时段开始时间链获取
                List<Integer> planStar = (List<Integer>) planMap.get("planStar");
                // 时段运行模式链获取
                List<Integer> planType = (List<Integer>) planMap.get("planType");
                for (int i = 0; i < schemeNoList.size(); i++) {
                    Integer schemeNo = schemeNoList.get(i);
                    Map<String, Object> scheme = schemeIdToSchemeMap.get(schemeNo);
                    if (scheme != null) {
                        UtcPlanScheme utcPlanScheme = new UtcPlanScheme();
                        // 协议中是低位分钟、高位时钟，但是科力实际是低位时钟、高位分钟
                        Integer hour = planStar.get(2 * i);
                        Integer minute = planStar.get(2 * i + 1);
                        String time = getTimeStrByNum(hour, minute);
                        utcPlanScheme.setStartTime(time);
                        utcPlanScheme.setSchemeId(Long.valueOf(schemeNo));
                        Integer planNo = (Integer) planMap.get("dayId");
                        Long planNoLong = planNo == null ? -1L : Long.valueOf(planNo);
                        utcPlanScheme.setPlanId(planNoLong);
                        utcPlanScheme.setOperatingMode(Long.valueOf(planType.get(i)));
                        schemeList.add(utcPlanScheme);
                    }
                }
            }
        }

        return schemeList;
    }

    /**
     * 根据返回的日计划信息，通过协议转换为前端展示可用的数据格式
     */
    @Override
    public List<UtcPlan> transformPlanData(ProtocolObject protocolObject){
        // 等效于/system/plan/cross?crossId=接口的数据
        // 需要获得一个List<UtcPlanScheme>
        //
        boolean check = checkObjectLegal(protocolObject);
        if (!check) {
            return null;
        }

        List<UtcPlan> planList = new ArrayList<>();

        List<HashMap> dayplanList = (List<HashMap>) protocolObject.getDataInfo().get("dayplanList");
        if (dayplanList == null || dayplanList.isEmpty()) {
            return new ArrayList<>();
        } else {
            for (HashMap dayPlanMap : dayplanList) {
                Integer planNo = (Integer) dayPlanMap.get("dayId");
                Long planNoLong = planNo == null ? -1L : Long.valueOf(planNo);
                UtcPlan utcPlan = new UtcPlan();
                utcPlan.setPlanId(planNoLong);
                planList.add(utcPlan);
            }
        }

        return planList;
    }

    /**
     * 根据返回的调度计划信息，通过协议转换为前端展示可用的数据格式
     */
    @Override
    public List<UtcSchedulPlan> transformSchedulePlanData(ProtocolObject planObject, ProtocolObject ScheduleObject){
        // 等效于/system/schedulePlan/?crossId=接口的数据
        // 需要获得一个List<UtcPlanScheme>
        //
        List<UtcSchedulPlan> planScheduleNowList = new ArrayList<>();

        // 判断两个包体是否来源同一台信号机
        Long planSignalId = planObject.getSignalId();
        Long scheduleSignalId = ScheduleObject.getSignalId();
        if (!planSignalId.equals(scheduleSignalId)) {
            return null;
        }

        List<HashMap> dispatchList = (List<HashMap>) ScheduleObject.getDataInfo().get("dispatchList");
        if (dispatchList == null || dispatchList.isEmpty()) {
            return new ArrayList<>();
        } else {
            for (HashMap scheduleMap : dispatchList) {
                UtcSchedulPlan utcSchedulPlan = new UtcSchedulPlan();
                Integer dispatchId = (Integer) scheduleMap.get("dispatchId");
                Long scheduleId = dispatchId == null ? -1L : Long.valueOf(dispatchId);
                utcSchedulPlan.setId(scheduleId);
                Integer dayplanNo = (Integer) scheduleMap.get("dayplanNo");
                Long planId = dayplanNo == null ? -1L : Long.valueOf(dayplanNo);
                utcSchedulPlan.setPlanId(planId);
                Integer level = (Integer) scheduleMap.get("level");
                utcSchedulPlan.setPriority(level);
                // 星期值、月份值、日期值处理
                Integer week = (Integer) scheduleMap.get("week");
                Integer month = (Integer) scheduleMap.get("month");
                Integer day = (Integer) scheduleMap.get("day");
                Long weekLong = week == null ? -1L : Long.valueOf(week);
                Long monthLong = month == null ? -1L : Long.valueOf(month);
                Long dayLong = day == null ? -1L : Long.valueOf(day);
                utcSchedulPlan.setPlanWeek(protocolWeekToDbWeek(weekLong));
                utcSchedulPlan.setPlanMonth(protocolMonthToDbMonth(monthLong));
                utcSchedulPlan.setPlanDay(protocolDayToDbDay(dayLong));
                if (weekLong == 0L) {
                    utcSchedulPlan.setTimeType(0);
                } else {
                    utcSchedulPlan.setTimeType(1);
                }
                planScheduleNowList.add(utcSchedulPlan);
            }
        }
        return planScheduleNowList;
    }



    /**
     * 根据包体中的信号机IP查询数据库中是否有相对应的信号机
     * 有则合法，无则非法
     * @param protocolObject
     * @return
     */
    private boolean checkObjectLegal(ProtocolObject protocolObject) {
        Long signalId = protocolObject.getSignalId();
        if (signalId == null || signalId <= 0) {
            return false;
        }
        String ipv4Str = intToIp(signalId);
        EmsTsControlers emsTsControlers = emsTsControlersMapper.selectEmsTsControlersByIp(ipv4Str);
        if (emsTsControlers == null) {
            return false;
        }
        return true;
    }

    /**
     * 将十进制数值转换为IPv4字符串
     */
    private String intToIp(Long ip) {
        StringBuilder sb = new StringBuilder();
        for (int i = 24; i >= 0; i -= 8) {
            // 取出高8位，并右移相应位置
            sb.append((ip >> i) & 0xFF).append(".");
        }
        // 删除最后一个"."
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }

    /**
     * 通过相位数据获取渠化信息
     */
    private String getChannelizationByPhaseLight(List<Integer> phaseLight) {
        List<Long> location = new ArrayList<>();
        // 只取前32bit
        for (int i = 0; i < 4; i++) {
            Integer light = phaseLight.get(i);
            // 严格获取8bit的数据
            light = light & 0xFF;
            for (int j = 0; j < 8; j++) {
                // 获取8bit为1的位置
                if ((light & (1 << j)) != 0L) {
                    location.add(Long.valueOf(i * 8 + j));
                }
            }
        }
        StringBuilder sb = new StringBuilder("33333333333333333333333333333333");
        for (Long l : location) {
            sb.setCharAt(l.intValue(), '2');
        }
        String channelization = sb.toString();
        return channelization;
    }

    /**
     * 数值转换为时间字符串
     */
    private String getTimeStrByNum(Integer hour, Integer minute) {
        // 格式化小时
        String formattedHour = hour < 10 ? "0" + hour : String.valueOf(hour);
        // 格式化分钟
        String formattedMinute = minute < 10 ? "0" + minute : String.valueOf(minute);
        // 返回组合结果
        return formattedHour + ":" + formattedMinute;
    }

    private Long protocolWeekToDbWeek(Long protocolWeek) {
        if (protocolWeek == null) {
            return 0L;
        }
        Long result= 0L;
        // 周一到周六
        for (int i = 1; i <= 6; i++) {
            Long bitValue = (protocolWeek >> i) & 0x01;
            result |= (bitValue << (7 - i));
        }
        // 周日
        boolean sunday = (protocolWeek & 0x01) == 1;
        if (sunday) {
            result |= (1);
        }

        return result;

    }

    private Long protocolMonthToDbMonth(Long protocolMonth) {
        if (protocolMonth == null) {
            return 0L;
        }
        Long result = 0L;

        for (int i = 0; i <= 11; i++) {
            Long bitValue = (protocolMonth >> (i + 1)) & 0x01;
            result |= (bitValue << (11 - i));
        }

        return result;
    }

    private Long protocolDayToDbDay(Long protocolDay) {
        if (protocolDay == null) {
            return 0L;
        }
        Long result = 0L;
        for (int i = 0; i <= 30; i++) {
            Long bitValue = (protocolDay >> i) & 0x01;
            result |= (bitValue << (30 - i));
        }
        return result;
    }

}
