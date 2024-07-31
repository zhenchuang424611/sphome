package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class DispatchListDto {
    private static final long serialVersionUID = 1L;

    /** 调度序号 */
    private Long dispatchId;

    /** 路口序号 */
    private Long crossNo;

    /** 优先级 */
    private Long level;

    /** 星期值 */
    private Long week;

    /** 月份值 */
    private Long month;

    /** 日期值 */
    private Long day;

    /** 使用的日计划 */
    private Long dayplanNo;

    public Long getDispatchId() {
        return dispatchId;
    }

    public void setDispatchId(Long dispatchId) {
        this.dispatchId = dispatchId;
    }

    public Long getCrossNo() {
        return crossNo;
    }

    public void setCrossNo(Long crossNo) {
        this.crossNo = crossNo;
    }

    public Long getLevel() {
        return level;
    }

    public void setLevel(Long level) {
        this.level = level;
    }

    public Long getWeek() {
        return week;
    }

    public void setWeek(Long week) {
        this.week = week;
    }

    public Long getMonth() {
        return month;
    }

    public void setMonth(Long month) {
        this.month = month;
    }

    public Long getDay() {
        return day;
    }

    public void setDay(Long day) {
        this.day = day;
    }

    public Long getDayplanNo() {
        return dayplanNo;
    }

    public void setDayplanNo(Long dayplanNo) {
        this.dayplanNo = dayplanNo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("dispatchId", getDispatchId())
            .append("crossNo", getCrossNo())
            .append("level", getLevel())
            .append("week", getWeek())
            .append("month", getMonth())
            .append("day", getDay())
            .append("dayplanNo", getDayplanNo())
            .toString();
    }
}
