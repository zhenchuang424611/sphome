package com.ruoyi.common.core.domain.entity;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;

/**
 * 菜单权限表 sys_menus
 *
 * @author litan
 * @date 2024-05-07
 */
public class SysMenus extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long ID;

    /** $column.columnComment */
    private String menuName;

    /** 父菜单名 */
    private String parentName;

    /** $column.columnComment */
    private String menuLink;

    /** $column.columnComment */
    private String menuAction;

    /** $column.columnComment */
    private String shortCut;

    /** $column.columnComment */
    private Long parentId;

    /** $column.columnComment */
    private Long menuOrder;

    /** $column.columnComment */
    private String ICON;

    /** 权限字符串 */
    private String perms;

    /** 组件路径 */
    private String component;

    /** 子菜单 */
    private List<SysMenus> children = new ArrayList<>();

    public String getParentName() {
        return parentName;
    }

    public void setParentName(String parentName) {
        this.parentName = parentName;
    }

    public String getPerms() {
        return perms;
    }

    public void setPerms(String perms) {
        this.perms = perms;
    }

    public List<SysMenus> getChildren() {
        return children;
    }

    public void setChildren(List<SysMenus> children) {
        this.children = children;
    }

    public void setID(Long ID)
    {
        this.ID = ID;
    }

    public Long getID()
    {
        return ID;
    }
    public void setMenuName(String menuName)
    {
        this.menuName = menuName;
    }

    @NotBlank
    @Size(min = 0, max = 64, message = "菜单名称长度不能超过64个字符")
    public String getMenuName()
    {
        return menuName;
    }

    public void setMenuLink(String menuLink)
    {
        this.menuLink = menuLink;
    }

    @Size(min = 0, max = 128, message = "菜单链接长度不能超过128个字符")
    public String getMenuLink()
    {
        return menuLink;
    }
    public void setMenuAction(String menuAction)
    {
        this.menuAction = menuAction;
    }

    public String getMenuAction()
    {
        return menuAction;
    }
    public void setShortCut(String shortCut)
    {
        this.shortCut = shortCut;
    }

    public String getShortCut()
    {
        return shortCut;
    }
    public void setParentId(Long parentId)
    {
        this.parentId = parentId;
    }

    public Long getParentId()
    {
        return parentId;
    }
    public void setMenuOrder(Long menuOrder)
    {
        this.menuOrder = menuOrder;
    }

    @NotNull(message = "显示顺序不能为空")
    public Long getMenuOrder()
    {
        return menuOrder;
    }
    public void setICON(String ICON)
    {
        this.ICON = ICON;
    }

    public String getICON()
    {
        return ICON;
    }

    @Size(min = 0,max = 200,message = "组件路径长度不能超过200个字符")
    public String getComponent() {
        return component;
    }

    public void setComponent(String component) {
        this.component = component;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getID())
            .append("menuName", getMenuName())
            .append("menuLink", getMenuLink())
            .append("menuAction", getMenuAction())
            .append("shortCut", getShortCut())
            .append("parentId", getParentId())
            .append("menuOrder", getMenuOrder())
            .append("ICON", getICON())
            .append("perms",getPerms())
            .toString();
    }
}
