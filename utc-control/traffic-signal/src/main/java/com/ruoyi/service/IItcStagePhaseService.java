package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.ItcStagePhase;
import com.ruoyi.domain.UtcPhase;

/**
 * 阶段相位Service接口
 *
 * @author ruoyi
 * @date 2024-05-15
 */
public interface IItcStagePhaseService
{
    /**
     * 查询阶段相位
     *
     * @param stageId 阶段相位主键
     * @return 阶段相位
     */
    public List<ItcStagePhase> selectItcStagePhaseByStageId(Long stageId);

    /**
     * 查询阶段相位列表
     *
     * @param itcStagePhase 阶段相位
     * @return 阶段相位集合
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
     * 查询相位是否存在于阶段
     */
    public boolean checkStageExistPhase(Long phaseId);

    /**
     * 检测绿冲突
     */
    public boolean checkGreenConflict(Long phaseId, UtcPhase utcPhase);

    /**
     * 新增阶段相位
     *
     * @param itcStagePhase 阶段相位
     * @return 结果
     */
    public int insertItcStagePhase(ItcStagePhase itcStagePhase);

    /**
     * 修改阶段相位
     *
     * @param itcStagePhase 阶段相位
     * @return 结果
     */
    public int updateItcStagePhase(ItcStagePhase itcStagePhase);

    /**
     * 批量删除阶段相位
     *
     * @param stageIds 需要删除的阶段相位主键集合
     * @return 结果
     */
    public int deleteItcStagePhaseByStageIds(Long[] stageIds);

    /**
     * 删除阶段相位信息
     *
     * @param stageId 阶段相位主键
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
