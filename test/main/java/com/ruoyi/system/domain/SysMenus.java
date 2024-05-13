package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 sys_menus
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public class SysMenus extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long ID;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String menuName;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String menuLink;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String menuAction;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String shortCut;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long parentId;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long menuOrder;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String ICON;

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

    public String getMenuName() 
    {
        return menuName;
    }
    public void setMenuLink(String menuLink) 
    {
        this.menuLink = menuLink;
    }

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
            .toString();
    }
}
