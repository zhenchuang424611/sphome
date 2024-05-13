package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.SysUsers;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface SysUsersMapper 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public SysUsers selectSysUsersByID(Long ID);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param sysUsers 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SysUsers> selectSysUsersList(SysUsers sysUsers);

    /**
     * 新增【请填写功能名称】
     * 
     * @param sysUsers 【请填写功能名称】
     * @return 结果
     */
    public int insertSysUsers(SysUsers sysUsers);

    /**
     * 修改【请填写功能名称】
     * 
     * @param sysUsers 【请填写功能名称】
     * @return 结果
     */
    public int updateSysUsers(SysUsers sysUsers);

    /**
     * 删除【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSysUsersByID(Long ID);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysUsersByIDs(Long[] IDs);
}
