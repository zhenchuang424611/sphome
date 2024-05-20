package com.ruoyi.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.domain.ItcStagePhase;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.security.core.parameters.P;

/**
 * 【请填写功能名称】Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-15
 */
public interface ItcStagePhaseMapper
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
     * 新增【请填写功能名称】
     *
     * @param itcStagePhase 【请填写功能名称】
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
     * 修改【请填写功能名称】
     *
     * @param itcStagePhase 【请填写功能名称】
     * @return 结果
     */
    public int updateItcStagePhase(ItcStagePhase itcStagePhase);

    /**
     * 删除【请填写功能名称】
     *
     * @param stageId 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteItcStagePhaseByStageId(Long stageId);

    /**
     * 批量删除【请填写功能名称】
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
