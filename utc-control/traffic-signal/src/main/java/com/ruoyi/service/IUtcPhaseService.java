package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.UtcPhase;

/**
 * 相位Service接口
 *
 * @author ruoyi
 * @date 2024-05-15
 */
public interface IUtcPhaseService
{
    /**
     * 查询相位
     *
     * @param ID 相位主键
     * @return 相位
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
     * 查询相位列表
     *
     * @param utcPhase 相位
     * @return 相位集合
     */
    public List<UtcPhase> selectUtcPhaseList(UtcPhase utcPhase);

    /**
     * 新增相位
     *
     * @param utcPhase 相位
     * @return 结果
     */
    public int insertUtcPhase(UtcPhase utcPhase);

    /**
     * 修改相位
     *
     * @param utcPhase 相位
     * @return 结果
     */
    public int updateUtcPhase(UtcPhase utcPhase);

    /**
     * 批量删除相位
     *
     * @param IDs 需要删除的相位主键集合
     * @return 结果
     */
    public int deleteUtcPhaseByIDs(Long[] IDs);

    /**
     * 删除相位信息
     *
     * @param ID 相位主键
     * @return 结果
     */
    public int deleteUtcPhaseByID(Long ID);
}
