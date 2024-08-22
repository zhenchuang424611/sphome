package com.ruoyi.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.domain.GreenwaveInfo;

/**
 * 绿波线路Service接口
 *
 * @author ruoyi
 * @date 2024-08-21
 */
public interface IGreenwaveInfoService
{
    /**
     * 查询绿波线路
     *
     * @param ID 绿波线路主键
     * @return 绿波线路
     */
    public GreenwaveInfo selectGreenwaveInfoByID(Long ID);

    /**
     * 查询绿波线路列表
     *
     * @param greenwaveInfo 绿波线路
     * @return 绿波线路集合
     */
    public List<GreenwaveInfo> selectGreenwaveInfoList(GreenwaveInfo greenwaveInfo);

    /**
     * 查询绿波线路详细信息
     */
    public List<GreenwaveInfo> selectAllGreenWave(GreenwaveInfo greenwaveInfo);

    /**
     * 新增绿波线路
     *
     * @param greenwaveInfo 绿波线路
     * @return 结果
     */
    public int insertGreenwaveInfo(GreenwaveInfo greenwaveInfo);

    /**
     * 修改绿波线路
     *
     * @param greenwaveInfo 绿波线路
     * @return 结果
     */
    public int updateGreenwaveInfo(GreenwaveInfo greenwaveInfo);

    /**
     * 批量删除绿波线路
     *
     * @param IDs 需要删除的绿波线路主键集合
     * @return 结果
     */
    public int deleteGreenwaveInfoByIDs(Long[] IDs);

    /**
     * 删除绿波线路信息
     *
     * @param ID 绿波线路主键
     * @return 结果
     */
    public int deleteGreenwaveInfoByID(Long ID);
}
