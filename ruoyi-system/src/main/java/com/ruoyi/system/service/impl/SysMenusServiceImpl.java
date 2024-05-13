package com.ruoyi.system.service.impl;

import java.util.*;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.domain.entity.SysRoles;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.entity.SysUsers;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.vo.MetaVo;
import com.ruoyi.system.domain.vo.RouterVo;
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
        List<String> perms = sysMenusMapper.selectSysMenusPermsByUserId(userId);
        Set<String> permsSet = new HashSet<>();
        for (String perm : perms)
        {
            if (StringUtils.isNotEmpty(perm))
            {
                permsSet.addAll(Arrays.asList(perm.trim().split(",")));
            }
        }
        return permsSet;
    }

    /**
     * 根据角色ID查询权限
     *
     * @param roleId 角色ID
     * @return 权限列表
     */
    @Override
    public Set<String> selectSysMenusPermsByRoleId(Long roleId){
        List<String> perms = sysMenusMapper.selectSysMenusPermsByRoleId(roleId);
        Set<String> permsSet = new HashSet<>();
        for (String perm : perms)
        {
            if(StringUtils.isNotEmpty(perm))
            {
                permsSet.addAll(Arrays.asList(perm.trim().split(",")));
            }
        }
        return permsSet;
    }

    /**
     * 根据用户ID查询菜单树信息
     *
     * @param userId 用户ID
     * @return 菜单列表
     */
    @Override
    public List<SysMenus> selectSysMenusTreeByUserId(Long userId){
        List<SysMenus> menus = null;
        if (SecurityUtils.isAdmin(userId))
        {
            menus = sysMenusMapper.selectSysMenusTreeAll();
        }
        else
        {
            menus = sysMenusMapper.selectSysMenusTreeByUserId(userId);
        }
        return getChildPerms(menus,0);
    }

    /**
     * 根据角色ID查询菜单树信息
     *
     * @param roleId 角色ID
     * @return 选中菜单列表
     */
    public List<Long> selectSysMenusListByRoleId(Long roleId){
        SysRoles role = sysRolesMapper.selectSysRolesByID(roleId);
        return sysMenusMapper.selectSysMenusListByRoleId(roleId);
    }

    /**
     * 构建前端路由所需要的菜单
     *
     * @param menus 菜单列表
     * @return 路由列表
     */
    @Override
    public List<RouterVo> buildSysMenus(List<SysMenus> menus){
        List<RouterVo> routers = new LinkedList<>();
        for (SysMenus menu : menus)
        {
            RouterVo router = new RouterVo();
            router.setHidden(false);
            router.setName(getRouteName(menu));
            router.setPath(getRouterPath(menu));
            router.setComponent(getComponent(menu));
            router.setQuery("");
            router.setMeta(new MetaVo(menu.getMenuName(), menu.getICON(), StringUtils.equals("1","0"), menu.getMenuLink()));
            List<SysMenus> cMenus = menu.getChildren();
            if (StringUtils.isNotEmpty(cMenus) && UserConstants.TYPE_DIR.equals(menu.getShortCut()))
            {
                router.setAlwaysShow(true);
                router.setRedirect("noRedirect");
                router.setChildren(buildSysMenus(cMenus));
            }
            else if (isMenuFrame(menu))
            {
                router.setMeta(null);
                List<RouterVo> childrenList = new ArrayList<>();
                RouterVo children = new RouterVo();
                children.setPath(menu.getMenuLink());
                children.setComponent(menu.getComponent());
                children.setName(StringUtils.capitalize(menu.getMenuLink()));
                children.setMeta(new MetaVo(menu.getMenuName(), menu.getICON(), StringUtils.equals("1", "0"), menu.getMenuLink()));
                children.setQuery("");
                childrenList.add(children);
                router.setChildren(childrenList);
            }
            else if (menu.getParentId().intValue() == 0 )
            {
                router.setMeta(new MetaVo(menu.getMenuName(), menu.getICON()));
                router.setPath("/");
                List<RouterVo> childrenList = new ArrayList<>();
                RouterVo children = new RouterVo();
                String routerPath = innerLinkReplaceEach(menu.getMenuLink());
                children.setPath(routerPath);
                children.setComponent(UserConstants.INNER_LINK);
                children.setName(StringUtils.capitalize(routerPath));
                children.setMeta(new MetaVo(menu.getMenuName(), menu.getICON(), menu.getMenuLink()));
                childrenList.add(children);
                router.setChildren(childrenList);
            }
            routers.add(router);
        }
        return routers;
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

    /**
     * 获取路由地址
     *
     * @param menu 菜单信息
     * @return 路由地址
     */
    public String getRouterPath(SysMenus menu){
        String routerPath = menu.getMenuLink();
        // 内链打开外网方式
        if (menu.getParentId().intValue() != 0)
        {
            routerPath = innerLinkReplaceEach(routerPath);
        }
        // 非外链并且是一级目录
        if (0 == menu.getParentId().intValue() && UserConstants.TYPE_DIR.equals(menu.getShortCut()))
        {
            routerPath = "/" + menu.getMenuLink();
        }
        else if (isMenuFrame(menu))
        {
            routerPath = "/";
        }
        return routerPath;
    }

    /**
     * 获取路由名称
     *
     * @param menu 菜单信息
     * @return 路由名称
     */
    public String getRouteName(SysMenus menu)
    {
        String routerName = StringUtils.capitalize(menu.getMenuLink());
        if (isMenuFrame(menu))
        {
            routerName = StringUtils.EMPTY;
        }
        return routerName;
    }

    /**
     * 获取组件信息
     *
     * @param menu 菜单信息
     * @return 组件信息
     */
    public String getComponent(SysMenus menu){
        String component = UserConstants.LAYOUT;
        if (StringUtils.isNotEmpty(menu.getComponent()) && !isMenuFrame(menu))
        {
            component = menu.getComponent();
        }
        else if (StringUtils.isEmpty(menu.getComponent()))
        {
            component = UserConstants.INNER_LINK;
        } else if (StringUtils.isEmpty(menu.getComponent() && isParentView(menu))) {
            component = UserConstants.PARENT_VIEW
        }
        return component;
    }

    /**
     * 是否为菜单内部跳转
     *
     * @param menu 菜单信息
     * @return 结果
     */
    public boolean isMenuFrame(SysMenus menu){
        return menu.getParentId().intValue() == 0 && UserConstants.TYPE_MENU.equals(menu.getShortCut());
    }

    /**
     * 是否为parent_view组件
     *
     * @param menu 菜单信息
     * @return 结果
     */
    public boolean isParentView(SysMenus menu)
    {
        return menu.getParentId().intValue() != 0 && UserConstants.TYPE_DIR.equals(menu.getShortCut());
    }

    /**
     * 根据父节点的ID获取所有子节点
     *
     * @param list 分类表
     * @param parentId 传入的父节点ID
     * @return String
     */
    public List<SysMenus> getChildPerms(List<SysMenus> list , int parentId){
        List<SysMenus> returnList = new ArrayList<SysMenus>();
        for (Iterator<SysMenus> iterator = list.iterator(); iterator.hasNext();)
        {
            SysMenus t = (SysMenus) iterator.next();
            // 一、根据传入的某个父节点ID,遍历该父节点的所有子节点
            if (t.getParentId() == parentId)
            {
                recursionFn(list, t);
                returnList.add(t);
            }
        }
        return returnList;
    }

    /**
     * 递归列表
     *
     * @param list 分类表
     * @param t 子节点
     */
    private void recursionFn(List<SysMenus> list, SysMenus t){
        // 得到子节点列表
        List<SysMenus> childList = getChildList(list, t);
        t.setChildren(childList);
        for (SysMenus tChild : childList)
        {
            if (hasChild(list, tChild))
            {
                recursionFn(list, tChild);
            }
        }
    }

    /**
     * 得到子节点列表
     */
    private List<SysMenus> getChildList(List<SysMenus> list , SysMenus t){
        List<SysMenus> tlist = new ArrayList<SysMenus>();
        Iterator<SysMenus> it = list.iterator();
        while (it.hasNext())
        {
            SysMenus n = (SysMenus) it.next();
            if (n.getParentId().longValue() == t.getID().longValue())
            {
                tlist.add(n);
            }
        }
        return tlist;
    }

    /**
     * 判断是否有子节点
     */
    private boolean hasChild(List<SysMenus> list, SysMenus t){
        return getChildList(list,t).size() > 0;
    }

    /**
     * 内链域名特殊字符替换
     *
     * @return 替换后的内链域名
     */
    public String innerLinkReplaceEach(String path){
        return StringUtils.replaceEach(path, new String[] {Constants.HTTP, Constants.HTTPS, Constants.WWW, ".", ":"},
                new String[] { "", "", "", "/", "/" })
    }

}
