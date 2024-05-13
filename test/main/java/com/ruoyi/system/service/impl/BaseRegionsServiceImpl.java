package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BaseRegionsMapper;
import com.ruoyi.system.domain.BaseRegions;
import com.ruoyi.system.service.IBaseRegionsService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class BaseRegionsServiceImpl implements IBaseRegionsService 
{
    @Autowired
    private BaseRegionsMapper baseRegionsMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public BaseRegions selectBaseRegionsByID(String ID)
    {
        return baseRegionsMapper.selectBaseRegionsByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param baseRegions 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<BaseRegions> selectBaseRegionsList(BaseRegions baseRegions)
    {
        return baseRegionsMapper.selectBaseRegionsList(baseRegions);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param baseRegions 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertBaseRegions(BaseRegions baseRegions)
    {
        return baseRegionsMapper.insertBaseRegions(baseRegions);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param baseRegions 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateBaseRegions(BaseRegions baseRegions)
    {
        baseRegions.setUpdateTime(DateUtils.getNowDate());
        return baseRegionsMapper.updateBaseRegions(baseRegions);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteBaseRegionsByIDs(String[] IDs)
    {
        return baseRegionsMapper.deleteBaseRegionsByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteBaseRegionsByID(String ID)
    {
        return baseRegionsMapper.deleteBaseRegionsByID(ID);
    }
}
