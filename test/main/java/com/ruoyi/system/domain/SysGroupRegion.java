package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 sys_group_region
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public class SysGroupRegion extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 区域ID全局唯一，6+3+3 */
    private String regionId;

    /** $column.columnComment */
    private Long groupId;

    public void setRegionId(String regionId) 
    {
        this.regionId = regionId;
    }

    public String getRegionId() 
    {
        return regionId;
    }
    public void setGroupId(Long groupId) 
    {
        this.groupId = groupId;
    }

    public Long getGroupId() 
    {
        return groupId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("regionId", getRegionId())
            .append("groupId", getGroupId())
            .toString();
    }
}
