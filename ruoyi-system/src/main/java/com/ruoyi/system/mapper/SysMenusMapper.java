package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.common.core.domain.entity.SysMenus;
import io.lettuce.core.dynamic.annotation.Param;

/**
 * 【请填写功能名称】Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-07
 */
public interface SysMenusMapper
{
    /**
     * 查询【请填写功能名称】
     *
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public SysMenus selectSysMenusByID(Long ID);

    /**
     * 根据用户获取权限
     *
     * @return 权限列表
     */
    public List<String> selectSysMenusPerms();

    /**
     * 根据用户获取菜单
     *
     * @param menu 菜单信息
     * @return 菜单列表
     */
    public List<SysMenus> selectSysMenusListByUserId(SysMenus menu);

    /**
     * 根据角色ID查询权限
     *
     * @param roleId 角色ID
     * @return 权限列表
     */
    public List<String> selectSysMenusPermsByRoleId(Long roleId);

    /**
     * 根据用户ID查询权限
     *
     * @param userId 用户ID
     * @return 权限列表
     */
    public List<String> selectSysMenusPermsByUserId(Long userId);

    /**
     * 根据用户ID查询菜单
     *
     * @return 菜单列表
     */
    public List<SysMenus> selectSysMenusTreeAll();

    /**
     * 根据用户ID查询菜单
     *
     * @param userId 用户ID
     * @return 菜单列表
     */
    public List<SysMenus> selectSysMenusTreeByUserId(Long userId);

    /**
     * 根据角色ID查询菜单树信息
     *
     * @param roleId 角色ID
     * @param menuCheckStrictly 菜单树选择项是否关联显示
     * @return 选中菜单列表
     */
    public List<Long> selectSysMenusListByRoleId(@Param("roleId") Long roleId);

    /**
     * 根据菜单ID查询信息
     *
     * @param menuId 菜单ID
     * @return 菜单信息
     */
    public SysMenus selectSysMenusById(Long menuId);

    /**
     * 是否存在菜单子节点
     *
     * @param menuId 菜单ID
     * @return 结果
     */
    public int hasChildByMenuId(Long menuId);

    /**
     * 校验菜单名称是否唯一
     *
     * @param menuName 菜单名称
     * @param parentId 父菜单ID
     * @return 结果
     */
    public SysMenus checkSysMenusNameUnique(@Param("menuName") String menuName, @Param("parentId") Long parentId);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param sysMenus 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SysMenus> selectSysMenusList(SysMenus sysMenus);

    /**
     * 新增【请填写功能名称】
     *
     * @param sysMenus 【请填写功能名称】
     * @return 结果
     */
    public int insertSysMenus(SysMenus sysMenus);

    /**
     * 修改【请填写功能名称】
     *
     * @param sysMenus 【请填写功能名称】
     * @return 结果
     */
    public int updateSysMenus(SysMenus sysMenus);

    /**
     * 删除【请填写功能名称】
     *
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSysMenusByID(Long ID);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysMenusByIDs(Long[] IDs);
}
