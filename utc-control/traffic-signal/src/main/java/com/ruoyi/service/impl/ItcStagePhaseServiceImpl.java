package com.ruoyi.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.ItcStagePhaseMapper;
import com.ruoyi.domain.ItcStagePhase;
import com.ruoyi.service.IItcStagePhaseService;

/**
 * 阶段相位Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-15
 */
@Service
public class ItcStagePhaseServiceImpl implements IItcStagePhaseService
{
    @Autowired
    private ItcStagePhaseMapper itcStagePhaseMapper;

    /**
     * 查询阶段相位
     *
     * @param stageId 阶段相位主键
     * @return 阶段相位
     */
    @Override
    public ItcStagePhase selectItcStagePhaseByStageId(Long stageId)
    {
        return itcStagePhaseMapper.selectItcStagePhaseByStageId(stageId);
    }

    /**
     * 根据路口id获取相位阶段信息
     *
     * @param crossId 路口id
     * @return 相位阶段信息
     */
    @Override
    public List<ItcStagePhase> selectItcStagePhaseListByCrossId(String crossId){
        return itcStagePhaseMapper.selectItcStagePhaseListByCrossId(crossId);
    }

    /**
     * 查询阶段相位列表
     *
     * @param itcStagePhase 阶段相位
     * @return 阶段相位
     */
    @Override
    public List<ItcStagePhase> selectItcStagePhaseList(ItcStagePhase itcStagePhase)
    {
        return itcStagePhaseMapper.selectItcStagePhaseList(itcStagePhase);
    }

    /**
     * 查询相位是否存在于阶段
     */
    @Override
    public boolean checkStageExistPhase(Long phaseId) {
        int result = itcStagePhaseMapper.checkStageExistPhase(phaseId);
        return result > 0;
    }

    /**
     * 新增阶段相位
     *
     * @param itcStagePhase 阶段相位
     * @return 结果
     */
    @Override
    public int insertItcStagePhase(ItcStagePhase itcStagePhase)
    {
        return itcStagePhaseMapper.insertItcStagePhase(itcStagePhase);
    }

    /**
     * 修改阶段相位
     *
     * @param itcStagePhase 阶段相位
     * @return 结果
     */
    @Override
    public int updateItcStagePhase(ItcStagePhase itcStagePhase)
    {
        return itcStagePhaseMapper.updateItcStagePhase(itcStagePhase);
    }

    /**
     * 批量删除阶段相位
     *
     * @param stageIds 需要删除的阶段相位主键
     * @return 结果
     */
    @Override
    public int deleteItcStagePhaseByStageIds(Long[] stageIds)
    {
        return itcStagePhaseMapper.deleteItcStagePhaseByStageIds(stageIds);
    }

    /**
     * 删除阶段相位信息
     *
     * @param stageId 阶段相位主键
     * @return 结果
     */
    @Override
    public int deleteItcStagePhaseByStageId(Long stageId)
    {
        return itcStagePhaseMapper.deleteItcStagePhaseByStageId(stageId);
    }

    /**
     * 根据stageId和phaseId删除
     *
     * @param stageId 阶段id
     * @param phaseId 相位id
     * @return 结果
     */
    @Override
    public int deleteItcStagePhaseByStageIdAndPhaseId(Long stageId, Long phaseId){
        Map<String, Long> params = new HashMap<>();
        params.put("stageId",stageId);
        params.put("phaseId",phaseId);
        return itcStagePhaseMapper.deleteItcStagePhaseByStageIdAndPhaseId(params);
    }

}
