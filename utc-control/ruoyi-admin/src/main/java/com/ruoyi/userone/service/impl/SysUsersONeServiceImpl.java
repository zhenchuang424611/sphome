package com.ruoyi.userone.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.userone.mapper.SysUsersONeMapper;
import com.ruoyi.userone.domain.SysUsersONe;
import com.ruoyi.userone.service.ISysUsersONeService;

/**
 * 用户管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-06-27
 */
@Service
public class SysUsersONeServiceImpl implements ISysUsersONeService 
{
    @Autowired
    private SysUsersONeMapper sysUsersONeMapper;

    /**
     * 查询用户管理
     * 
     * @param ID 用户管理主键
     * @return 用户管理
     */
    @Override
    public SysUsersONe selectSysUsersONeByID(Long ID)
    {
        return sysUsersONeMapper.selectSysUsersONeByID(ID);
    }

    /**
     * 查询用户管理列表
     * 
     * @param sysUsersONe 用户管理
     * @return 用户管理
     */
    @Override
    public List<SysUsersONe> selectSysUsersONeList(SysUsersONe sysUsersONe)
    {
        return sysUsersONeMapper.selectSysUsersONeList(sysUsersONe);
    }

    /**
     * 新增用户管理
     * 
     * @param sysUsersONe 用户管理
     * @return 结果
     */
    @Override
    public int insertSysUsersONe(SysUsersONe sysUsersONe)
    {
        return sysUsersONeMapper.insertSysUsersONe(sysUsersONe);
    }

    /**
     * 修改用户管理
     * 
     * @param sysUsersONe 用户管理
     * @return 结果
     */
    @Override
    public int updateSysUsersONe(SysUsersONe sysUsersONe)
    {
        sysUsersONe.setUpdateTime(DateUtils.getNowDate());
        return sysUsersONeMapper.updateSysUsersONe(sysUsersONe);
    }

    /**
     * 批量删除用户管理
     * 
     * @param IDs 需要删除的用户管理主键
     * @return 结果
     */
    @Override
    public int deleteSysUsersONeByIDs(Long[] IDs)
    {
        return sysUsersONeMapper.deleteSysUsersONeByIDs(IDs);
    }

    /**
     * 删除用户管理信息
     * 
     * @param ID 用户管理主键
     * @return 结果
     */
    @Override
    public int deleteSysUsersONeByID(Long ID)
    {
        return sysUsersONeMapper.deleteSysUsersONeByID(ID);
    }
}
