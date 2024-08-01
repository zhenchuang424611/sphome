package com.ruoyi.service;

import com.ruoyi.domain.UtcStageScheme;

import java.util.List;

/**
 * 阶段方案配时Service接口
 *
 * @author ruoyi
 * @date 2024-05-14
 */
public interface IUtcStageSchemeService
{
    /**
     * 查询阶段方案配时
     *
     * @param stageSchemeId 阶段方案配时主键
     * @return 阶段方案配时
     */
    public List<UtcStageScheme> selectUtcStageSchemeByStageSchemeId(Long stageSchemeId);

    /**
     * 查询阶段方案配时列表
     *
     * @param utcStageScheme 阶段方案配时
     * @return 阶段方案配时集合
     */
    public List<UtcStageScheme> selectUtcStageSchemeList(UtcStageScheme utcStageScheme);

    /**
     * 根据阶段id获取阶段方案配时列表
     */
    public List<UtcStageScheme> selectUtcStageSchemesByStageId(Long stageId);

    /**
     * 根据路口id，在utcPlan表获取配时方案后，基于方案的id
     * 寻找utcStageScheme表中的StageSchemeId，获取所有数据
     */
    public List<UtcStageScheme> selectUtcStageSchemesByCrossId(Long crossId);

    /**
     * 检测阶段是否包含于方案
     */
    public boolean checkSchemeExistStage(Long stageId);

    /**
     * 新增阶段方案配时
     *
     * @param utcStageScheme 阶段方案配时
     * @return 结果
     */
    public int insertUtcStageScheme(UtcStageScheme utcStageScheme);

    /**
     * 修改阶段方案配时
     *
     * @param utcStageScheme 阶段方案配时
     * @return 结果
     */
    public int updateUtcStageScheme(UtcStageScheme utcStageScheme);

    /**
     * 批量删除阶段方案配时
     *
     * @param stageSchemeIds 需要删除的阶段方案配时主键集合
     * @return 结果
     */
    public int deleteUtcStageSchemeByStageSchemeIds(Long[] stageSchemeIds);

    /**
     * 删除阶段方案配时信息
     *
     * @param stageSchemeId 阶段方案配时主键
     * @return 结果
     */
    public int deleteUtcStageSchemeByStageSchemeId(Long stageSchemeId);

    /**
     * 根据阶段配时方案id和阶段id删除阶段方案配时数据
     */
    public int deleteUtcStageSchemeByStageSchemeIdAndStageId(Long stageSchemeId,Long stageId);
}
