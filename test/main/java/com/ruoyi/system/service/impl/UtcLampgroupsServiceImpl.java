package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.UtcLampgroupsMapper;
import com.ruoyi.system.domain.UtcLampgroups;
import com.ruoyi.system.service.IUtcLampgroupsService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class UtcLampgroupsServiceImpl implements IUtcLampgroupsService 
{
    @Autowired
    private UtcLampgroupsMapper utcLampgroupsMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public UtcLampgroups selectUtcLampgroupsByID(Long ID)
    {
        return utcLampgroupsMapper.selectUtcLampgroupsByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param utcLampgroups 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<UtcLampgroups> selectUtcLampgroupsList(UtcLampgroups utcLampgroups)
    {
        return utcLampgroupsMapper.selectUtcLampgroupsList(utcLampgroups);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param utcLampgroups 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertUtcLampgroups(UtcLampgroups utcLampgroups)
    {
        return utcLampgroupsMapper.insertUtcLampgroups(utcLampgroups);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param utcLampgroups 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateUtcLampgroups(UtcLampgroups utcLampgroups)
    {
        utcLampgroups.setUpdateTime(DateUtils.getNowDate());
        return utcLampgroupsMapper.updateUtcLampgroups(utcLampgroups);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUtcLampgroupsByIDs(Long[] IDs)
    {
        return utcLampgroupsMapper.deleteUtcLampgroupsByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUtcLampgroupsByID(Long ID)
    {
        return utcLampgroupsMapper.deleteUtcLampgroupsByID(ID);
    }
}
