package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class MessageQueryDataInfoDto {
    private static final long serialVersionUID = 1L;

    /** 国际日期 */
    private String nationalDate;

    /** 本地日期 */
    private String localDate;

    /** 控制路口数量 */
    private Long crossNo;

    /** 运行模式 */
    private Long runModel;

    /** 方案No */
    private Long planNo;

    /** 方案阶段No */
    private Long phasegroupNo;

    public String getNationalDate() {
        return nationalDate;
    }

    public void setNationalDate(String nationalDate) {
        this.nationalDate = nationalDate;
    }

    public String getLocalDate() {
        return localDate;
    }

    public void setLocalDate(String localDate) {
        this.localDate = localDate;
    }

    public Long getCrossNo() {
        return crossNo;
    }

    public void setCrossNo(Long crossNo) {
        this.crossNo = crossNo;
    }

    public Long getRunModel() {
        return runModel;
    }

    public void setRunModel(Long runModel) {
        this.runModel = runModel;
    }

    public Long getPlanNo() {
        return planNo;
    }

    public void setPlanNo(Long planNo) {
        this.planNo = planNo;
    }

    public Long getPhasegroupNo() {
        return phasegroupNo;
    }

    public void setPhasegroupNo(Long phasegroupNo) {
        this.phasegroupNo = phasegroupNo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("nationalDate", getNationalDate())
            .append("localDate", getLocalDate())
            .append("crossNo", getCrossNo())
            .append("runModel", getRunModel())
            .append("planNo", getPlanNo())
            .append("phasegroupNo", getPhasegroupNo())
            .toString();
    }
}
