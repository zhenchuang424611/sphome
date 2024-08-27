package com.ruoyi.service.impl;

import com.ruoyi.domain.*;
import com.ruoyi.mapper.*;
import com.ruoyi.service.IBaseCrossesService;
import com.ruoyi.service.IMessageObjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.*;

@Service
public class MessageObjectServiceImpl implements IMessageObjectService {

    @Autowired
    private IBaseCrossesService baseCrossesService;

    @Autowired
    private BaseCrossesMapper baseCrossesMapper;

    @Autowired
    private UtcPhaseMapper utcPhaseMapper;

    @Autowired
    private UtcStageMapper utcStageMapper;

    @Autowired
    private UtcPlanMapper utcPlanMapper;

    @Autowired
    private UtcSchemeMapper utcSchemeMapper;

    @Autowired
    private UtcScheduleMapper utcScheduleMapper;

    @Autowired
    private ItcStagePhaseMapper itcStagePhaseMapper;

    @Autowired
    private UtcStageSchemeMapper utcStageSchemeMapper;

    @Autowired
    private UtcPlanSchemeMapper utcPlanSchemeMapper;

    @Autowired
    private UtcSchedulPlanMapper utcSchedulPlanMapper;

    @Autowired
    private EmsTsControlersMapper emsTsControlersMapper;

    /**
     * 根据传入的crossId生成MessageObject
     */
    @Override
    public Map<String, MessageObject> createMessageObjectByCrossId(CrossSignalDto crossSignalDto){
        // 查询路口数据，并获取相应信号机ID
        Long crossId = crossSignalDto.getCrossId();
        BaseCrosses baseCrosses = baseCrossesMapper.selectBaseCrossesByID(crossId);
        Long signalNo = crossSignalDto.getSignalNo();
        if (baseCrosses == null || signalNo == null) {
            return null;
        }
        // 结果会包含多个包体，构建字典
        Map<String, MessageObject> result = new HashMap<>();

        // 相位包体
        MessageObject phaseSet = createPhaseSet(signalNo, crossId);
        result.put("phaseSet", phaseSet);

        // 阶段包体
        MessageObject phaseGroupSet = createPhaseGroupSet(signalNo, crossId);
        result.put("phaseGroupSet", phaseGroupSet);

        // 方案包体
        MessageObject planSet = createPlanSet(signalNo, crossId);
        result.put("planSet", planSet);

        // 日计划包体
        MessageObject dayPlanSet = createDayPlanSet(signalNo, crossId);
        result.put("dayPlanSet", dayPlanSet);

        // 调度计划包体
        MessageObject dispatchSet = createDispatchSet(signalNo, crossId);
        result.put("dispatchSet", dispatchSet);

        return result;
    }


