package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.UtcPhase;

/**
 * 【请填写功能名称】Service接口
 *
 * @author ruoyi
 * @date 2024-05-15
 */
public interface IUtcPhaseService
{
    /**
     * 查询【请填写功能名称】
     *
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public UtcPhase selectUtcPhaseByID(Long ID);

    /**
     * 根据路口id获取相位信息以及阶段相位信息
     *
     * @param crossId 路口id
     * @return 所有信息
     */
    public List<UtcPhase> selectUtcPhaseByCrossId(String  crossId);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param utcPhase 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<UtcPhase> selectUtcPhaseList(UtcPhase utcPhase);

    /**
     * 新增【请填写功能名称】
     *
     * @param utcPhase 【请填写功能名称】
     * @return 结果
     */
    public int insertUtcPhase(UtcPhase utcPhase);

    /**
     * 修改【请填写功能名称】
     *
     * @param utcPhase 【请填写功能名称】
     * @return 结果
     */
    public int updateUtcPhase(UtcPhase utcPhase);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param IDs 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteUtcPhaseByIDs(Long[] IDs);

    /**
     * 删除【请填写功能名称】信息
     *
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteUtcPhaseByID(Long ID);
}
