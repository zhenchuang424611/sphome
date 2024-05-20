package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.ItcStagePhase;

/**
 * 【请填写功能名称】Service接口
 *
 * @author ruoyi
 * @date 2024-05-15
 */
public interface IItcStagePhaseService
{
    /**
     * 查询【请填写功能名称】
     *
     * @param stageId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public ItcStagePhase selectItcStagePhaseByStageId(Long stageId);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param itcStagePhase 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<ItcStagePhase> selectItcStagePhaseList(ItcStagePhase itcStagePhase);

    /**
     * 根据路口id获取相位阶段信息
     *
     * @param crossId 路口id
     * @return 相位阶段信息
     */
    public List<ItcStagePhase> selectItcStagePhaseListByCrossId(String crossId);

    /**
     * 新增【请填写功能名称】
     *
     * @param itcStagePhase 【请填写功能名称】
     * @return 结果
     */
    public int insertItcStagePhase(ItcStagePhase itcStagePhase);

    /**
     * 修改【请填写功能名称】
     *
     * @param itcStagePhase 【请填写功能名称】
     * @return 结果
     */
    public int updateItcStagePhase(ItcStagePhase itcStagePhase);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param stageIds 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteItcStagePhaseByStageIds(Long[] stageIds);

    /**
     * 删除【请填写功能名称】信息
     *
     * @param stageId 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteItcStagePhaseByStageId(Long stageId);

    /**
     * 根据stageId和phaseId删除
     *
     * @param stageId 阶段id
     * @param phaseId 相位id
     * @return 结果
     */
    public int deleteItcStagePhaseByStageIdAndPhaseId(Long stageId, Long phaseId);
}
