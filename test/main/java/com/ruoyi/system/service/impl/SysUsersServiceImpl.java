package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SysUsersMapper;
import com.ruoyi.system.domain.SysUsers;
import com.ruoyi.system.service.ISysUsersService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class SysUsersServiceImpl implements ISysUsersService 
{
    @Autowired
    private SysUsersMapper sysUsersMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public SysUsers selectSysUsersByID(Long ID)
    {
        return sysUsersMapper.selectSysUsersByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param sysUsers 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<SysUsers> selectSysUsersList(SysUsers sysUsers)
    {
        return sysUsersMapper.selectSysUsersList(sysUsers);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param sysUsers 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertSysUsers(SysUsers sysUsers)
    {
        return sysUsersMapper.insertSysUsers(sysUsers);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param sysUsers 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateSysUsers(SysUsers sysUsers)
    {
        sysUsers.setUpdateTime(DateUtils.getNowDate());
        return sysUsersMapper.updateSysUsers(sysUsers);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSysUsersByIDs(Long[] IDs)
    {
        return sysUsersMapper.deleteSysUsersByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSysUsersByID(Long ID)
    {
        return sysUsersMapper.deleteSysUsersByID(ID);
    }
}
