package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

public class DayPlanListDto {
    private static final long serialVersionUID = 1L;

    /** 日计划序号 */
    private Long dayId;

    /** 日计划路口序号 */
    private Long crossNo;

    /** 时段开始时间链 */
    private List<Long> planStar;

    /** 时段执行方案链 */
    private List<Long> planNum;

    /** 时段运行模式链 */
    private List<Long> planType;

    public Long getDayId() {
        return dayId;
    }

    public void setDayId(Long dayId) {
        this.dayId = dayId;
    }

    public Long getCrossNo() {
        return crossNo;
    }

    public void setCrossNo(Long crossNo) {
        this.crossNo = crossNo;
    }

    public List<Long> getPlanStar() {
        return planStar;
    }

    public void setPlanStar(List<Long> planStar) {
        this.planStar = planStar;
    }

    public List<Long> getPlanNum() {
        return planNum;
    }

    public void setPlanNum(List<Long> planNum) {
        this.planNum = planNum;
    }

    public List<Long> getPlanType() {
        return planType;
    }

    public void setPlanType(List<Long> planType) {
        this.planType = planType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("dayId", getDayId())
            .append("crossNo", getCrossNo())
            .append("planStar", getPlanStar())
            .append("planNum", getPlanNum())
            .append("planType", getPlanType())
            .toString();
    }
}
