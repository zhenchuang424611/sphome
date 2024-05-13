package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SysUserGroupMapper;
import com.ruoyi.system.domain.SysUserGroup;
import com.ruoyi.system.service.ISysUserGroupService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class SysUserGroupServiceImpl implements ISysUserGroupService 
{
    @Autowired
    private SysUserGroupMapper sysUserGroupMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param userId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public SysUserGroup selectSysUserGroupByUserId(Long userId)
    {
        return sysUserGroupMapper.selectSysUserGroupByUserId(userId);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param sysUserGroup 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<SysUserGroup> selectSysUserGroupList(SysUserGroup sysUserGroup)
    {
        return sysUserGroupMapper.selectSysUserGroupList(sysUserGroup);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param sysUserGroup 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertSysUserGroup(SysUserGroup sysUserGroup)
    {
        return sysUserGroupMapper.insertSysUserGroup(sysUserGroup);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param sysUserGroup 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateSysUserGroup(SysUserGroup sysUserGroup)
    {
        return sysUserGroupMapper.updateSysUserGroup(sysUserGroup);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param userIds 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSysUserGroupByUserIds(Long[] userIds)
    {
        return sysUserGroupMapper.deleteSysUserGroupByUserIds(userIds);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param userId 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSysUserGroupByUserId(Long userId)
    {
        return sysUserGroupMapper.deleteSysUserGroupByUserId(userId);
    }
}
