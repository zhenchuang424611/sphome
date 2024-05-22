package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.UtcPlan;

/**
 * 配时方案Service接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface IUtcPlanService
{
    /**
     * 查询配时方案
     *
     * @param ID 配时方案主键
     * @return 配时方案
     */
    public UtcPlan selectUtcPlanByID(Long ID);

    /**
     * 查询配时方案列表
     *
     * @param utcPlan 配时方案
     * @return 配时方案集合
     */
    public List<UtcPlan> selectUtcPlanList(UtcPlan utcPlan);

    /**
     * 根据路口id获取配时方案
     */
    public List<UtcPlan> selectUtcPlansByCrossId(Long crossId);

    /**
     * 新增配时方案
     *
     * @param utcPlan 配时方案
     * @return 结果
     */
    public int insertUtcPlan(UtcPlan utcPlan);

    /**
     * 修改配时方案
     *
     * @param utcPlan 配时方案
     * @return 结果
     */
    public int updateUtcPlan(UtcPlan utcPlan);

    /**
     * 批量删除配时方案
     *
     * @param IDs 需要删除的配时方案主键集合
     * @return 结果
     */
    public int deleteUtcPlanByIDs(Long[] IDs);

    /**
     * 删除配时方案信息
     *
     * @param ID 配时方案主键
     * @return 结果
     */
    public int deleteUtcPlanByID(Long ID);
}
