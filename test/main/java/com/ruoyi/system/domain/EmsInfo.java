package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 ems_info
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public class EmsInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 信号机类型ID */
    private Long ID;

    /** 信号机类型编号 */
    @Excel(name = "信号机类型编号")
    private String CODE;

    /** 信号机类型名称 */
    @Excel(name = "信号机类型名称")
    private String NAME;

    /** 备注 */
    @Excel(name = "备注")
    private String COMMENTS;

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
    public void setCOMMENTS(String COMMENTS) 
    {
        this.COMMENTS = COMMENTS;
    }

    public String getCOMMENTS() 
    {
        return COMMENTS;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getID())
            .append("CODE", getCODE())
            .append("NAME", getNAME())
            .append("COMMENTS", getCOMMENTS())
            .toString();
    }
}
