package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SysGroupsMapper;
import com.ruoyi.system.domain.SysGroups;
import com.ruoyi.system.service.ISysGroupsService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class SysGroupsServiceImpl implements ISysGroupsService 
{
    @Autowired
    private SysGroupsMapper sysGroupsMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public SysGroups selectSysGroupsByID(Long ID)
    {
        return sysGroupsMapper.selectSysGroupsByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param sysGroups 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<SysGroups> selectSysGroupsList(SysGroups sysGroups)
    {
        return sysGroupsMapper.selectSysGroupsList(sysGroups);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param sysGroups 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertSysGroups(SysGroups sysGroups)
    {
        return sysGroupsMapper.insertSysGroups(sysGroups);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param sysGroups 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateSysGroups(SysGroups sysGroups)
    {
        return sysGroupsMapper.updateSysGroups(sysGroups);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSysGroupsByIDs(Long[] IDs)
    {
        return sysGroupsMapper.deleteSysGroupsByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSysGroupsByID(Long ID)
    {
        return sysGroupsMapper.deleteSysGroupsByID(ID);
    }
}
