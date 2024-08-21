package com.ruoyi.mapper;

import java.util.List;
import com.ruoyi.domain.GreenwaveInfo;

/**
 * 绿波线路Mapper接口
 *
 * @author ruoyi
 * @date 2024-08-21
 */
public interface GreenwaveInfoMapper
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
     * 删除绿波线路
     *
     * @param ID 绿波线路主键
     * @return 结果
     */
    public int deleteGreenwaveInfoByID(Long ID);

    /**
     * 批量删除绿波线路
     *
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGreenwaveInfoByIDs(Long[] IDs);
}
