package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.UtcPlanScheme;

/**
 * 日计划与方案关系Service接口
 *
 * @author ruoyi
 * @date 2024-05-28
 */
public interface IUtcPlanSchemeService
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
     * 检测方案是否存在于日计划中
     */
    public boolean checkPlanExistScheme(Long schemeId);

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
     * 批量删除日计划与方案关系
     *
     * @param crossIds 需要删除的日计划与方案关系主键集合
     * @return 结果
     */
    public int deleteUtcPlanSchemeByCrossIds(Long[] crossIds);

    /**
     * 通过planId和schemeId删除数据
     *
     * @param planId 日计划id
     * @param schemeId 方案id
     */
    public int deleteByPlanIdAndSchemeIdAndTime(Long planId, Long schemeId, String startTime);

    /**
     * 删除日计划与方案关系信息
     *
     * @param crossId 日计划与方案关系主键
     * @return 结果
     */
    public int deleteUtcPlanSchemeByCrossId(Long crossId);

    /**
     * 根据id删除
     */
    public int deleteUtcPlanSchemeById(Long id);
}
