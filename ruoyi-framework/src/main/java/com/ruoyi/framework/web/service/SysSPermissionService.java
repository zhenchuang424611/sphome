package com.ruoyi.framework.web.service;

import com.ruoyi.common.core.domain.entity.SysUsers;
import com.ruoyi.system.service.ISysMenuService;
import com.ruoyi.system.service.ISysRolesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class SysSPermissionService {
    @Autowired
    private ISysRolesService roleService;

    // 暂时还没创建，先用别的
    @Autowired
    private ISysMenuService menuService;

    /**
     * 获取角色数据权限
     *
     * @param user 用户信息
     * @return 角色权限信息
     */
    public Set<String> getRolePermission(SysUsers user){
        Set<String> roles = new HashSet<>();
        // 管理员拥有所有权限
        if (user.isAdmin())
        {
            roles.add("admin");
        }
        else
        {
            roles.addAll(roleService.selectSysRolesPermissionByUsersId(user.getID()));
        }
        return roles;
    }

    /**
     * 获取菜单数据权限
     *
     * @param user 用户信息
     * @return 菜单权限信息
     */
    public Set<String> getMenuPermission(SysUsers user){
        Set<String> perms = new HashSet<>();
        // 管理员拥有所有权限
        if (user.isAdmin())
        {
            perms.add("*:*:*");
        }
        else
        {

        }
    }

}
