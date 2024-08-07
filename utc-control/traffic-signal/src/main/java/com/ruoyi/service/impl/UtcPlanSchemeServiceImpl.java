package com.ruoyi.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ruoyi.domain.UtcPlan;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.UtcPlanSchemeMapper;
import com.ruoyi.domain.UtcPlanScheme;
import com.ruoyi.service.IUtcPlanSchemeService;

/**
 * 日计划与方案关系Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-28
 */
@Service
public class UtcPlanSchemeServiceImpl implements IUtcPlanSchemeService
{
    @Autowired
    private UtcPlanSchemeMapper utcPlanSchemeMapper;

    /**
     * 查询日计划与方案关系
     *
     * @param crossId 日计划与方案关系主键
     * @return 日计划与方案关系
     */
    @Override
    public List<UtcPlanScheme> selectUtcPlanSchemeByCrossId(Long crossId)
    {
        return utcPlanSchemeMapper.selectUtcPlanSchemeByCrossId(crossId);
    }

    /**
     * 查询日计划与方案关系列表
     *
     * @param utcPlanScheme 日计划与方案关系
     * @return 日计划与方案关系
     */
    @Override
    public List<UtcPlanScheme> selectUtcPlanSchemeList(UtcPlanScheme utcPlanScheme)
    {
        return utcPlanSchemeMapper.selectUtcPlanSchemeList(utcPlanScheme);
    }

    /**
     * 检测方案是否存在于日计划中
     */
    @Override
    public boolean checkPlanExistScheme(Long schemeId){
        int result = utcPlanSchemeMapper.checkPlanExistScheme(schemeId);
        return  result > 0;
    }

    /**
     * 新增日计划与方案关系
     *
     * @param utcPlanScheme 日计划与方案关系
     * @return 结果
     */
    @Override
    public int insertUtcPlanScheme(UtcPlanScheme utcPlanScheme)
    {
        return utcPlanSchemeMapper.insertUtcPlanScheme(utcPlanScheme);
    }

    /**
     * 修改日计划与方案关系
     *
     * @param utcPlanScheme 日计划与方案关系
     * @return 结果
     */
    @Override
    public int updateUtcPlanScheme(UtcPlanScheme utcPlanScheme)
    {
//        return utcPlanSchemeMapper.updateUtcPlanScheme(utcPlanScheme);
        return utcPlanSchemeMapper.updateUtcPlanSchemeById(utcPlanScheme);
    }

    /**
     * 批量删除日计划与方案关系
     *
     * @param crossIds 需要删除的日计划与方案关系主键
     * @return 结果
     */
    @Override
    public int deleteUtcPlanSchemeByCrossIds(Long[] crossIds)
    {
        return utcPlanSchemeMapper.deleteUtcPlanSchemeByCrossIds(crossIds);
    }

    /**
     * 通过planId和schemeId删除数据
     *
     * @param planId 日计划id
     * @param schemeId 方案id
     */
    @Override
    public int deleteByPlanIdAndSchemeIdAndTime(Long planId, Long schemeId, String startTime){
        Map<String, Object> params = new HashMap<>();
        params.put("planId", planId);
        params.put("schemeId", schemeId);
        params.put("startTime", startTime);
        return utcPlanSchemeMapper.deleteByPlanIdAndSchemeId(params);
    }

    /**
     * 删除日计划与方案关系信息
     *
     * @param crossId 日计划与方案关系主键
     * @return 结果
     */
    @Override
    public int deleteUtcPlanSchemeByCrossId(Long crossId)
    {
        return utcPlanSchemeMapper.deleteUtcPlanSchemeByCrossId(crossId);
    }

    /**
     * 根据id删除
     */
    @Override
    public int deleteUtcPlanSchemeById(Long id){
        return utcPlanSchemeMapper.deleteById(id);
    }

}
