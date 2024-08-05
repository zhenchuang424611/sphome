package com.ruoyi.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

@ApiModel(value="路口以及信号机信息")
public class CrossSignalDto {
    private static final long serialVersionUID = 1L;

    /** 路口id */
    @ApiModelProperty(value="路口id")
    private Long crossId;

    /** 信号机id，由IP地址转换 */
    @ApiModelProperty(value="信号机id，由IP地址转换")
    private Long signalNo;

    public Long getCrossId() {
        return crossId;
    }

    public void setCrossId(Long crossId) {
        this.crossId = crossId;
    }

    public Long getSignalNo() {
        return signalNo;
    }

    public void setSignalNo(Long signalNo) {
        this.signalNo = signalNo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("crossId", getCrossId())
                .append("signalNo", getSignalNo())
                .toString();
    }
}
