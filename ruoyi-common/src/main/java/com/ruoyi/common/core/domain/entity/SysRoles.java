package com.ruoyi.common.core.domain.entity;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.Set;

/**
 * 【请填写功能名称】对象 sys_roles
 *
 * @author ruoyi
 * @date 2024-05-07
 */
public class SysRoles extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    /** 角色ID */
    @Excel(name = "角色序号", cellType = ColumnType.NUMERIC)
    private Long ID;

    /** 角色编码 */
    @Excel(name = "角色编码")
    private String CODE;

    /** 角色名称 */
    @Excel(name = "角色名称")
    private String NAME;

    /** 角色描述 */
    @Excel(name = "角色描述")
    private String COMMENT;


    /** 用户是否存在此角色标识 默认不存在 */
    private boolean flag = false;

    /** 菜单组 */
    private Long[] menuIds;

    /** 工作地组 */
    private Long[] regionIds;

    /** 角色菜单权限 */
    private Set<String> permissions;

    public SysRoles()
    {

    }

    public SysRoles(Long ID)
    {
        this.ID=ID;
    }

    public void setID(Long ID)
    {
        this.ID = ID;
    }

    public Long getID()
    {
        return ID;
    }
    public void setCODE(String CODE)
    {
        this.CODE = CODE;
    }

    public String getCODE()
    {
        return CODE;
    }
    public void setNAME(String NAME)
    {
        this.NAME = NAME;
    }

    @NotBlank(message = "角色名称不能为空")
    @Size(min = 0, max = 64, message = "角色名称长度不能超过64个字符")
    public String getNAME()
    {
        return NAME;
    }
    public void setCOMMENT(String COMMENT)
    {
        this.COMMENT = COMMENT;
    }

    public String getCOMMENT()
    {
        return COMMENT;
    }

    public boolean isFlag() {
        return flag;
    }

    public void setFlag(boolean flag) {
        this.flag = flag;
    }

    public Long[] getMenuIds() {
        return menuIds;
    }

    public void setMenuIds(Long[] menuIds) {
        this.menuIds = menuIds;
    }

    public Long[] getRegionIds() {
        return regionIds;
    }

    public void setRegionIds(Long[] regionIds) {
        this.regionIds = regionIds;
    }

    public Set<String> getPermissions() {
        return permissions;
    }

    public void setPermissions(Set<String> permissions) {
        this.permissions = permissions;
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
            .append("CODE", getCODE())
            .append("NAME", getNAME())
            .append("COMMENT", getCOMMENT())
            .toString();
    }
}
