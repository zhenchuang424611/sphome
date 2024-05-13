package com.ruoyi.common.core.domain.entity;

import com.ruoyi.common.xss.Xss;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.annotation.Excel.Type;
import com.ruoyi.common.annotation.Excels;
import com.ruoyi.common.core.domain.BaseEntity;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.Date;
import java.util.List;

/**
 * 【请填写功能名称】对象 sys_users
 *
 * @author ruoyi
 * @date 2024-05-07
 */
public class SysUsers extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    /** 用户ID */
    @Excel(name = "用户序号", cellType = ColumnType.NUMERIC, prompt = "用户编号")
    private Long ID;

    /** 工作组ID */
    @Excel(name = "工作组序号", cellType = ColumnType.NUMERIC)
    private Long groupID;

    /** 登录名 */
    @Excel(name = "登录名")
    private String loginName;

    /** 密码 */
    @Excel(name = "密码")
    private String PASSWORD;

    /** 姓名 */
    @Excel(name = "姓名")
    private String NAME;

    /** 手机号 */
    @Excel(name = "手机号", cellType = ColumnType.TEXT)
    private String PHONE;

    /** 邮箱 */
    @Excel(name = "邮箱")
    private String EMAIL;

    /** 有效 */
    @Excel(name = "账号状态" , readConverterExp = "0=停用，1=正常")
    private Integer ENABLED;

    /** 最后登录IP */
    @Excel(name = "最后登录IP", type = Type.EXPORT)
    private String loginIp;

    /** 最后登录时间 */
    @Excel(name = "最后登录时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss", type = Type.EXPORT)
    private Date loginDate;

    /** 工作地对象 */
    @Excels({
            @Excel(name = "工作地名", targetAttr = "regionName", type = Type.EXPORT)
    })
    private BaseRegions baseRegions;

    /** 角色对象 */
    private List<SysRoles> roles;

    /** 角色组 */
    private Long[] roleIds;

    /** 角色ID */
    private Long roleId;

    public SysUsers()
    {

    }

    public SysUsers(Long ID)
    {
        this.ID = ID;
    }

    public void setID(Long ID)
    {
        this.ID = ID;
    }

    public Long getID()
    {
        return ID;
    }
    public void setLoginName(String loginName)
    {
        this.loginName = loginName;
    }

    @Xss(message = "用户账号不能包含脚本字符")
    @NotBlank(message = "用户账号不能为空")
    @Size(min = 0, max = 32, message = "用户账号长度不能超过32个字符")
    public String getLoginName()
    {
        return loginName;
    }
    public void setPASSWORD(String PASSWORD)
    {
        this.PASSWORD = PASSWORD;
    }

    public String getPASSWORD()
    {
        return PASSWORD;
    }

    @Xss(message = "用户姓名不能包含脚本字符")
    @Size(min = 0, max = 32, message = "用户姓名长度不能超过32个字符")
    public void setNAME(String NAME)
    {
        this.NAME = NAME;
    }

    public String getNAME()
    {
        return NAME;
    }
    public void setPHONE(String PHONE)
    {
        this.PHONE = PHONE;
    }

    @Size(min = 0, max = 20, message = "手机号长度不能超过20个字符")
    public String getPHONE()
    {
        return PHONE;
    }
    public void setEMAIL(String EMAIL)
    {
        this.EMAIL = EMAIL;
    }

    @Email(message = "邮箱格式不正确")
    @Size(min = 0, max = 64, message = "邮箱长度不能超过64个字符")
    public String getEMAIL()
    {
        return EMAIL;
    }
    public void setENABLED(Integer ENABLED)
    {
        this.ENABLED = ENABLED;
    }

    public Integer getENABLED()
    {
        return ENABLED;
    }

    public Long getGroupID() {
        return groupID;
    }

    public void setGroupID(Long groupID) {
        this.groupID = groupID;
    }

    public String getLoginIp() {
        return loginIp;
    }

    public void setLoginIp(String loginIp) {
        this.loginIp = loginIp;
    }

    public Date getLoginDate() {
        return loginDate;
    }

    public void setLoginDate(Date loginDate) {
        this.loginDate = loginDate;
    }

    public BaseRegions getBaseRegions() {
        return baseRegions;
    }

    public void setBaseRegions(BaseRegions baseRegions) {
        this.baseRegions = baseRegions;
    }

    public List<SysRoles> getRoles() {
        return roles;
    }

    public void setRoles(List<SysRoles> roles) {
        this.roles = roles;
    }

    public Long[] getRoleIds() {
        return roleIds;
    }

    public void setRoleIds(Long[] roleIds) {
        this.roleIds = roleIds;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public boolean isAdmin(){
        return isAdmin(this.ID);
    }

    public static boolean isAdmin(Long ID)
    {
        return ID != null && 1L == ID;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getID())
            .append("loginName", getLoginName())
            .append("PASSWORD", getPASSWORD())
            .append("NAME", getNAME())
            .append("PHONE", getPHONE())
            .append("EMAIL", getEMAIL())
            .append("ENABLED", getENABLED())
            .append("updateTime", getUpdateTime())
            .append("loginIp",getLoginIp())
            .append("loginDate",getLoginDate())
            .toString();
    }
}
