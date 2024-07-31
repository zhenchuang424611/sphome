package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

public class GroupConfigDto {
    private static final long serialVersionUID = 1L;

    /** 阶段序号 */
    private Long groupId;

    /** 阶段中的相位 */
    private List<Long> groupPhase;

    /** 晚启动时间 */
    private List<Long> laterTime;

    /** 早结束时间 */
    private List<Long> earlyTime;

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public List<Long> getGroupPhase() {
        return groupPhase;
    }

    public void setGroupPhase(List<Long> groupPhase) {
        this.groupPhase = groupPhase;
    }

    public List<Long> getLaterTime() {
        return laterTime;
    }

    public void setLaterTime(List<Long> laterTime) {
        this.laterTime = laterTime;
    }

    public List<Long> getEarlyTime() {
        return earlyTime;
    }

    public void setEarlyTime(List<Long> earlyTime) {
        this.earlyTime = earlyTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("groupId", getGroupId())
            .append("groupPhase", getGroupPhase())
            .append("laterTime", getLaterTime())
            .append("earlyTime", getEarlyTime())
            .toString();
    }
}
