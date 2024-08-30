package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Map;

public class ProtocolObject {
    private static final long serialVersionUID = 1L;

    /** 信号机版本 */
    private Long ver;

    /** 信号机ID字符型 */
    private String signalNo;

    /** 信号机ID数字型 */
    private Long signalId;

    /** 路口序号，默认为0 */
    private Long roadId;

    /** 请求帧序号 */
    private Long frameId;

    /** 信号机状态，0离线，9正常，其他异常 */
    private Long state;

    /** 信息对象 */
    private Map<String, Object> dataInfo;


    public Long getVer() {
        return ver;
    }

    public void setVer(Long ver) {
        this.ver = ver;
    }

    public String getSignalNo() {
        return signalNo;
    }

    public void setSignalNo(String signalNo) {
        this.signalNo = signalNo;
    }

    public Long getSignalId() {
        return signalId;
    }

    public void setSignalId(Long signalId) {
        this.signalId = signalId;
    }

    public Long getRoadId() {
        return roadId;
    }

    public void setRoadId(Long roadId) {
        this.roadId = roadId;
    }

    public Long getFrameId() {
        return frameId;
    }

    public void setFrameId(Long frameId) {
        this.frameId = frameId;
    }

    public Long getState() {
        return state;
    }

    public void setState(Long state) {
        this.state = state;
    }

    public Map<String, Object> getDataInfo() {
        return dataInfo;
    }

    public void setDataInfo(Map<String, Object> dataInfo) {
        this.dataInfo = dataInfo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("ver", getVer())
            .append("signalNo", getSignalNo())
            .append("signalId", getSignalId())
            .append("roadId", getRoadId()).append("ver", getVer())
            .append("signalNo", getSignalNo())
            .append("signalId", getSignalId())
            .append("roadId", getRoadId())
            .append("frameId", getFrameId())
            .append("state", getState())
            .append("dataInfo", getDataInfo())
            .toString();
    }
}
