package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 sys_groups
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public class SysGroups extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long ID;

    /** 工作组编码 */
    @Excel(name = "工作组编码")
    private String CODE;

    /** 工作组名称 */
    @Excel(name = "工作组名称")
    private String NAME;

    /** 工作组描述 */
    @Excel(name = "工作组描述")
    private String COMMENT;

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
