package com.ruoyi.service.impl;

import com.ruoyi.domain.ItcStagePhase;
import com.ruoyi.domain.MessageObject;
import com.ruoyi.domain.PhaseInfoDto;
import com.ruoyi.domain.UtcPhase;
import com.ruoyi.mapper.*;
import com.ruoyi.service.IMessageObjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MessageObjectServiceImpl implements IMessageObjectService {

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

    /**
     * 根据传入的crossId生成MessageObject
     */
    @Override
    public List<MessageObject> createMessageObjectByCrossId(Long crossId){
        List<MessageObject> result = new ArrayList<>();


        return result;
    }


    /** 处理相位数据，生成相应的数据包 */
    private MessageObject createPhaseSet(Long signalNo, Long crossId) {
        MessageObject result = new MessageObject();
        result.setSignalNo(signalNo);
        result.setFrameId(255L);
        result.setDataType(4L);
        // 获取当前路口、信号机在数据库中的所有相位
        List<UtcPhase> listUtcPhase = utcPhaseMapper.selectUtcPhaseByCrossId(String.valueOf(crossId));
        List<PhaseInfoDto> phaseInfo = new ArrayList<>();
        for (UtcPhase utcPhase : listUtcPhase) {
            // 查询相位相关的阶段表的id
            List<ItcStagePhase> listStagePhase = itcStagePhaseMapper.selectItcStagePhaseListByPhaseId(utcPhase.getId());
            // 以此循环获取相关阶段表

        }

        return result;
    }

    /** 处理相位阶段数据，生成相应的数据包 */
    private MessageObject createPhaseGroupSet(Long signalNo, Long crossId) {
        MessageObject result = new MessageObject();

        return result;
    }

    /** 处理方案数据，生成相应的数据包 */
    private MessageObject createPlanSet(Long signalNo, Long crossId) {
        MessageObject result = new MessageObject();

        return result;
    }

    /** 处理日计划数据，生成相应的数据包 */
    private MessageObject createDayPlanSet(Long signalNo, Long crossId) {
        MessageObject result = new MessageObject();

        return result;
    }

    /** 处理调度表数据，生成相应的数据包 */
    private MessageObject createDispatchSet(Long signalNo, Long crossId) {
        MessageObject result = new MessageObject();

        return result;
    }


}
