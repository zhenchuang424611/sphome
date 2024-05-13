package com.ruoyi.system.service;

import java.util.List;
import java.util.Set;

import com.ruoyi.common.core.domain.entity.SysRoles;

/**
 * 【请填写功能名称】Service接口
 *
 * @author ruoyi
 * @date 2024-05-07
 */
public interface ISysRolesService
{
    /**
     * 查询【请填写功能名称】
     *
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public SysRoles selectSysRolesByID(Long ID);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param sysRoles 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SysRoles> selectSysRolesList(SysRoles sysRoles);

    /** 根据用户ID查询角色权限 */
    public Set<String> selectSysRolesPermissionByUsersId(Long userId);

    /** 查询所有角色 */
    public List<SysRoles> selectSysRolesAll();

    /** 校验角色名称是否唯一 */
    public boolean checkSysRolesNameUnique(SysRoles role);

    /** 校验角色是否允许操作 */
    public void checkSysRolesAllowed(SysRoles role);

    /** 校验角色是否有数据权限 */
    public void checkSysRolesDataScope(Long roleId);

    /** 通过角色ID查询角色使用数量 */
    public int countUsersRolesByRoleId(Long roleId);

    /** 修改数据权限信息 */
    public int authDataScope(SysRoles role);

    /** 根据用户ID获取角色选择框列表 */
    public List<Long> selectSysRolesListByUserId(Long userId);

    /**
     * 新增【请填写功能名称】
     *
     * @param sysRoles 【请填写功能名称】
     * @return 结果
     */
    public int insertSysRoles(SysRoles sysRoles);

    /**
     * 修改【请填写功能名称】
     *
     * @param sysRoles 【请填写功能名称】
     * @return 结果
     */
    public int updateSysRoles(SysRoles sysRoles);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param IDs 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteSysRolesByIDs(Long[] IDs);

    /**
     * 删除【请填写功能名称】信息
     *
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSysRolesByID(Long ID);
}
