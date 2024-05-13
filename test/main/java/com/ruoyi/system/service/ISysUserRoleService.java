package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.SysUserRole;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface ISysUserRoleService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param userId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public SysUserRole selectSysUserRoleByUserId(Long userId);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param sysUserRole 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SysUserRole> selectSysUserRoleList(SysUserRole sysUserRole);

    /**
     * 新增【请填写功能名称】
     * 
     * @param sysUserRole 【请填写功能名称】
     * @return 结果
     */
    public int insertSysUserRole(SysUserRole sysUserRole);

    /**
     * 修改【请填写功能名称】
     * 
     * @param sysUserRole 【请填写功能名称】
     * @return 结果
     */
    public int updateSysUserRole(SysUserRole sysUserRole);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param userIds 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteSysUserRoleByUserIds(Long[] userIds);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param userId 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSysUserRoleByUserId(Long userId);
}
