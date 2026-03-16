package com.ruoyi.userone.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 用户管理对象 sys_users
 * 
 * @author ruoyi
 * @date 2025-06-27
 */
@ApiModel(value="用户管理")
public class SysUsersONe extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long ID;

    /** 登录名 */
    @Excel(name = "登录名")
    @ApiModelProperty(value="登录名")
    private String loginName;

    /** 密码 */
    @Excel(name = "密码")
    @ApiModelProperty(value="密码")
    private String PASSWORD;

    /** 姓名 */
    @Excel(name = "姓名")
    @ApiModelProperty(value="姓名")
    private String NAME;

    /** 手机号 */
    @Excel(name = "手机号")
    @ApiModelProperty(value="手机号")
    private String PHONE;

    /** 邮箱 */
    @Excel(name = "邮箱")
    @ApiModelProperty(value="邮箱")
    private String EMAIL;

    /** 有效 */
    @Excel(name = "有效")
    @ApiModelProperty(value="有效")
    private Integer ENABLED;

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

    public String getPHONE() 
    {
        return PHONE;
    }
    public void setEMAIL(String EMAIL) 
    {
        this.EMAIL = EMAIL;
    }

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
            .toString();
    }
}
