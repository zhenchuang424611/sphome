package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.SysUserGroup;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface ISysUserGroupService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param userId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public SysUserGroup selectSysUserGroupByUserId(Long userId);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param sysUserGroup 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SysUserGroup> selectSysUserGroupList(SysUserGroup sysUserGroup);

    /**
     * 新增【请填写功能名称】
     * 
     * @param sysUserGroup 【请填写功能名称】
     * @return 结果
     */
    public int insertSysUserGroup(SysUserGroup sysUserGroup);

    /**
     * 修改【请填写功能名称】
     * 
     * @param sysUserGroup 【请填写功能名称】
     * @return 结果
     */
    public int updateSysUserGroup(SysUserGroup sysUserGroup);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param userIds 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteSysUserGroupByUserIds(Long[] userIds);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param userId 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSysUserGroupByUserId(Long userId);
}
