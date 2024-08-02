package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.UtcLampgroups;

/**
 * 相位灯组Service接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface IUtcLampgroupsService
{
    /**
     * 查询相位灯组
     *
     * @param ID 相位灯组主键
     * @return 相位灯组
     */
    public UtcLampgroups selectUtcLampgroupsByID(Long ID);

    /**
     * 查询相位灯组列表
     *
     * @param utcLampgroups 相位灯组
     * @return 相位灯组集合
     */
    public List<UtcLampgroups> selectUtcLampgroupsList(UtcLampgroups utcLampgroups);

    /**
     * 根据分支id查询灯组列表
     */
    public List<UtcLampgroups> selectUtcLampgroupsListByBranchId(Long branchId);

    /**
     * 新增相位灯组
     *
     * @param utcLampgroups 相位灯组
     * @return 结果
     */
    public int insertUtcLampgroups(UtcLampgroups utcLampgroups);

    /**
     * 修改相位灯组
     *
     * @param utcLampgroups 相位灯组
     * @return 结果
     */
    public int updateUtcLampgroups(UtcLampgroups utcLampgroups);

    /**
     * 批量删除相位灯组
     *
     * @param IDs 需要删除的相位灯组主键集合
     * @return 结果
     */
    public int deleteUtcLampgroupsByIDs(Long[] IDs);

    /**
     * 根据分支id删除灯组
     */
    public int deleteLampgroupsByBranchId(Long branchId);

    /**
     * 删除相位灯组信息
     *
     * @param ID 相位灯组主键
     * @return 结果
     */
    public int deleteUtcLampgroupsByID(Long ID);
}
