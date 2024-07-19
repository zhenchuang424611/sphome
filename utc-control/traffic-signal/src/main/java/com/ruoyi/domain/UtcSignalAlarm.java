package com.ruoyi.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 信号机报警记录对象 utc_signal_alarm
 *
 * @author ruoyi
 * @date 2024-07-19
 */
@ApiModel(value="信号机报警记录")
public class UtcSignalAlarm extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 报警记录ID */
    private Long id;

    /** 信号机ID */
    @Excel(name = "信号机ID")
    @ApiModelProperty(value="信号机ID")
    private Long controllerId;

    /** 信号机ID码 */
    @Excel(name = "信号机ID码")
    @ApiModelProperty(value="信号机ID码")
    private Long controllerCode;

    /** 信号机IP */
    @Excel(name = "信号机IP")
    @ApiModelProperty(value="信号机IP")
    private String controllerIp;

    /** 报警摘要 */
    @Excel(name = "报警摘要")
    @ApiModelProperty(value="报警摘要")
    private String signalAlarm;

    /** 上报时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "上报时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value="上报时间")
    private Date reportTime;

    /** 报警原因 */
    @Excel(name = "报警原因")
    @ApiModelProperty(value="报警原因")
    private String alarmReason;

    /** 处理结果 */
    @Excel(name = "处理结果")
    @ApiModelProperty(value="处理结果")
    private String dealResult;

    /** 处理人 */
    @Excel(name = "处理人")
    @ApiModelProperty(value="处理人")
    private String dealMan;

    /** 处理时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "处理时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value="处理时间")
    private Date handleTime;

    /** 报警来源 0系统 1人工 */
    @Excel(name = "报警来源 0系统 1人工")
    @ApiModelProperty(value="报警来源 0系统 1人工")
    private Long alarmFrom;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setControllerId(Long controllerId)
    {
        this.controllerId = controllerId;
    }

    public Long getControllerId()
    {
        return controllerId;
    }
    public void setControllerCode(Long controllerCode)
    {
        this.controllerCode = controllerCode;
    }

    public Long getControllerCode()
    {
        return controllerCode;
    }
    public void setControllerIp(String controllerIp)
    {
        this.controllerIp = controllerIp;
    }

    public String getControllerIp()
    {
        return controllerIp;
    }
    public void setSignalAlarm(String signalAlarm)
    {
        this.signalAlarm = signalAlarm;
    }

    public String getSignalAlarm()
    {
        return signalAlarm;
    }
    public void setReportTime(Date reportTime)
    {
        this.reportTime = reportTime;
    }

    public Date getReportTime()
    {
        return reportTime;
    }
    public void setAlarmReason(String alarmReason)
    {
        this.alarmReason = alarmReason;
    }

    public String getAlarmReason()
    {
        return alarmReason;
    }
    public void setDealResult(String dealResult)
    {
        this.dealResult = dealResult;
    }

    public String getDealResult()
    {
        return dealResult;
    }
    public void setDealMan(String dealMan)
    {
        this.dealMan = dealMan;
    }

    public String getDealMan()
    {
        return dealMan;
    }
    public void setHandleTime(Date handleTime)
    {
        this.handleTime = handleTime;
    }

    public Date getHandleTime()
    {
        return handleTime;
    }
    public void setAlarmFrom(Long alarmFrom)
    {
        this.alarmFrom = alarmFrom;
    }

    public Long getAlarmFrom()
    {
        return alarmFrom;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("controllerId", getControllerId())
            .append("controllerCode", getControllerCode())
            .append("controllerIp", getControllerIp())
            .append("signalAlarm", getSignalAlarm())
            .append("reportTime", getReportTime())
            .append("alarmReason", getAlarmReason())
            .append("dealResult", getDealResult())
            .append("dealMan", getDealMan())
            .append("handleTime", getHandleTime())
            .append("alarmFrom", getAlarmFrom())
            .append("updateTime", getUpdateTime())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .toString();
    }
}
