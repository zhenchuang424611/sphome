package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 ems_ts_controler_types
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public class EmsTsControlerTypes extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long ID;

    /** 信号机类型编码 */
    @Excel(name = "信号机类型编码")
    private String CODE;

    /** 信号机类型名称 */
    @Excel(name = "信号机类型名称")
    private String NAME;

    /** 备注 */
    @Excel(name = "备注")
    private String COMMENTS;

    /** 产品制造商ID */
    @Excel(name = "产品制造商ID")
    private Long emsId;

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
    public void setEmsId(Long emsId) 
    {
        this.emsId = emsId;
    }

    public Long getEmsId() 
    {
        return emsId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getID())
            .append("CODE", getCODE())
            .append("NAME", getNAME())
            .append("COMMENTS", getCOMMENTS())
            .append("emsId", getEmsId())
            .toString();
    }
}
