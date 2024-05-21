package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.EmsTsControlerTypes;

/**
 * 信号机类型编码Service接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface IEmsTsControlerTypesService
{
    /**
     * 查询信号机类型编码
     *
     * @param ID 信号机类型编码主键
     * @return 信号机类型编码
     */
    public EmsTsControlerTypes selectEmsTsControlerTypesByID(Long ID);

    /**
     * 查询信号机类型编码列表
     *
     * @param emsTsControlerTypes 信号机类型编码
     * @return 信号机类型编码集合
     */
    public List<EmsTsControlerTypes> selectEmsTsControlerTypesList(EmsTsControlerTypes emsTsControlerTypes);

    /**
     * 新增信号机类型编码
     *
     * @param emsTsControlerTypes 信号机类型编码
     * @return 结果
     */
    public int insertEmsTsControlerTypes(EmsTsControlerTypes emsTsControlerTypes);

    /**
     * 修改信号机类型编码
     *
     * @param emsTsControlerTypes 信号机类型编码
     * @return 结果
     */
    public int updateEmsTsControlerTypes(EmsTsControlerTypes emsTsControlerTypes);

    /**
     * 批量删除信号机类型编码
     *
     * @param IDs 需要删除的信号机类型编码主键集合
     * @return 结果
     */
    public int deleteEmsTsControlerTypesByIDs(Long[] IDs);

    /**
     * 删除信号机类型编码信息
     *
     * @param ID 信号机类型编码主键
     * @return 结果
     */
    public int deleteEmsTsControlerTypesByID(Long ID);
}
