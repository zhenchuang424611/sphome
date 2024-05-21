package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.BasePedestrians;

/**
 * 人行道Service接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface IBasePedestriansService
{
    /**
     * 查询人行道
     *
     * @param ID 人行道主键
     * @return 人行道
     */
    public BasePedestrians selectBasePedestriansByID(Long ID);

    /**
     * 查询人行道列表
     *
     * @param basePedestrians 人行道
     * @return 人行道集合
     */
    public List<BasePedestrians> selectBasePedestriansList(BasePedestrians basePedestrians);

    /**
     * 新增人行道
     *
     * @param basePedestrians 人行道
     * @return 结果
     */
    public int insertBasePedestrians(BasePedestrians basePedestrians);

    /**
     * 修改人行道
     *
     * @param basePedestrians 人行道
     * @return 结果
     */
    public int updateBasePedestrians(BasePedestrians basePedestrians);

    /**
     * 批量删除人行道
     *
     * @param IDs 需要删除的人行道主键集合
     * @return 结果
     */
    public int deleteBasePedestriansByIDs(Long[] IDs);

    /**
     * 删除人行道信息
     *
     * @param ID 人行道主键
     * @return 结果
     */
    public int deleteBasePedestriansByID(Long ID);
}
