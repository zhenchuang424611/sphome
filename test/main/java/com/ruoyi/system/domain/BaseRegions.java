package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 base_regions
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public class BaseRegions extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 6位行政区划区域码+3位子区编号+3位序号 */
    private String ID;

    /** 所属区域ID */
    @Excel(name = "所属区域ID")
    private String parentId;

    /** 区域名称 */
    @Excel(name = "区域名称")
    private String regionName;

    public void setID(String ID) 
    {
        this.ID = ID;
    }

    public String getID() 
    {
        return ID;
    }
    public void setParentId(String parentId) 
    {
        this.parentId = parentId;
    }

    public String getParentId() 
    {
        return parentId;
    }
    public void setRegionName(String regionName) 
    {
        this.regionName = regionName;
    }

    public String getRegionName() 
    {
        return regionName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getID())
            .append("parentId", getParentId())
            .append("regionName", getRegionName())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
