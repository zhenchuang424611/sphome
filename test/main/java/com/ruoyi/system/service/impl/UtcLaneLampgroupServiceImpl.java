package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.UtcLaneLampgroupMapper;
import com.ruoyi.system.domain.UtcLaneLampgroup;
import com.ruoyi.system.service.IUtcLaneLampgroupService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class UtcLaneLampgroupServiceImpl implements IUtcLaneLampgroupService 
{
    @Autowired
    private UtcLaneLampgroupMapper utcLaneLampgroupMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param lampId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public UtcLaneLampgroup selectUtcLaneLampgroupByLampId(Long lampId)
    {
        return utcLaneLampgroupMapper.selectUtcLaneLampgroupByLampId(lampId);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param utcLaneLampgroup 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<UtcLaneLampgroup> selectUtcLaneLampgroupList(UtcLaneLampgroup utcLaneLampgroup)
    {
        return utcLaneLampgroupMapper.selectUtcLaneLampgroupList(utcLaneLampgroup);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param utcLaneLampgroup 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertUtcLaneLampgroup(UtcLaneLampgroup utcLaneLampgroup)
    {
        return utcLaneLampgroupMapper.insertUtcLaneLampgroup(utcLaneLampgroup);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param utcLaneLampgroup 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateUtcLaneLampgroup(UtcLaneLampgroup utcLaneLampgroup)
    {
        return utcLaneLampgroupMapper.updateUtcLaneLampgroup(utcLaneLampgroup);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param lampIds 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUtcLaneLampgroupByLampIds(Long[] lampIds)
    {
        return utcLaneLampgroupMapper.deleteUtcLaneLampgroupByLampIds(lampIds);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param lampId 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUtcLaneLampgroupByLampId(Long lampId)
    {
        return utcLaneLampgroupMapper.deleteUtcLaneLampgroupByLampId(lampId);
    }
}
