package com.ruoyi.service;

import java.util.List;

import com.ruoyi.common.core.domain.TreeSelect;
import com.ruoyi.domain.EmsTsControlers;

/**
 * 信号机信息Service接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface IEmsTsControlersService
{
    /**
     * 查询信号机信息
     *
     * @param ID 信号机信息主键
     * @return 信号机信息
     */
    public EmsTsControlers selectEmsTsControlersByID(Long ID);

    /**
     * 查询信号机信息列表
     *
     * @param emsTsControlers 信号机信息
     * @return 信号机信息集合
     */
    public List<EmsTsControlers> selectEmsTsControlersList(EmsTsControlers emsTsControlers);

    /**
     * 构建部门-信号机信息
     */
    public List<TreeSelect> selectEmsTsControllerTreeList(EmsTsControlers emsTsControlers, List<TreeSelect> areasTree);

    /** 单独获取录入人和施工单位信息 */
    public List<EmsTsControlers> getEnterByAndConstructUnit(EmsTsControlers emsTsControlers);

    /**
     * 根据IP查询信号机
     */
    public EmsTsControlers selectEmsTsControlersByIp(String signalIp);

    /**
     * 新增信号机信息
     *
     * @param emsTsControlers 信号机信息
     * @return 结果
     */
    public int insertEmsTsControlers(EmsTsControlers emsTsControlers);

    /**
     * 修改信号机信息
     *
     * @param emsTsControlers 信号机信息
     * @return 结果
     */
    public int updateEmsTsControlers(EmsTsControlers emsTsControlers);

    /**
     * 批量删除信号机信息
     *
     * @param IDs 需要删除的信号机信息主键集合
     * @return 结果
     */
    public int deleteEmsTsControlersByIDs(Long[] IDs);

    /**
     * 删除信号机信息信息
     *
     * @param ID 信号机信息主键
     * @return 结果
     */
    public int deleteEmsTsControlersByID(Long ID);
}
