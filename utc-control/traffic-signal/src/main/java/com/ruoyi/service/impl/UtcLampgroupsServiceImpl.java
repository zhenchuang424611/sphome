package com.ruoyi.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.UtcLampgroupsMapper;
import com.ruoyi.domain.UtcLampgroups;
import com.ruoyi.service.IUtcLampgroupsService;

/**
 * 信号灯组Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class UtcLampgroupsServiceImpl implements IUtcLampgroupsService
{
    @Autowired
    private UtcLampgroupsMapper utcLampgroupsMapper;

    /**
     * 查询信号灯组
     *
     * @param ID 信号灯组主键
     * @return 信号灯组
     */
    @Override
    public UtcLampgroups selectUtcLampgroupsByID(Long ID)
    {
        return utcLampgroupsMapper.selectUtcLampgroupsByID(ID);
    }

    /**
     * 查询信号灯组列表
     *
     * @param utcLampgroups 信号灯组
     * @return 信号灯组
     */
    @Override
    public List<UtcLampgroups> selectUtcLampgroupsList(UtcLampgroups utcLampgroups)
    {
        return utcLampgroupsMapper.selectUtcLampgroupsList(utcLampgroups);
    }

    /**
     * 根据分支id查询灯组列表
     */
    @Override
    public List<UtcLampgroups> selectUtcLampgroupsListByBranchId(Long branchId) {
        return utcLampgroupsMapper.selectUtcLampgroupsListByBranchId(branchId);
    }

    /**
     * 新增信号灯组
     *
     * @param utcLampgroups 信号灯组
     * @return 结果
     */
    @Override
    public int insertUtcLampgroups(UtcLampgroups utcLampgroups)
    {
        return utcLampgroupsMapper.insertUtcLampgroups(utcLampgroups);
    }

    /**
     * 修改信号灯组
     *
     * @param utcLampgroups 信号灯组
     * @return 结果
     */
    @Override
    public int updateUtcLampgroups(UtcLampgroups utcLampgroups)
    {
        utcLampgroups.setUpdateTime(DateUtils.getNowDate());
        return utcLampgroupsMapper.updateUtcLampgroups(utcLampgroups);
    }

    /**
     * 批量删除信号灯组
     *
     * @param IDs 需要删除的信号灯组主键
     * @return 结果
     */
    @Override
    public int deleteUtcLampgroupsByIDs(Long[] IDs)
    {
        return utcLampgroupsMapper.deleteUtcLampgroupsByIDs(IDs);
    }

    /**
     * 删除信号灯组信息
     *
     * @param ID 信号灯组主键
     * @return 结果
     */
    @Override
    public int deleteUtcLampgroupsByID(Long ID)
    {
        return utcLampgroupsMapper.deleteUtcLampgroupsByID(ID);
    }
}
