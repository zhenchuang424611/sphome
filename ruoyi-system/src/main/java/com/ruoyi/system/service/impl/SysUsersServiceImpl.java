package com.ruoyi.system.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.domain.entity.SysRoles;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanValidators;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.system.mapper.SysRolesMapper;
import com.ruoyi.system.mapper.SysUsersRolesMapper;
import com.ruoyi.system.service.ISysConfigService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SysUsersMapper;
import com.ruoyi.common.core.domain.entity.SysUsers;
import com.ruoyi.system.service.ISysUsersService;
import org.springframework.util.CollectionUtils;

import javax.validation.Validator;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class SysUsersServiceImpl implements ISysUsersService
{
    private static final Logger log = LoggerFactory.getLogger(SysUsersServiceImpl.class);

    @Autowired
    private SysUsersMapper sysUsersMapper;

    @Autowired
    private SysRolesMapper sysRolesMapper;

    @Autowired
    private SysUsersRolesMapper sysUsersRolesMapper;

    @Autowired
    private ISysConfigService configService;

    @Autowired
    protected Validator validator;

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
     * 根据条件分页查询已分配用户角色列表
     *
     * @param user 用户信息
     * @return 用户信息集合信息
     */
    @Override
    public List<SysUsers> selectAllocatedList(SysUsers user){
        return sysUsersMapper.selectAllocatedList(user);
    }

    /**
     * 根据条件分页查询未分配用户角色列表
     *
     * @param user 用户信息
     * @return 用户信息集合信息
     */
    @Override
    public List<SysUsers> selectUnallocatedList(SysUsers user){
        return sysUsersMapper.selectUnallocatedList(user);
    }

    /** 查询用户所属角色组 */
    @Override
    public String selectUsersRolesGroup(String userName){
        List<SysRoles> list = sysRolesMapper.selectSysRolesByUserName(userName);
        if(CollectionUtils.isEmpty(list))
        {
            return StringUtils.EMPTY;
        }
        return list.stream().map(SysRoles::getNAME).collect(Collectors.joining(","));
    }

    /** 校验用户名称是否唯一 */
    @Override
    public boolean checkUserNameUnique(SysUsers user){
        Long userId = StringUtils.isNull(user.getID()) ? -1L : user.getID();
        SysUsers info = sysUsersMapper.checkUserNameUnique(user.getLoginName());
        if (StringUtils.isNotNull(info) && info.getID().longValue() != userId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /** 校验手机号码是否唯一 */
    @Override
    public boolean checkPhoneUnique(SysUsers user){
        Long userId = StringUtils.isNull(user.getID()) ? -1L : user.getID();
        SysUsers info = sysUsersMapper.checkPhoneUnique(user.getPHONE());
        if (StringUtils.isNotNull(info) && info.getID().longValue() != userId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /** 校验email是否唯一 */
    @Override
    public boolean checkEmailUnique(SysUsers user){
        Long userId = StringUtils.isNull(user.getID()) ? -1L : user.getID();
        SysUsers info = sysUsersMapper.checkEmailUnique(user.getEMAIL());
        if (StringUtils.isNotNull(info) && info.getID().longValue() != userId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /** 校验用户是否允许操作 */
    @Override
    public void checkUserAllowed(SysUsers user){
        if (StringUtils.isNotNull(user.getID()) && user.isAdmin())
        {
            throw new ServiceException("不允许操作超级管理员用户");
        }
    }

    /** 校验用户是否有数据权限 */
    @Override
    public void checkUserDataScope(Long userId){
        if (!SysUsers.isAdmin(SecurityUtils.getUserId()))
        {
            SysUsers user = new SysUsers();
            user.setID(userId);
            List<SysUsers> users = SpringUtils.getAopProxy(this).selectSysUsersList(user);
            if (StringUtils.isEmpty(users))
            {
                throw new ServiceException("没有权限访问用户数据！");
            }
        }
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

    /**
     * 导入用户数据
     */
    @Override
    public String importUser(List<SysUsers> userList, Boolean isUpdateSupport, String operName){
        if (StringUtils.isNull(userList) || userList.size() == 0)
        {
            throw new ServiceException("导入用户数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        String password = configService.selectConfigByKey("sys.user.initPassword");
        for (SysUsers user : userList)
        {
            try {
                SysUsers u = sysUsersMapper.selectSysUsersByLoginName(user.getLoginName());
                if (StringUtils.isNull(u))
                {
                    BeanValidators.validateWithException(validator, user);
                    user.setPASSWORD(SecurityUtils.encryptPassword(password));
                    sysUsersMapper.insertSysUsers(user);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、账号" + user.getLoginName() + "导入成功");
                }
                else if (isUpdateSupport)
                {
                    BeanValidators.validateWithException(validator, user);
                    checkUserAllowed(u);
                    checkUserDataScope(u.getID());
                    user.setID(u.getID());
                    sysUsersMapper.updateSysUsers(user);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、账号 " + user.getLoginName() + " 更新成功");
                }
                else
                {
                    failureNum++;
                    failureMsg.append("<br/>" + failureNum + "、账号 " + user.getLoginName() + " 已存在");
                }
            }
            catch (Exception e)
            {
                failureNum++;
                String msg = "<br/>" + failureNum + "、账号" + user.getLoginName() + " 导入失败：";
                failureMsg.append(msg + e.getMessage());
                log.error(msg, e);
            }
        }

        if (failureNum > 0)
        {
            failureMsg.insert(0, "很抱歉导入失败！共" + failureNum + "条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        }
        else
        {
            successMsg.insert(0,"恭喜您，数据已全部导入成功！共"+ successNum + "条，数据如下：");
        }


        return successMsg.toString();
    }

}