    /** 处理相位数据，生成相应的数据包 */
    private MessageObject createPhaseSet(Long signalNo, Long crossId) {
        MessageObject result = new MessageObject();
//        result.setSignalNo(signalNo);
        result.setSignalNo(String.valueOf(signalNo));
        result.setFrameId(255L);
        result.setDataType(4L);

        // 用于处理相位渠化以及灯组数据的路口数据获取，其中的每个分支已按照北东南西排序（按照与北方向的偏转角排序）
        BaseCrossesDto baseCrossesDto = baseCrossesService.selectBaseCrossDtoById(crossId);
        // 获取当前路口、信号机在数据库中的所有相位
        List<UtcPhase> listUtcPhase = utcPhaseMapper.selectUtcPhaseByCrossId(String.valueOf(crossId));
        List<PhaseInfoDto> phaseInfo = new ArrayList<>();
        for (UtcPhase utcPhase : listUtcPhase) {
            // 处理最小绿、最大绿12、延长率、绿闪时间、黄灯时间、全红时间、红闪时间数据
//            // 查询相位相关的阶段表的id
//            List<ItcStagePhase> listStagePhase = itcStagePhaseMapper.selectItcStagePhaseListByPhaseId(utcPhase.getId());
//            // 以此循环获取相关阶段表
            PhaseInfoDto phase = new PhaseInfoDto();
//            phase.setPhaseName(String.valueOf(utcPhase.getId()));
//            phase.setPhaseId(utcPhase.getId());
            // 改用phaseNo，取值范围1-64
            phase.setPhaseId(utcPhase.getPhaseNo());
            List<Long> lightId = new ArrayList<>();
            // 处理渠化数据，得到单个元素仅包含数字3和数字2的字符串数组，每个元素代表一个分支
            // 分支方向默认为北、东、南、西
//            List<String> channelizationGroup = splitNumber(utcPhase.getChannelization());
//            for (int i = 0; i < channelizationGroup.size(); i++) {
//                BaseBranchesDto nowBranch = baseCrossesDto.getListBaseBranchDto().get(i);
//                boolean pedestrian = true;
//                for (int j = 0; j < channelizationGroup.get(i).length(); j++) {
//                    char ch = channelizationGroup.get(i).charAt(j);
//                    switch (ch) {
//                        case '2':
//                            // 只有是绿灯的时候才需要考虑设为1
//                            // 渠化的顺序为：车道灯组、人行道灯组、二次过街灯组
//                            int lampgroupSize = nowBranch.getListUtcLampgroups().size();
//                            if (j < lampgroupSize) {
//                                lightId.add(nowBranch.getListUtcLampgroups().get(j).getLightId());
//                            } else {
//                                // 下标需要减去车道灯组数量
//                                lightId.add(nowBranch.getListPedestrian().get(j - lampgroupSize).getLightId());
//                            }
//                        case '3':
//                            break;
//                        default:
//                            break;
//                    }
//                    }
//
//                }
            // 现在的渠化数据是32位的数据，按照LightId排序的
            String channelization = utcPhase.getChannelization();
            for (int i = 0; i < channelization.length(); i++) {
                char ch = channelization.charAt(i);
                switch (ch) {
                    case '2':
                        lightId.add(Long.valueOf(i + 1));
                        break;
                    default:
                        break;
                }
            }
            if (lightId.size() != 0) {
                for (Long light : lightId) {
                    Long location = (light - 1) / 8;  // 获取相位处于哪一位元素
                    Long bias = (light - 1) % 8;  // 获取相位的偏移量
                    Long number = 1L;
                    long l = number << bias;
                    phase.getPhaseLight()[Math.toIntExact(location)] += l;
                }
            }

            // 失去路权过渡灯色1——绿闪
            LightInfoDto clearTrans1 = new LightInfoDto();
            clearTrans1.setLightStatus(33L);
            clearTrans1.setLightTime(utcPhase.getFlashGreen());
            phase.setClearTrans1(clearTrans1);

            // 失去路权过渡灯色2——黄灯
            LightInfoDto clearTrans2 = new LightInfoDto();
            clearTrans2.setLightStatus(48L);
            clearTrans2.setLightTime(utcPhase.getYellow());
            phase.setClearTrans2(clearTrans2);

            // 失去路权过渡灯色3——全红
            LightInfoDto clearTrans3 = new LightInfoDto();
            clearTrans3.setLightStatus(16L);
            clearTrans3.setLightTime(utcPhase.getAllRed());
            phase.setClearTrans3(clearTrans3);

            // 获得路权过渡灯色——红闪
            LightInfoDto enterTrans1 = new LightInfoDto();
            enterTrans1.setLightStatus(17L);
            enterTrans1.setLightTime(utcPhase.getFlashRed());
            phase.setEnterTrans1(enterTrans1);

            // 其他灯色全部设为0
            phase.setEnterTrans2(new LightInfoDto());
            phase.setEnterTrans3(new LightInfoDto());
            phase.setStartEnter1(new LightInfoDto());
            phase.setStartEnter2(new LightInfoDto());
            phase.setStartEnter3(new LightInfoDto());
            phase.setStartClear1(new LightInfoDto());
            phase.setStartClear2(new LightInfoDto());
            phase.setStartClear3(new LightInfoDto());

            // 最小绿、最大绿12、延长绿、相位需求
            phase.setMinGreen(utcPhase.getMinGreen());
            phase.setMaxGreen1(utcPhase.getMaxGreen1());
            phase.setMaxGreen2(utcPhase.getMaxGreen2());
            phase.setDelayGreen(utcPhase.getDelayGreen() * 10);
            phase.setDemand(null);

            // 添加到phaseInfo数组中
            phaseInfo.add(phase);
        }

        Map<String, Object> dataInfo = new HashMap<>();
        dataInfo.put("phaseInfo", phaseInfo);
        result.setDataInfo(dataInfo);

        return result;
    }

