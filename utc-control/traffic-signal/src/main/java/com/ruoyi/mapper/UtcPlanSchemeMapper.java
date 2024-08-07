package com.ruoyi.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.domain.UtcPlanScheme;
import io.lettuce.core.dynamic.annotation.Param;

/**
 * 日计划与方案关系Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-28
 */
public interface UtcPlanSchemeMapper
{
    /**
     * 查询日计划与方案关系
     *
     * @param crossId 日计划与方案关系主键
     * @return 日计划与方案关系
     */
    public List<UtcPlanScheme> selectUtcPlanSchemeByCrossId(Long crossId);

    /**
     * 查询日计划与方案关系列表
     *
     * @param utcPlanScheme 日计划与方案关系
     * @return 日计划与方案关系集合
     */
    public List<UtcPlanScheme> selectUtcPlanSchemeList(UtcPlanScheme utcPlanScheme);

    /**
     * 查询日计划、方案组合
     */
    public List<UtcPlanScheme> selectUtcPlanSchemeByCrossIdAndPlanId(@Param("params") Map<String, Long> params);

    /**
     * 检测方案是否存在于日计划中
     */
    public int checkPlanExistScheme(Long schemeId);

    /**
     * 新增日计划与方案关系
     *
     * @param utcPlanScheme 日计划与方案关系
     * @return 结果
     */
    public int insertUtcPlanScheme(UtcPlanScheme utcPlanScheme);

    /**
     * 修改日计划与方案关系
     *
     * @param utcPlanScheme 日计划与方案关系
     * @return 结果
     */
    public int updateUtcPlanScheme(UtcPlanScheme utcPlanScheme);

    /**
     * 修改日计划与方案关系
     */
    public int updateUtcPlanSchemeById(UtcPlanScheme utcPlanScheme);

    /**
     * 删除日计划与方案关系
     *
     * @param crossId 日计划与方案关系主键
     * @return 结果
     */
    public int deleteUtcPlanSchemeByCrossId(Long crossId);

    /**
     * 通过planId和schemeId删除数据
     * @param params
     * @return
     */
    public int deleteByPlanIdAndSchemeId(@Param("params") Map<String, Object> params);

    /**
     * 批量删除日计划与方案关系
     *
     * @param crossIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUtcPlanSchemeByCrossIds(Long[] crossIds);

    /**
     * 删除日计划与方案关系
     */
    public int deleteById(Long id);
}
