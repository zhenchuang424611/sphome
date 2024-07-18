package com.ruoyi.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.domain.ItcStagePhase;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.security.core.parameters.P;

/**
 * 阶段相位Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-15
 */
public interface ItcStagePhaseMapper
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
     * 根据phaseId查数据
     */
    public List<ItcStagePhase> selectItcStagePhaseListByPhaseId(Long phaseId);

    /**
     * 查询相位是否存在于阶段
     */
    public int checkStageExistPhase(Long phaseId);

    /**
     * 新增阶段相位
     *
     * @param itcStagePhase 阶段相位
     * @return 结果
     */
    public int insertItcStagePhase(ItcStagePhase itcStagePhase);

    /**
     * 根据路口id获取相位阶段信息
     *
     * @param crossId 路口id
     * @return 相位阶段信息
     */
    public List<ItcStagePhase> selectItcStagePhaseListByCrossId(String crossId);

    /**
     * 修改阶段相位
     *
     * @param itcStagePhase 阶段相位
     * @return 结果
     */
    public int updateItcStagePhase(ItcStagePhase itcStagePhase);

    /**
     * 删除阶段相位
     *
     * @param stageId 阶段相位主键
     * @return 结果
     */
    public int deleteItcStagePhaseByStageId(Long stageId);

    /**
     * 批量删除阶段相位
     *
     * @param stageIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteItcStagePhaseByStageIds(Long[] stageIds);

    /**
     * 根据stageId和phaseId删除相位阶段信息
     *
     * @param
     * @return 结果
     */
    public int deleteItcStagePhaseByStageIdAndPhaseId(@Param("params")Map<String,Long> params);
}
