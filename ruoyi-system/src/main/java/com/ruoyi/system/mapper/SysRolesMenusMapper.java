package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.SysRolesMenus;

/**
 * 【请填写功能名称】Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-13
 */
public interface SysRolesMenusMapper
{
    /**
     * 查询【请填写功能名称】
     *
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public SysRolesMenus selectSysRolesMenusByID(Long ID);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param sysRolesMenus 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SysRolesMenus> selectSysRolesMenusList(SysRolesMenus sysRolesMenus);

    /**
     * 查询菜单使用数量
     *
     * @param menuId 菜单ID
     * @return 结果
     */
    public int checkMenuExistRole(Long menuId);

    /**
     * 批量新增角色菜单信息
     *
     * @param roleMenuList 角色菜单列表
     * @return 结果
     */
    public int batchRoleMenu(List<SysRolesMenus> roleMenuList);

    /**
     * 新增【请填写功能名称】
     *
     * @param sysRolesMenus 【请填写功能名称】
     * @return 结果
     */
    public int insertSysRolesMenus(SysRolesMenus sysRolesMenus);

    /**
     * 修改【请填写功能名称】
     *
     * @param sysRolesMenus 【请填写功能名称】
     * @return 结果
     */
    public int updateSysRolesMenus(SysRolesMenus sysRolesMenus);

    /**
     * 删除【请填写功能名称】
     *
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSysRolesMenusByID(Long ID);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysRolesMenusByIDs(Long[] IDs);
}
