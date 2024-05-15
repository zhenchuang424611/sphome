package com.ruoyi.mapper;

import java.util.List;
import com.ruoyi.domain.UtcPhase;

/**
 * 【请填写功能名称】Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-15
 */
public interface UtcPhaseMapper
{
    /**
     * 查询【请填写功能名称】
     *
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public UtcPhase selectUtcPhaseByID(Long ID);

    /**
     * 根据路口id获取相位信息
     *
     * @param crossId 路口id
     * @return 相位信息列表
     */
    public List<UtcPhase> selectUtcPhaseByCrossId(String crossId);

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
     * 删除【请填写功能名称】
     *
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteUtcPhaseByID(Long ID);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUtcPhaseByIDs(Long[] IDs);
}
