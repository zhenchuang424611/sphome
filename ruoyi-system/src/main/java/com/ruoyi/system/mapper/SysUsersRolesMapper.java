package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.SysUsersRoles;
import java.util.List;


/**
 * 【请填写功能名称】Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-07
 */
public interface SysUsersRolesMapper
{
    /**
     * 查询【请填写功能名称】
     *
     * @param userId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public SysUsersRoles selectSysUsersRolesByUserId(Long userId);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param sysUsersRoles 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SysUsersRoles> selectSysUsersRolesList(SysUsersRoles sysUsersRoles);

    /**
     * 新增【请填写功能名称】
     *
     * @param sysUsersRoles 【请填写功能名称】
     * @return 结果
     */
    public int insertSysUsersRoles(SysUsersRoles sysUsersRoles);

    /**
     * 修改【请填写功能名称】
     *
     * @param sysUsersRoles 【请填写功能名称】
     * @return 结果
     */
    public int updateSysUsersRoles(SysUsersRoles sysUsersRoles);

    /**
     * 删除【请填写功能名称】
     *
     * @param userId 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSysUsersRolesByUserId(Long userId);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param userIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysUsersRolesByUserIds(Long[] userIds);

    /** 通过角色ID查询角色使用数量 */
    public int countUsersRolesByRoleId(Long roleId);
}
