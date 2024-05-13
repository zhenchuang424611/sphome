package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.common.core.domain.entity.SysUsers;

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
     * 通过用户名查询用户是否存在
     * */
    public SysUsers selectSysUsersByLoginName(String loginName);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param sysUsers 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SysUsers> selectSysUsersList(SysUsers sysUsers);

    /**
     * 根据条件分页查询已配用户角色列表
     *
     * @param user 用户信息
     * @return 用户信息集合信息
     */
    public List<SysUsers> selectAllocatedList(SysUsers user);

    public List<SysUsers> selectUnallocatedList(SysUsers user);

    /** 校验用户名称是否唯一 */
    public SysUsers checkUserNameUnique(String userName);

    /** 校验手机号码是否唯一 */
    public SysUsers checkPhoneUnique(String PHONE);

    /** 校验email是否唯一 */
    public SysUsers checkEmailUnique(String email);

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
