package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class MessageQueryObject {
    private static final long serialVersionUID = 1L;

    /** 版本号 */
    private Long ver;

    /** 信号机No */
    private String signalNo;

    /** 信号机Id */
    private String signalId;

    /** 路口id */
    private Long roadId;

    /** 帧格式 */
    private Long frameId;

    /** 状态 */
    private Long state;

    /** 包体dataInfo */
    private MessageQueryDataInfoDto dataInfo;

    /** 数据类型 */
    private Long dataType;

    /** 消息描述 */
    private String replys;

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

    public String getSignalId() {
        return signalId;
    }

    public void setSignalId(String signalId) {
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

    public MessageQueryDataInfoDto getDataInfo() {
        return dataInfo;
    }

    public void setDataInfo(MessageQueryDataInfoDto dataInfo) {
        this.dataInfo = dataInfo;
    }

    public Long getDataType() {
        return dataType;
    }

    public void setDataType(Long dataType) {
        this.dataType = dataType;
    }

    public String getReplys() {
        return replys;
    }

    public void setReplys(String replys) {
        this.replys = replys;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("ver", getVer())
                .append("signalNo", getSignalNo())
                .append("signalId", getSignalId())
                .append("roadId", getRoadId())
                .append("frameId", getFrameId())
                .append("state", getState())
                .append("dataInfo", getDataInfo())
                .append("dataType", getDataType())
                .append("replys", getReplys())
                .toString();
    }
}
