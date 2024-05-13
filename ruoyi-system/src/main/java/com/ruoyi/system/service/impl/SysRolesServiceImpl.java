package com.ruoyi.system.service.impl;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUsers;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.system.mapper.SysUsersRolesMapper;
import org.apache.poi.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SysRolesMapper;
import com.ruoyi.common.core.domain.entity.SysRoles;
import com.ruoyi.system.service.ISysRolesService;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class SysRolesServiceImpl implements ISysRolesService
{
    @Autowired
    private SysRolesMapper sysRolesMapper;

    @Autowired
    private SysUsersRolesMapper sysUsersRolesMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public SysRoles selectSysRolesByID(Long ID)
    {
        return sysRolesMapper.selectSysRolesByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param sysRoles 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<SysRoles> selectSysRolesList(SysRoles sysRoles)
    {
        return sysRolesMapper.selectSysRolesList(sysRoles);
    }

    /** 根据用户ID获取角色选择框列表 */
    @Override
    public List<Long> selectSysRolesListByUserId(Long userId)
    {
        return sysRolesMapper.selectSysRolesListByUserId(userId);
    }

    /** 根据用户ID查询角色权限 */
    @Override
    public Set<String> selectSysRolesPermissionByUsersId(Long userId){
        List<SysRoles> perms = sysRolesMapper.selectSysRolesPermissionByUsersId(userId);
        Set<String> permsSet = new HashSet<>();
        for (SysRoles perm : perms)
        {
            if (StringUtils.isNotNull(perm))
            {
                permsSet.addAll(Arrays.asList(perm.getCODE().trim().split(",")));
            }
        }
        return permsSet;
    }

    /** 查询所有角色 */
    @Override
    public List<SysRoles> selectSysRolesAll(){
        return SpringUtils.getAopProxy(this).selectSysRolesList(new SysRoles());
    }

    /** 校验角色名称是否唯一 */
    @Override
    public boolean checkSysRolesNameUnique(SysRoles role){
        Long roleId = StringUtils.isNull(role.getID()) ? -1L : role.getID();
        SysRoles info = sysRolesMapper.checkSysRolesNameUnique(role.getNAME());
        if (StringUtils.isNotNull(info) && info.getID().longValue() != roleId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /** 校验角色是否运行操作 */
    @Override
    public void checkSysRolesAllowed(SysRoles role){
        if (StringUtils.isNotNull(role.getID()) && role.isAdmin())
        {
            throw new ServiceException("不允许操作超级管理员角色");
        }
    }

    /** 校验角色是否有数据权限 */
    @Override
    public void checkSysRolesDataScope(Long roleId){
        if (!SysUsers.isAdmin(SecurityUtils.getUserId()))
        {
            SysRoles role = new SysRoles();
            role.setID(roleId);
            List<SysRoles> roles = SpringUtils.getAopProxy(this).selectSysRolesList(role);
            if (StringUtils.isEmpty(roles))
            {
                throw new ServiceException("没有权限访问角色数据!");
            }
        }
    }

    /** 通过角色ID查询角色使用数量 */
    @Override
    public int countUsersRolesByRoleId(Long roleId){
        return sysUsersRolesMapper.countUsersRolesByRoleId(roleId);
    }

    /** 修改数据权限信息 */
    // 为编写
    @Override
    public int authDataScope(SysRoles role){

        return 0;
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param sysRoles 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertSysRoles(SysRoles sysRoles)
    {
        return sysRolesMapper.insertSysRoles(sysRoles);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param sysRoles 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateSysRoles(SysRoles sysRoles)
    {
        return sysRolesMapper.updateSysRoles(sysRoles);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSysRolesByIDs(Long[] IDs)
    {
        return sysRolesMapper.deleteSysRolesByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSysRolesByID(Long ID)
    {
        return sysRolesMapper.deleteSysRolesByID(ID);
    }
}
