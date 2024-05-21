package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 utc_schedul_plan
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@ApiModel(value="【请填写功能名称】")
public class UtcSchedulPlan extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 计划id */
    private Long id;

    /** 计划名称 */
    @Excel(name = "计划名称")
    @ApiModelProperty(value="计划名称")
    private String planName;

    /** 信号机ID取值12位交通管理部门机构代码+5位数字 */
    @Excel(name = "信号机ID取值12位交通管理部门机构代码+5位数字")
    @ApiModelProperty(value="信号机ID取值12位交通管理部门机构代码+5位数字")
    private Long signalId;

    /** 计划月份 */
    @Excel(name = "计划月份")
    @ApiModelProperty(value="计划月份")
    private Long planMonth;

    /** 计划周 */
    @Excel(name = "计划周")
    @ApiModelProperty(value="计划周")
    private Long planWeek;

    /** 计划日 */
    @Excel(name = "计划日")
    @ApiModelProperty(value="计划日")
    private Long planDay;

    /** 时段id */
    @Excel(name = "时段id")
    @ApiModelProperty(value="时段id")
    private Long intervalId;

    /** 调度计划号 */
    @Excel(name = "调度计划号")
    @ApiModelProperty(value="调度计划号")
    private Long schedulNo;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPlanName(String planName)
    {
        this.planName = planName;
    }

    public String getPlanName()
    {
        return planName;
    }
    public void setSignalId(Long signalId)
    {
        this.signalId = signalId;
    }

    public Long getSignalId()
    {
        return signalId;
    }
    public void setPlanMonth(Long planMonth)
    {
        this.planMonth = planMonth;
    }

    public Long getPlanMonth()
    {
        return planMonth;
    }
    public void setPlanWeek(Long planWeek)
    {
        this.planWeek = planWeek;
    }

    public Long getPlanWeek()
    {
        return planWeek;
    }
    public void setPlanDay(Long planDay)
    {
        this.planDay = planDay;
    }

    public Long getPlanDay()
    {
        return planDay;
    }
    public void setIntervalId(Long intervalId)
    {
        this.intervalId = intervalId;
    }

    public Long getIntervalId()
    {
        return intervalId;
    }
    public void setSchedulNo(Long schedulNo)
    {
        this.schedulNo = schedulNo;
    }

    public Long getSchedulNo()
    {
        return schedulNo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getId())
            .append("planName", getPlanName())
            .append("signalId", getSignalId())
            .append("planMonth", getPlanMonth())
            .append("planWeek", getPlanWeek())
            .append("planDay", getPlanDay())
            .append("intervalId", getIntervalId())
            .append("schedulNo", getSchedulNo())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
