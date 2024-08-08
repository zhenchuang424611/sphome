package com.ruoyi.domain;

import io.swagger.annotations.ApiModel;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

@ApiModel(value = "通讯所需相位对象")
public class PhaseInfoDto {
    private static final long serialVersionUID = 1L;

    /** 相位名 */
    private String phaseName;

    /** 相位id */
//    private Long phaseId;

    /** 灯组信息，详见国标灯组定义 */
    private Long[] phaseLight = {0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L};

    /** 失去路权过渡灯色 */
    private LightInfoDto clearTrans1;
    private LightInfoDto clearTrans2;
    private LightInfoDto clearTrans3;

    /** 获得路权过渡灯色 */
    private LightInfoDto enterTrans1;
    private LightInfoDto enterTrans2;
    private LightInfoDto enterTrans3;

    /** 开机获得路权过渡灯色 */
    private LightInfoDto startEnter1;
    private LightInfoDto startEnter2;
    private LightInfoDto startEnter3;

    /** 开机失去路权过渡灯色 */
    private LightInfoDto startClear1;
    private LightInfoDto startClear2;
    private LightInfoDto startClear3;

    /** 最小绿时间 */
    private Long minGreen;

    /** 最大绿时间 */
    private Long maxGreen1;
    private Long maxGreen2;

    /** 延长绿时间 */
    private Long delayGreen;

    /** 相位需求 */
    private Object demand;

    public String getPhaseName() {
        return phaseName;
    }

    public void setPhaseName(String phaseName) {
        this.phaseName = phaseName;
    }


//    public Long getPhaseId() {
//        return phaseId;
//    }
//
//    public void setPhaseId(Long phaseId) {
//        this.phaseId = phaseId;
//    }

    public Long[] getPhaseLight() {
        return phaseLight;
    }

    public void setPhaseLight(Long[] phaseLight) {
        this.phaseLight = phaseLight;
    }

    public LightInfoDto getClearTrans1() {
        return clearTrans1;
    }

    public void setClearTrans1(LightInfoDto clearTrans1) {
        this.clearTrans1 = clearTrans1;
    }

    public LightInfoDto getClearTrans2() {
        return clearTrans2;
    }

    public void setClearTrans2(LightInfoDto clearTrans2) {
        this.clearTrans2 = clearTrans2;
    }

    public LightInfoDto getClearTrans3() {
        return clearTrans3;
    }

    public void setClearTrans3(LightInfoDto clearTrans3) {
        this.clearTrans3 = clearTrans3;
    }

    public LightInfoDto getEnterTrans1() {
        return enterTrans1;
    }

    public void setEnterTrans1(LightInfoDto enterTrans1) {
        this.enterTrans1 = enterTrans1;
    }

    public LightInfoDto getEnterTrans2() {
        return enterTrans2;
    }

    public void setEnterTrans2(LightInfoDto enterTrans2) {
        this.enterTrans2 = enterTrans2;
    }

    public LightInfoDto getEnterTrans3() {
        return enterTrans3;
    }

    public void setEnterTrans3(LightInfoDto enterTrans3) {
        this.enterTrans3 = enterTrans3;
    }

    public LightInfoDto getStartEnter1() {
        return startEnter1;
    }

    public void setStartEnter1(LightInfoDto startEnter1) {
        this.startEnter1 = startEnter1;
    }

    public LightInfoDto getStartEnter2() {
        return startEnter2;
    }

    public void setStartEnter2(LightInfoDto startEnter2) {
        this.startEnter2 = startEnter2;
    }

    public LightInfoDto getStartEnter3() {
        return startEnter3;
    }

    public void setStartEnter3(LightInfoDto startEnter3) {
        this.startEnter3 = startEnter3;
    }

    public LightInfoDto getStartClear1() {
        return startClear1;
    }

    public void setStartClear1(LightInfoDto startClear1) {
        this.startClear1 = startClear1;
    }

    public LightInfoDto getStartClear2() {
        return startClear2;
    }

    public void setStartClear2(LightInfoDto startClear2) {
        this.startClear2 = startClear2;
    }

    public LightInfoDto getStartClear3() {
        return startClear3;
    }

    public void setStartClear3(LightInfoDto startClear3) {
        this.startClear3 = startClear3;
    }

    public Long getMinGreen() {
        return minGreen;
    }

    public void setMinGreen(Long minGreen) {
        this.minGreen = minGreen;
    }

    public Long getMaxGreen1() {
        return maxGreen1;
    }

    public void setMaxGreen1(Long maxGreen1) {
        this.maxGreen1 = maxGreen1;
    }

    public Long getMaxGreen2() {
        return maxGreen2;
    }

    public void setMaxGreen2(Long maxGreen2) {
        this.maxGreen2 = maxGreen2;
    }

    public Long getDelayGreen() {
        return delayGreen;
    }

    public void setDelayGreen(Long delayGreen) {
        this.delayGreen = delayGreen;
    }

    public Object getDemand() {
        return demand;
    }

    public void setDemand(Object demand) {
        this.demand = demand;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("phaseName", getPhaseName())
                .append("phaseLight", getPhaseLight())
                .append("clearTrans1", getClearTrans1())
                .append("clearTrans2", getClearTrans2())
                .append("clearTrans3", getClearTrans3())
                .append("enterTrans1", getEnterTrans1())
                .append("enterTrans2", getEnterTrans2())
                .append("enterTrans3", getEnterTrans3())
                .append("startEnter1", getStartEnter1())
                .append("startEnter2", getStartEnter2())
                .append("startEnter3", getStartEnter3())
                .append("startClear1", getStartClear1())
                .append("startClear2", getStartClear2())
                .append("startClear3", getStartClear3())
                .append("minGreen", getMinGreen())
                .append("maxGreen1", getMaxGreen1())
                .append("maxGreen2", getMaxGreen2())
                .append("delayGreen", getDelayGreen())
                .append("demand", getDemand())
                .toString();
    }
}
