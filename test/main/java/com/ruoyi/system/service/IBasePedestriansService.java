package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.BasePedestrians;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface IBasePedestriansService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public BasePedestrians selectBasePedestriansByID(Long ID);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param basePedestrians 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<BasePedestrians> selectBasePedestriansList(BasePedestrians basePedestrians);

    /**
     * 新增【请填写功能名称】
     * 
     * @param basePedestrians 【请填写功能名称】
     * @return 结果
     */
    public int insertBasePedestrians(BasePedestrians basePedestrians);

    /**
     * 修改【请填写功能名称】
     * 
     * @param basePedestrians 【请填写功能名称】
     * @return 结果
     */
    public int updateBasePedestrians(BasePedestrians basePedestrians);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteBasePedestriansByIDs(Long[] IDs);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteBasePedestriansByID(Long ID);
}
