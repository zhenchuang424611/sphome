package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 utc_lampgroups
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public class UtcLampgroups extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 灯组id */
    private Long ID;

    /** 信号机id 12+5_sn */
    @Excel(name = "信号机id 12+5_sn")
    private String signalId;

    /** 信号机路口名称+序号 */
    @Excel(name = "信号机路口名称+序号")
    private String lampgroupName;

    /** 灯组序号 */
    @Excel(name = "灯组序号")
    private Long lampgroupNo;

    /** 方向 */
    @Excel(name = "方向")
    private String DIRECTION;

    /** 信号灯组类型ID */
    @Excel(name = "信号灯组类型ID")
    private Long lampgroupTypeid;

    public void setID(Long ID) 
    {
        this.ID = ID;
    }

    public Long getID() 
    {
        return ID;
    }
    public void setSignalId(String signalId) 
    {
        this.signalId = signalId;
    }

    public String getSignalId() 
    {
        return signalId;
    }
    public void setLampgroupName(String lampgroupName) 
    {
        this.lampgroupName = lampgroupName;
    }

    public String getLampgroupName() 
    {
        return lampgroupName;
    }
    public void setLampgroupNo(Long lampgroupNo) 
    {
        this.lampgroupNo = lampgroupNo;
    }

    public Long getLampgroupNo() 
    {
        return lampgroupNo;
    }
    public void setDIRECTION(String DIRECTION) 
    {
        this.DIRECTION = DIRECTION;
    }

    public String getDIRECTION() 
    {
        return DIRECTION;
    }
    public void setLampgroupTypeid(Long lampgroupTypeid) 
    {
        this.lampgroupTypeid = lampgroupTypeid;
    }

    public Long getLampgroupTypeid() 
    {
        return lampgroupTypeid;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getID())
            .append("signalId", getSignalId())
            .append("lampgroupName", getLampgroupName())
            .append("lampgroupNo", getLampgroupNo())
            .append("DIRECTION", getDIRECTION())
            .append("lampgroupTypeid", getLampgroupTypeid())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