    /** 处理相位阶段数据，生成相应的数据包 */
    private MessageObject createPhaseGroupSet(Long signalNo, Long crossId) {
        MessageObject result = new MessageObject();
//        result.setSignalNo(signalNo);
        result.setSignalNo(String.valueOf(signalNo));
        result.setFrameId(255L);
        result.setDataType(6L);
        Map<String, Object> dataInfo = new HashMap<>();

        List<UtcStage> listStage = utcStageMapper.selectUtcStagesByCrossId(crossId);
        dataInfo.put("groupNum", listStage.size());

        List<GroupConfigDto> groupConfig = new ArrayList<>();
        for (UtcStage utcStage : listStage) {
            GroupConfigDto group = new GroupConfigDto();
//            group.setGroupId(utcStage.getId());
            group.setGroupId(utcStage.getStageNo());
            // 获取当前阶段下对应的每个相位的ID
            List<ItcStagePhase> listStagePhase = itcStagePhaseMapper.selectItcStagePhaseByStageId(utcStage.getId());
            for (ItcStagePhase stagePhase : listStagePhase) {
                UtcPhase phase = utcPhaseMapper.selectUtcPhaseByID(stagePhase.getPhaseId());
                // 对相位序号的处理
                Long phaseNo = phase.getPhaseNo();
                Long location = (phaseNo - 1) / 8;  // 获取相位处于哪一位元素
                Long bias = (phaseNo - 1) % 8;  // 获取相位的偏移量
                Long number = 1L;
                long l = number << bias;
                group.getGroupPhase()[location.intValue()] += l;
                // 获取晚启动和早结束时间
                group.getLaterTime()[(int) (phaseNo - 1)] = Long.valueOf(stagePhase.getDeferSyTime());
                group.getEarlyTime()[(int) (phaseNo - 1)] = Long.valueOf(stagePhase.getEarlyEndTime());
            }
            groupConfig.add(group);
        }
        dataInfo.put("groupConfig", groupConfig);

        result.setDataInfo(dataInfo);
        return result;
    }

