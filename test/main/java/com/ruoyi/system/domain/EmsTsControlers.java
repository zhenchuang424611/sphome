package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 ems_ts_controlers
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public class EmsTsControlers extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 12位交管部门机构代码+5位序号 */
    private String ID;

    /** 产品制造商id */
    @Excel(name = "产品制造商id")
    private Long emsId;

    /** 规格型号ID */
    @Excel(name = "规格型号ID")
    private Long typeId;

    /** 通信协议版本ID */
    @Excel(name = "通信协议版本ID")
    private Long protocolVerid;

    /** 产品序列号 */
    @Excel(name = "产品序列号")
    private String serialNo;

    public void setID(String ID) 
    {
        this.ID = ID;
    }

    public String getID() 
    {
        return ID;
    }
    public void setEmsId(Long emsId) 
    {
        this.emsId = emsId;
    }

    public Long getEmsId() 
    {
        return emsId;
    }
    public void setTypeId(Long typeId) 
    {
        this.typeId = typeId;
    }

    public Long getTypeId() 
    {
        return typeId;
    }
    public void setProtocolVerid(Long protocolVerid) 
    {
        this.protocolVerid = protocolVerid;
    }

    public Long getProtocolVerid() 
    {
        return protocolVerid;
    }
    public void setSerialNo(String serialNo) 
    {
        this.serialNo = serialNo;
    }

    public String getSerialNo() 
    {
        return serialNo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getID())
            .append("emsId", getEmsId())
            .append("typeId", getTypeId())
            .append("protocolVerid", getProtocolVerid())
            .append("serialNo", getSerialNo())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
