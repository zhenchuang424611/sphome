package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 utc_phase_lampgroup
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@ApiModel(value="【请填写功能名称】")
public class UtcPhaseLampgroup extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long lampgroupId;

    /** $column.columnComment */
    private Long phaseId;

    public void setLampgroupId(Long lampgroupId)
    {
        this.lampgroupId = lampgroupId;
    }

    public Long getLampgroupId()
    {
        return lampgroupId;
    }
    public void setPhaseId(Long phaseId)
    {
        this.phaseId = phaseId;
    }

    public Long getPhaseId()
    {
        return phaseId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("lampgroupId", getLampgroupId())
            .append("phaseId", getPhaseId())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