    /** 处理方案数据，生成相应的数据包 */
    private MessageObject createPlanSet(Long signalNo, Long crossId) {
        MessageObject result = new MessageObject();
//        result.setSignalNo(signalNo);
        result.setSignalNo(String.valueOf(signalNo));
        result.setFrameId(255L);
        result.setDataType(9L);
        Map<String, Object> dataInfo = new HashMap<>();

        List<UtcScheme> listScheme = utcSchemeMapper.selectUtcSchemesByCrossId(crossId);
        dataInfo.put("planNum", listScheme.size());

        List<PlanListDto> planList = new ArrayList<>();
        for (UtcScheme utcScheme : listScheme) {
            PlanListDto plan = new PlanListDto();
            // 方案序号
            plan.setPlanId(utcScheme.getSchemeNo());
            // 管理的路口数量
            plan.setCrossNo(1L);
            // 方案周期
            plan.setCycleLen(utcScheme.getCycleLen());
            // 方案协调序号
            plan.setCoordNo(utcScheme.getCoordPhaseNo());
            // 方案相位差时间
            plan.setOffsetTime(utcScheme.getOffSet());

            // 方案相位阶段类型默认给0x10
            // 方案相位阶段链：根据方案id查出相应的阶段信息，再根据stageSn排序后
            // 依次填入stageId
            List<UtcStageScheme> listStageScheme = utcStageSchemeMapper.selectUtcStageSchemeByStageSchemeId(utcScheme.getId());
            listStageScheme.sort(Comparator.comparing(UtcStageScheme::getStageSn));

            int listLength = listStageScheme.size() > 16 ? 16 : listStageScheme.size();
            for (int i = 0; i < listLength; i++) {
                // 方案相位阶段链
//                plan.getPhaseGroup()[i] = listStageScheme.get(i).getStageId();
                UtcStage stage = utcStageMapper.selectUtcStageByID(listStageScheme.get(i).getStageId());
                plan.getPhaseGroup()[i] = stage.getStageNo();
                // 方案相位阶段链时间
                Long stageTime = Long.valueOf(listStageScheme.get(i).getStageTime());
                Long low8Bits = stageTime & 0xFF;
                Long mid9To16Bits = (stageTime >> 8) & 0xFF;
                plan.getGroupTime()[i] = (low8Bits << 8) + mid9To16Bits;
            }

            planList.add(plan);
        }

        dataInfo.put("planList", planList);
        result.setDataInfo(dataInfo);
        return result;
    }

    /** 处理日计划数据，生成相应的数据包 */
    private MessageObject createDayPlanSet(Long signalNo, Long crossId) {
        MessageObject result = new MessageObject();
//        result.setSignalNo(signalNo);
        result.setSignalNo(String.valueOf(signalNo));
        result.setFrameId(255L);
        result.setDataType(11L);

        Map<String, Object> dataInfo = new HashMap<>();

        List<UtcPlan> listPlan = utcPlanMapper.selectUtcPlanByCrossId(crossId);
        dataInfo.put("dayplanNum", listPlan.size());

        List<DayPlanListDto> dayplanList = new ArrayList<>();
        for (UtcPlan utcPlan : listPlan) {
            Long planId = utcPlan.getPlanId();
            DayPlanListDto dayplan = new DayPlanListDto();
//            dayplan.setDayId(planId);
            dayplan.setDayId(utcPlan.getPlanNo());
            // crossNo取值范围1-8，表示一台信号机控制的路口数量，默认为1
            dayplan.setCrossNo(1L);
            Map<String, Long> params = new HashMap<>();
            params.put("crossId", crossId);
            params.put("planId", planId);
            List<UtcPlanScheme> listPlanScheme = utcPlanSchemeMapper.selectUtcPlanSchemeByCrossIdAndPlanId(params);
            // 对listPlanScheme按照开始时间排序
            listPlanScheme.sort(Comparator.comparing(scheme -> LocalTime.parse(scheme.getStartTime())));
            // 时段开始时间链、时段执行方案链、时段运行模式链、时段动作链12345678如何转换还需待定
            for (int i = 0; i < listPlanScheme.size(); i++) {
                UtcPlanScheme utcPlanScheme = listPlanScheme.get(i);
                // 时段开始时间链
                String timeStr = utcPlanScheme.getStartTime();
                String[] parts = timeStr.split(":");
                int hour = Integer.parseInt(parts[0]);
                int minute = Integer.parseInt(parts[1]);
                // 低位设置时钟，高位设置分钟，与协议相反
                dayplan.getPlanStar()[i * 2] = Long.valueOf(hour);
                dayplan.getPlanStar()[i * 2 + 1] = Long.valueOf(minute);

                // 时段执行方案链
//                dayplan.getPlanNum()[i] = utcPlanScheme.getSchemeId();
                UtcScheme scheme = utcSchemeMapper.selectUtcSchemeByID(utcPlanScheme.getSchemeId());
                dayplan.getPlanNum()[i] = scheme.getSchemeNo();

                // 时段运行模式链
                dayplan.getPlanType()[i] = utcPlanScheme.getOperatingMode();

            }
            dayplanList.add(dayplan);
        }
        dataInfo.put("dayplanList", dayplanList);

        result.setDataInfo(dataInfo);
        return result;
    }

