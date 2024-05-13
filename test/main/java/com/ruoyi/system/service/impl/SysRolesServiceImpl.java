package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SysRolesMapper;
import com.ruoyi.system.domain.SysRoles;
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
