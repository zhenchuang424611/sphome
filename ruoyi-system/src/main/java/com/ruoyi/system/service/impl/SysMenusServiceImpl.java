package com.ruoyi.system.service.impl;

import java.util.List;
import java.util.Set;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.entity.SysUsers;
import com.ruoyi.system.mapper.SysRolesMapper;
import com.ruoyi.system.mapper.SysRolesMenusMapper;
import com.ruoyi.system.service.ISysRolesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SysMenusMapper;
import com.ruoyi.common.core.domain.entity.SysMenus;
import com.ruoyi.system.service.ISysMenusService;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class SysMenusServiceImpl implements ISysMenusService
{
    @Autowired
    private SysMenusMapper sysMenusMapper;

    @Autowired
    private SysRolesMapper sysRolesMapper;

    @Autowired
    private SysRolesMenusMapper roleMenuMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public SysMenus selectSysMenusByID(Long ID)
    {
        return sysMenusMapper.selectSysMenusByID(ID);
    }

    /**
     * 根据用户查询系统菜单列表
     *
     * @param userId 用户ID
     * @return 菜单列表
     */
    @Override
    public List<SysMenus> selectSysMenusList(Long userId){
        return selectSysMenusList(new SysMenus(), userId);
    }

    /**
     * 根据用户查询系统菜单列表
     *
     * @param menu 菜单信息
     * @param userId 用户ID
     * @return 菜单列表
     */
    @Override
    public List<SysMenus> selectSysMenusList(SysMenus menu,Long userId){
        List<SysMenus> menuList=null;
        if (SysUsers.isAdmin(userId))
        {
            menuList = sysMenusMapper.selectSysMenusList(menu);
        }
        else
        {
            menu.getParams().put("userId", userId);
            menuList = sysMenusMapper.selectSysMenusList(menu);
        }
        return menuList;
    }

    /**
     * 根据用户ID查询权限
     *
     * @param userId 用户ID
     * @return 权限列表
     */
    @Override
    public Set<String> selectSysMenusPermsByUserId(Long userId){
        List<String> perms = sysMenusMapper
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param sysMenus 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<SysMenus> selectSysMenusList(SysMenus sysMenus)
    {
        return sysMenusMapper.selectSysMenusList(sysMenus);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param sysMenus 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertSysMenus(SysMenus sysMenus)
    {
        return sysMenusMapper.insertSysMenus(sysMenus);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param sysMenus 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateSysMenus(SysMenus sysMenus)
    {
        return sysMenusMapper.updateSysMenus(sysMenus);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSysMenusByIDs(Long[] IDs)
    {
        return sysMenusMapper.deleteSysMenusByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSysMenusByID(Long ID)
    {
        return sysMenusMapper.deleteSysMenusByID(ID);
    }
}