    /** 处理调度表数据，生成相应的数据包 */
    private MessageObject createDispatchSet(Long signalNo, Long crossId) {
        MessageObject result = new MessageObject();
//        result.setSignalNo(signalNo);
        result.setSignalNo(String.valueOf(signalNo));
        result.setFrameId(255L);
        result.setDataType(12L);

        Map<String, Object> dataInfo = new HashMap<>();

        List<UtcSchedulPlan> listSchedule = utcSchedulPlanMapper.selectByCrossId(String.valueOf(crossId));
        dataInfo.put("dispatchNum", listSchedule.size());
        List<DispatchListDto> dispatchList = new ArrayList<>();
        for (UtcSchedulPlan utcSchedule : listSchedule) {
            DispatchListDto dispatch = new DispatchListDto();
//            dispatch.setDispatchId(utcSchedule.getId()); // 不确定对不对
//            UtcSchedule schedule = utcScheduleMapper.selectUtcScheduleByScheduleId(utcSchedule.getId());
            dispatch.setDispatchId(utcSchedule.getScheduleNo());
            // crossNo取值范围1-8，表示一台信号机控制的路口数量，默认为1
            dispatch.setCrossNo(1L);
            dispatch.setLevel(Long.valueOf(utcSchedule.getPriority()));
            // 数据库中的周数值bit7代表周一，bit1代表周日；协议的bit0代表周日，bit6代表周六
            Long dbWeek = utcSchedule.getPlanWeek();
            Long protocolWeek = dbWeekToProtocolWeek(dbWeek);
            dispatch.setWeek(protocolWeek);
            // 数据库中的月数值bit11代表一月，bit0代表十二月；协议的bit1代表一月，bit12代表十二月
            Long dbMonth = utcSchedule.getPlanMonth();
            Long protocolMonth = dbMonthToProtocolMonth(dbMonth);
            dispatch.setMonth(protocolMonth);
            // 数据库中的日数值bit31代表一号，bit1代表31号；协议中bit0代表一号，bit30代表31号
            Long dbDay = utcSchedule.getPlanDay();
            Long protocolDay = dbDayToProtocolDay(dbDay);
            dispatch.setDay(protocolDay);
            UtcPlan plan = utcPlanMapper.selectUtcPlanByPlanId(utcSchedule.getPlanId());
            dispatch.setDayplanNo(plan.getPlanNo());
            dispatchList.add(dispatch);
        }
        dataInfo.put("dispatchList", dispatchList);

        result.setDataInfo(dataInfo);
        return result;
    }

    /** 处理相位的渠化信息，以5为分界线划分数据 */
    public static List<String> splitNumber(String number) {
        List<String> groups = new ArrayList<>();
        StringBuilder currentGroup = new StringBuilder();

        int fiveCount = 0;

        for (char digit : number.toCharArray()) {
            if (digit == '5') {
                if (fiveCount < 4) {
                    // Add the current group to the list and reset it.
                    if (currentGroup.length() > 0) {
                        groups.add(currentGroup.toString());
                        currentGroup = new StringBuilder();
                    }
                    fiveCount++;
                } else {
                    // If this is the fourth 5, append it to the last group.
                    if (currentGroup.length() > 0) {
                        currentGroup.append(digit);
                        groups.add(currentGroup.toString());
                    }
                    break;
                }
            } else if (digit == '3' || digit == '2') {
                // Only start a new group if we are at the beginning of the sequence or after a 5.
                if (currentGroup.length() == 0 && fiveCount > 0) {
                    currentGroup = new StringBuilder();
                }
                currentGroup.append(digit);
            } else {
                // Append any other digit to the current group.
                currentGroup.append(digit);
            }
        }

        return groups;
    }

