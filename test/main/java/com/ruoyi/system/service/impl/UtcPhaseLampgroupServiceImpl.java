package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.UtcPhaseLampgroupMapper;
import com.ruoyi.system.domain.UtcPhaseLampgroup;
import com.ruoyi.system.service.IUtcPhaseLampgroupService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class UtcPhaseLampgroupServiceImpl implements IUtcPhaseLampgroupService 
{
    @Autowired
    private UtcPhaseLampgroupMapper utcPhaseLampgroupMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param lampgroupId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public UtcPhaseLampgroup selectUtcPhaseLampgroupByLampgroupId(Long lampgroupId)
    {
        return utcPhaseLampgroupMapper.selectUtcPhaseLampgroupByLampgroupId(lampgroupId);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param utcPhaseLampgroup 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<UtcPhaseLampgroup> selectUtcPhaseLampgroupList(UtcPhaseLampgroup utcPhaseLampgroup)
    {
        return utcPhaseLampgroupMapper.selectUtcPhaseLampgroupList(utcPhaseLampgroup);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param utcPhaseLampgroup 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertUtcPhaseLampgroup(UtcPhaseLampgroup utcPhaseLampgroup)
    {
        return utcPhaseLampgroupMapper.insertUtcPhaseLampgroup(utcPhaseLampgroup);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param utcPhaseLampgroup 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateUtcPhaseLampgroup(UtcPhaseLampgroup utcPhaseLampgroup)
    {
        return utcPhaseLampgroupMapper.updateUtcPhaseLampgroup(utcPhaseLampgroup);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param lampgroupIds 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUtcPhaseLampgroupByLampgroupIds(Long[] lampgroupIds)
    {
        return utcPhaseLampgroupMapper.deleteUtcPhaseLampgroupByLampgroupIds(lampgroupIds);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param lampgroupId 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUtcPhaseLampgroupByLampgroupId(Long lampgroupId)
    {
        return utcPhaseLampgroupMapper.deleteUtcPhaseLampgroupByLampgroupId(lampgroupId);
    }
}
