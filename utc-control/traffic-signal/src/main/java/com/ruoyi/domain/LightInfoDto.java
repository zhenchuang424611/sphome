package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class LightInfoDto {
    private static final long serialVersionUID = 1L;

    /** 灯色类型 */
    private Long lightStatus = Long.valueOf(0);

    /** 灯色时间 */
    private Long lightTime = Long.valueOf(0);

    public Long getLightStatus() {
        return lightStatus;
    }

    public void setLightStatus(Long lightStatus) {
        this.lightStatus = lightStatus;
    }

    public Long getLightTime() {
        return lightTime;
    }

    public void setLightTime(Long lightTime) {
        this.lightTime = lightTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("lightStatus", getLightStatus())
            .append("lightTime", getLightTime())
            .toString();
    }
}
