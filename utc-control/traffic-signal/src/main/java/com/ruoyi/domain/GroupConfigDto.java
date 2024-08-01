package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

public class GroupConfigDto {
    private static final long serialVersionUID = 1L;

    /** 阶段序号 */
    private Long groupId;

    /** 阶段中的相位 */
    private Long[] groupPhase = {0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L};

    /** 晚启动时间 */
    private Long[] laterTime = {
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L};

    /** 早结束时间 */
    private Long[] earlyTime = {
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L,
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L};

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public Long[] getGroupPhase() {
        return groupPhase;
    }

    public void setGroupPhase(Long[] groupPhase) {
        this.groupPhase = groupPhase;
    }

    public Long[] getLaterTime() {
        return laterTime;
    }

    public void setLaterTime(Long[] laterTime) {
        this.laterTime = laterTime;
    }

    public Long[] getEarlyTime() {
        return earlyTime;
    }

    public void setEarlyTime(Long[] earlyTime) {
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
