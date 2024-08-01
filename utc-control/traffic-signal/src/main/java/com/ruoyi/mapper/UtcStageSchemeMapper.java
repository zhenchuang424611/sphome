package com.ruoyi.mapper;


import com.ruoyi.domain.UtcStageScheme;
import io.lettuce.core.dynamic.annotation.Param;

import java.util.List;
import java.util.Map;

/**
 * 阶段方案配时Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-14
 */
public interface UtcStageSchemeMapper
{
    /**
     * 查询阶段方案配时
     *
     * @param StageSchemeId 阶段方案配时主键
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
     * 基于一组StageSchemeId进行查询
     */
    public List<UtcStageScheme> selectUtcStageSchemesByStageSchemeIds(Long[] stageSchemeIds);

    /**
     * 检测阶段是否包含于方案
     */
    public int checkSchemeExistStage(Long stageId);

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
     * 删除阶段方案配时
     *
     * @param stageSchemeId 阶段方案配时主键
     * @return 结果
     */
    public int deleteUtcStageSchemeByStageSchemeId(Long stageSchemeId);

    /**
     * 批量删除阶段方案配时
     *
     * @param stageSchemeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUtcStageSchemeByStageSchemeIds(Long[] stageSchemeIds);

    /**
     * 根据阶段配时方案id和阶段id删除阶段方案配时数据
     */
    public int deleteUtcStageSchemeByStageSchemeIdAndStageId(@Param("params")Map<String, Long> params);
}
