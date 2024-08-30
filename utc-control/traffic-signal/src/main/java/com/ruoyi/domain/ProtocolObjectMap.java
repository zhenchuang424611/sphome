package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class ProtocolObjectMap {
    private static final long serialVersionUID = 1L;

    private ProtocolObject phaseObject;

    private ProtocolObject stageObject;

    private ProtocolObject schemeObject;

    private ProtocolObject planObject;

    private ProtocolObject scheduleObject;

    public ProtocolObject getPhaseObject() {
        return phaseObject;
    }

    public void setPhaseObject(ProtocolObject phaseObject) {
        this.phaseObject = phaseObject;
    }

    public ProtocolObject getStageObject() {
        return stageObject;
    }

    public void setStageObject(ProtocolObject stageObject) {
        this.stageObject = stageObject;
    }

    public ProtocolObject getSchemeObject() {
        return schemeObject;
    }

    public void setSchemeObject(ProtocolObject schemeObject) {
        this.schemeObject = schemeObject;
    }

    public ProtocolObject getPlanObject() {
        return planObject;
    }

    public void setPlanObject(ProtocolObject planObject) {
        this.planObject = planObject;
    }

    public ProtocolObject getScheduleObject() {
        return scheduleObject;
    }

    public void setScheduleObject(ProtocolObject scheduleObject) {
        this.scheduleObject = scheduleObject;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("phaseObject", getPhaseObject())
            .append("stageObject", getStageObject())
            .append("schemeObject", getSchemeObject())
            .append("planObject", getPlanObject())
            .append("scheduleObject", getScheduleObject())
            .toString();
    }
}
