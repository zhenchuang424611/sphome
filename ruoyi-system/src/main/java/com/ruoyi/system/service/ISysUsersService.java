package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.common.core.domain.entity.SysUsers;

/**
 * 【请填写功能名称】Service接口
 *
 * @author ruoyi
 * @date 2024-05-07
 */
public interface ISysUsersService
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
     * 根据条件分页查询已分配用户角色列表
     *
     * @param user 用户信息
     * @return 用户信息集合信息
     */
    public List<SysUsers> selectAllocatedList(SysUsers user);

    /**
     * 根据条件分页查询未分配用户角色列表
     *
     * @param user 用户信息
     * @return 用户信息集合信息
     */
    public List<SysUsers> selectUnallocatedList(SysUsers user);

    /** 根据用户ID查询用户所属角色组 */
    public String selectUsersRolesGroup(String userName);

    /** 校验用户名称是否唯一 */
    public boolean checkUserNameUnique(SysUsers user);

    /** 校验手机号码是否唯一 */
    public boolean checkPhoneUnique(SysUsers user);

    /** 校验email是否唯一 */
    public boolean checkEmailUnique(SysUsers user);

    /** 校验用户是否允许操作 */
    public void checkUserAllowed(SysUsers user);

    /** 校验用户是否有数据权限 */
    public void checkUserDataScope(Long userId);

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
     * 批量删除【请填写功能名称】
     *
     * @param IDs 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteSysUsersByIDs(Long[] IDs);

    /**
     * 删除【请填写功能名称】信息
     *
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSysUsersByID(Long ID);

    /**
     * 导入用户数据
     */
    public String importUser(List<SysUsers> userList, Boolean isUpdateSupport, String operName);

}