    /** 处理回传的数据，返回相应的包体 */
    @Override
    public Map<String, Object> createMessageObjectBySchemeNoAndStageNo(MessageQueryObject messageQueryObject){
        Map<String, Object> result = new HashMap<>();
        String signalIp = messageQueryObject.getSignalId();
        EmsTsControlers emsTsControlers = emsTsControlersMapper.selectEmsTsControlersByIp(signalIp);
        if (emsTsControlers == null || emsTsControlers.getCrossId() == null) {
            return null;
        }
        String crossId = emsTsControlers.getCrossId();

        // 尝试用对象加list请求获取数据，如果不行就用另外一个方法
        UtcScheme searchScheme = new UtcScheme();
        searchScheme.setCrossId(crossId);
        searchScheme.setSchemeNo(messageQueryObject.getDataInfo().getPlanNo());
        // 查询指定路口id下指定SchemeNo的scheme数据
        List<UtcScheme> listScheme = utcSchemeMapper.selectUtcSchemeList(searchScheme);
        if (listScheme.size() == 0) {
            return null;
        }
        UtcScheme resultScheme = listScheme.get(0);
        result.put("scheme", resultScheme);

        // 查询相应scheme相关的所有stageScheme数据
        List<UtcStageScheme> listStageScheme = utcStageSchemeMapper.selectUtcStageSchemeByStageSchemeId(resultScheme.getId());
        if (listStageScheme.size() == 0) {
            return null;
        }
        result.put("listStageScheme", listStageScheme);

        UtcStage searchStage = new UtcStage();
        searchStage.setCrossId(crossId);
        searchStage.setStageNo(messageQueryObject.getDataInfo().getPhasegroupNo());
        List<UtcStage> listStage = utcStageMapper.selectUtcStageList(searchStage);
        if (listStage.size() == 0) {
            return null;
        }
        Long stageId = listStage.get(0).getId();

        UtcStageScheme searchStageScheme = new UtcStageScheme();
        searchStageScheme.setStageId(stageId);
        searchStageScheme.setStageSchemeId(resultScheme.getId());
        List<UtcStageScheme> list = utcStageSchemeMapper.selectUtcStageSchemeList(searchStageScheme);
        if (list.size() == 0) {
            return null;
        }
        result.put("usingStageScheme", list.get(0));

        return result;
    }

    // 周数值转换
    private Long dbWeekToProtocolWeek(Long dbWeek) {
        if (dbWeek == null) {
            return null;
        }
        Long result = 0L;
        // 周日
        result += ((dbWeek >> 1) & 0x01);
        // 周一到周六
        for (int i = 1; i <= 6; i++) {
            result += (((dbWeek >> (8 - i)) & 0x01) << i);
        }
        return result;
    }

    // 月数值转换
    private Long dbMonthToProtocolMonth(Long dbMonth) {
        if (dbMonth == null) {
            return null;
        }
        Long result = 0L;
        for(int i = 0; i <= 11; i++) {
            result += (((dbMonth >> (11 - i)) & 0x01) << (i + 1));
        }
        return result;
    }

    // 日期数值转换
    private Long dbDayToProtocolDay(Long dbDay) {
        if (dbDay == null) {
            return null;
        }
        Long result = 0L;
        for (int i = 0; i < 31; i++) {
            result += (((dbDay >> (31 - i)) & 0x01) << i);
        }
        return result;
    }
//    /** 传来phaseSet、以及上述方法中的数据，回传所需要的数据 */
//    @Override
//    public Map<String, Object> createStageSchemeRelateByMessage(MessageQueryObject messageQueryObject, MessageObject phaseSet){
//
//
//        return null;
//    }

}
