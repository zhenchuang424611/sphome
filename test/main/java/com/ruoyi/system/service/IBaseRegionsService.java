package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.BaseRegions;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface IBaseRegionsService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public BaseRegions selectBaseRegionsByID(String ID);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param baseRegions 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<BaseRegions> selectBaseRegionsList(BaseRegions baseRegions);

    /**
     * 新增【请填写功能名称】
     * 
     * @param baseRegions 【请填写功能名称】
     * @return 结果
     */
    public int insertBaseRegions(BaseRegions baseRegions);

    /**
     * 修改【请填写功能名称】
     * 
     * @param baseRegions 【请填写功能名称】
     * @return 结果
     */
    public int updateBaseRegions(BaseRegions baseRegions);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteBaseRegionsByIDs(String[] IDs);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteBaseRegionsByID(String ID);
}
