package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.common.core.domain.entity.SysRoles;

/**
 * 【请填写功能名称】Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-07
 */
public interface SysRolesMapper
{
    /**
     * 查询【请填写功能名称】
     *
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public SysRoles selectSysRolesByID(Long ID);

    /** 根据用户ID查询角色 */
    public List<SysRoles> selectSysRolesByUserName(String userName);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param sysRoles 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SysRoles> selectSysRolesList(SysRoles sysRoles);

    /** 根据用户ID查询角色 */
    public List<SysRoles> selectSysRolesPermissionByUsersId(Long userId);

    /** 根据用户ID获取角色选择框列表 */
    public List<Long> selectSysRolesListByUserId(Long userId);

    /** 查询所有角色 */
    public List<SysRoles> selectSysRolesAll();

    /** 校验角色名称是否唯一 */
    public SysRoles checkSysRolesNameUnique(String roleName);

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
     * 删除【请填写功能名称】
     *
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSysRolesByID(Long ID);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysRolesByIDs(Long[] IDs);
}
