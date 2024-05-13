package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SysGroupRegionMapper;
import com.ruoyi.system.domain.SysGroupRegion;
import com.ruoyi.system.service.ISysGroupRegionService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class SysGroupRegionServiceImpl implements ISysGroupRegionService 
{
    @Autowired
    private SysGroupRegionMapper sysGroupRegionMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param regionId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public SysGroupRegion selectSysGroupRegionByRegionId(String regionId)
    {
        return sysGroupRegionMapper.selectSysGroupRegionByRegionId(regionId);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param sysGroupRegion 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<SysGroupRegion> selectSysGroupRegionList(SysGroupRegion sysGroupRegion)
    {
        return sysGroupRegionMapper.selectSysGroupRegionList(sysGroupRegion);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param sysGroupRegion 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertSysGroupRegion(SysGroupRegion sysGroupRegion)
    {
        return sysGroupRegionMapper.insertSysGroupRegion(sysGroupRegion);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param sysGroupRegion 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateSysGroupRegion(SysGroupRegion sysGroupRegion)
    {
        return sysGroupRegionMapper.updateSysGroupRegion(sysGroupRegion);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param regionIds 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSysGroupRegionByRegionIds(String[] regionIds)
    {
        return sysGroupRegionMapper.deleteSysGroupRegionByRegionIds(regionIds);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param regionId 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSysGroupRegionByRegionId(String regionId)
    {
        return sysGroupRegionMapper.deleteSysGroupRegionByRegionId(regionId);
    }
}
