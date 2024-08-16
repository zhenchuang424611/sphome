package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 调度计划对象 utc_schedul_plan
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@ApiModel(value="调度计划")
public class UtcSchedulPlan extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 计划id */
    private Long id;

    /** 计划名称 */
    @Excel(name = "计划id")
    @ApiModelProperty(value="计划id")
    private Long planId;

    /** 信号机ID取值12位交通管理部门机构代码+5位数字 */
    @Excel(name = "信号机ID取值12位交通管理部门机构代码+5位数字")
    @ApiModelProperty(value="信号机ID取值12位交通管理部门机构代码+5位数字")
    private String crossId;

    /** 调度表序号1-128 */
    @Excel(name = "调度表序号1-128")
    @ApiModelProperty(value="调度表序号1-128")
    private Long scheduleNo;

    /** 调度表名称 */
    @Excel(name = "调度表名称")
    @ApiModelProperty(value="调度表名称")
    private String scheduleName;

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
    @ApiModelProperty(value = "时段id")
    private int timeType;

    /** 优先级 */
    @Excel(name = "优先级")
    @ApiModelProperty(value = "优先级")
    private int priority;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public String getCrossId() {
        return crossId;
    }

    public void setCrossId(String crossId) {
        this.crossId = crossId;
    }

    public Long getScheduleNo() {
        return scheduleNo;
    }

    public void setScheduleNo(Long scheduleNo) {
        this.scheduleNo = scheduleNo;
    }

    public String getScheduleName() {
        return scheduleName;
    }

    public void setScheduleName(String scheduleName) {
        this.scheduleName = scheduleName;
    }

    public Long getPlanMonth() {
        return planMonth;
    }

    public void setPlanMonth(Long planMonth) {
        this.planMonth = planMonth;
    }

    public Long getPlanWeek() {
        return planWeek;
    }

    public void setPlanWeek(Long planWeek) {
        this.planWeek = planWeek;
    }

    public Long getPlanDay() {
        return planDay;
    }

    public void setPlanDay(Long planDay) {
        this.planDay = planDay;
    }

    public int getTimeType() {
        return timeType;
    }

    public void setTimeType(int timeType) {
        this.timeType = timeType;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getId())
            .append("planId", getPlanId())
            .append("crossId", getCrossId())
            .append("scheduleNo", getScheduleNo())
            .append("scheduleName", getScheduleName())
            .append("planMonth", getPlanMonth())
            .append("planWeek", getPlanWeek())
            .append("planDay", getPlanDay())
            .append("timeType", getTimeType())
            .append("priority", getPriority())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
