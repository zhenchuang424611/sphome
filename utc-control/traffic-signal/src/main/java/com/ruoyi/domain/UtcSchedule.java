package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 utc_schedule
 *
 * @author ruoyi
 * @date 2024-06-04
 */
@ApiModel(value="【请填写功能名称】")
public class UtcSchedule extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private String crossId;

    /** $column.columnComment */
    private Long scheduleId;

    /** 调度计划序号，1-128 */
    private Long scheduleNo;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private String scheduleName;

    public void setCrossId(String crossId)
    {
        this.crossId = crossId;
    }

    public String getCrossId()
    {
        return crossId;
    }
    public void setScheduleId(Long scheduleId)
    {
        this.scheduleId = scheduleId;
    }

    public Long getScheduleId()
    {
        return scheduleId;
    }

    public Long getScheduleNo() {
        return scheduleNo;
    }

    public void setScheduleNo(Long scheduleNo) {
        this.scheduleNo = scheduleNo;
    }

    public void setScheduleName(String scheduleName)
    {
        this.scheduleName = scheduleName;
    }

    public String getScheduleName()
    {
        return scheduleName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("crossId", getCrossId())
            .append("scheduleId", getScheduleId())
            .append("scheduleNo", getScheduleNo())
            .append("scheduleName", getScheduleName())
            .toString();
    }
}
