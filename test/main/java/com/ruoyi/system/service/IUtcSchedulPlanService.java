package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.UtcSchedulPlan;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface IUtcSchedulPlanService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public UtcSchedulPlan selectUtcSchedulPlanByID(Long ID);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param utcSchedulPlan 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<UtcSchedulPlan> selectUtcSchedulPlanList(UtcSchedulPlan utcSchedulPlan);

    /**
     * 新增【请填写功能名称】
     * 
     * @param utcSchedulPlan 【请填写功能名称】
     * @return 结果
     */
    public int insertUtcSchedulPlan(UtcSchedulPlan utcSchedulPlan);

    /**
     * 修改【请填写功能名称】
     * 
     * @param utcSchedulPlan 【请填写功能名称】
     * @return 结果
     */
    public int updateUtcSchedulPlan(UtcSchedulPlan utcSchedulPlan);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteUtcSchedulPlanByIDs(Long[] IDs);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteUtcSchedulPlanByID(Long ID);
}
