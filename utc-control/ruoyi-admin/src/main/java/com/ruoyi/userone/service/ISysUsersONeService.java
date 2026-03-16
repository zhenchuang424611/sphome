package com.ruoyi.userone.service;

import java.util.List;
import com.ruoyi.userone.domain.SysUsersONe;

/**
 * 用户管理Service接口
 * 
 * @author ruoyi
 * @date 2025-06-27
 */
public interface ISysUsersONeService 
{
    /**
     * 查询用户管理
     * 
     * @param ID 用户管理主键
     * @return 用户管理
     */
    public SysUsersONe selectSysUsersONeByID(Long ID);

    /**
     * 查询用户管理列表
     * 
     * @param sysUsersONe 用户管理
     * @return 用户管理集合
     */
    public List<SysUsersONe> selectSysUsersONeList(SysUsersONe sysUsersONe);

    /**
     * 新增用户管理
     * 
     * @param sysUsersONe 用户管理
     * @return 结果
     */
    public int insertSysUsersONe(SysUsersONe sysUsersONe);

    /**
     * 修改用户管理
     * 
     * @param sysUsersONe 用户管理
     * @return 结果
     */
    public int updateSysUsersONe(SysUsersONe sysUsersONe);

    /**
     * 批量删除用户管理
     * 
     * @param IDs 需要删除的用户管理主键集合
     * @return 结果
     */
    public int deleteSysUsersONeByIDs(Long[] IDs);

    /**
     * 删除用户管理信息
     * 
     * @param ID 用户管理主键
     * @return 结果
     */
    public int deleteSysUsersONeByID(Long ID);
}
