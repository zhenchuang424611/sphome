package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Map;

public class MessageObject {
    private static final long serialVersionUID = 1L;

    /** 信号机ID数字型 */
//    private Long signalNo;
    private String signalNo;

    /** 请求帧序号 */
    private Long frameId = 255L;

    /** 数据类型 */
    private Long dataType;

    /** 数据信息 */
    private Map<String, Object> dataInfo;

//    public Long getSignalNo() {
//        return signalNo;
//    }
//
//    public void setSignalNo(Long signalNo) {
//        this.signalNo = signalNo;
//    }


    public String getSignalNo() {
        return signalNo;
    }

    public void setSignalNo(String signalNo) {
        this.signalNo = signalNo;
    }

    public Long getFrameId() {
        return frameId;
    }

    public void setFrameId(Long frameId) {
        this.frameId = frameId;
    }

    public Long getDataType() {
        return dataType;
    }

    public void setDataType(Long dataType) {
        this.dataType = dataType;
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
            .append("signalNo", getSignalNo())
            .append("frameId", getFrameId())
            .append("dataType", getDataType())
            .append("dataInfo", getDataInfo())
            .toString();
    }
}
