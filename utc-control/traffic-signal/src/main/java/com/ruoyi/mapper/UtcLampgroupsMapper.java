package com.ruoyi.mapper;

import java.util.List;
import com.ruoyi.domain.UtcLampgroups;

/**
 * 信号灯组Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface UtcLampgroupsMapper
{
    /**
     * 查询信号灯组
     *
     * @param ID 信号灯组主键
     * @return 信号灯组
     */
    public UtcLampgroups selectUtcLampgroupsByID(Long ID);

    /**
     * 查询信号灯组列表
     *
     * @param utcLampgroups 信号灯组
     * @return 信号灯组集合
     */
    public List<UtcLampgroups> selectUtcLampgroupsList(UtcLampgroups utcLampgroups);

    /**
     * 根据分支id查询灯组列表
     */
    public List<UtcLampgroups> selectUtcLampgroupsListByBranchId(Long branchId);

    /**
     * 新增信号灯组
     *
     * @param utcLampgroups 信号灯组
     * @return 结果
     */
    public int insertUtcLampgroups(UtcLampgroups utcLampgroups);

    /**
     * 修改信号灯组
     *
     * @param utcLampgroups 信号灯组
     * @return 结果
     */
    public int updateUtcLampgroups(UtcLampgroups utcLampgroups);

    /**
     * 删除信号灯组
     *
     * @param ID 信号灯组主键
     * @return 结果
     */
    public int deleteUtcLampgroupsByID(Long ID);

    /**
     * 批量删除信号灯组
     *
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUtcLampgroupsByIDs(Long[] IDs);

    /**
     * 根据分支id删除灯组
     */
    public int deleteLampgroupsByBranchId(Long branchId);
}
