package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

public class PlanListDto {
    private static final long serialVersionUID = 1L;

    /** 方案序号 */
    private Long planId;

    /** 方案所属路口序号，默认0 */
    private Long crossNo = Long.valueOf(0);

    /** 方案周期 */
    private Long cycleLen;

    /** 方案协调序号 */
    private Long coordNo;

    /** 方案相位差时间 */
    private Long offsetTime;

    /** 相位阶段链 */
    private Long[] phaseGroup = {
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,};

    /** 相位阶段时间链 */
    private Long[] groupTime = {
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,};

    /** 相位阶段出现类型 */
    private Long[] groupType = {
            16L, 16L, 16L, 16L, 16L, 16L, 16L, 16L,
            16L, 16L, 16L, 16L, 16L, 16L, 16L, 16L,};

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public Long getCrossNo() {
        return crossNo;
    }

    public void setCrossNo(Long crossNo) {
        this.crossNo = crossNo;
    }

    public Long getCycleLen() {
        return cycleLen;
    }

    public void setCycleLen(Long cycleLen) {
        this.cycleLen = cycleLen;
    }

    public Long getCoordNo() {
        return coordNo;
    }

    public void setCoordNo(Long coordNo) {
        this.coordNo = coordNo;
    }

    public Long getOffsetTime() {
        return offsetTime;
    }

    public void setOffsetTime(Long offsetTime) {
        this.offsetTime = offsetTime;
    }

    public Long[] getPhaseGroup() {
        return phaseGroup;
    }

    public void setPhaseGroup(Long[] phaseGroup) {
        this.phaseGroup = phaseGroup;
    }

    public Long[] getGroupTime() {
        return groupTime;
    }

    public void setGroupTime(Long[] groupTime) {
        this.groupTime = groupTime;
    }

    public Long[] getGroupType() {
        return groupType;
    }

    public void setGroupType(Long[] groupType) {
        this.groupType = groupType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("planId", getPlanId())
            .append("crossNo", getCrossNo())
            .append("cycleLen", getCycleLen())
            .append("coordNo", getCoordNo())
            .append("offsetTime", getOffsetTime())
            .append("phaseGroup", getPhaseGroup())
            .append("groupTime", getGroupTime())
            .append("groupType", getGroupType())
            .toString();
    }
}
