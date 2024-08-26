package com.ruoyi.domain;

import io.swagger.annotations.Api;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 greenwave_detail
 *
 * @author ruoyi
 * @date 2024-08-21
 */
@ApiModel(value="【请填写功能名称】")
public class GreenwaveDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Long greenwaveId;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Long crossId;

    /** 路口相对序号 */
    @Excel(name = "路口相对序号")
    @ApiModelProperty(value="路口相对序号")
    private Long crossSn;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Long corTime;

    /** 绿波阶段号 */
    @Excel(name = "绿波阶段号")
    @ApiModelProperty(value="绿波阶段号")
    private Long stageId;

    /** 绿波方案号 */
    @Excel(name = "绿波方案号")
    @ApiModelProperty(value="绿波方案号")
    private Long schemeId;

    /** 绿波日计划号 */
    @Excel(name = "绿波日计划号")
    @ApiModelProperty(value="绿波日计划号")
    private Long planId;

    /** 绿波调度计划号 */
    @Excel(name = "绿波调度计划号")
    @ApiModelProperty(value="绿波调度计划号")
    private Long scheduleId;

    /** 与xx对应的渠化信息 */
    @ApiModelProperty(value="与xx对应的渠化信息")
    private String channelization;

    public void setGreenwaveId(Long greenwaveId)
    {
        this.greenwaveId = greenwaveId;
    }

    public Long getGreenwaveId()
    {
        return greenwaveId;
    }
    public void setCrossId(Long crossId)
    {
        this.crossId = crossId;
    }

    public Long getCrossId()
    {
        return crossId;
    }
    public void setCrossSn(Long crossSn)
    {
        this.crossSn = crossSn;
    }

    public Long getCrossSn()
    {
        return crossSn;
    }
    public void setCorTime(Long corTime)
    {
        this.corTime = corTime;
    }

    public Long getCorTime()
    {
        return corTime;
    }

    public Long getStageId() {
        return stageId;
    }

    public void setStageId(Long stageId) {
        this.stageId = stageId;
    }

    public Long getSchemeId() {
        return schemeId;
    }

    public void setSchemeId(Long schemeId) {
        this.schemeId = schemeId;
    }

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public Long getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(Long scheduleId) {
        this.scheduleId = scheduleId;
    }

    public String getChannelization() {
        return channelization;
    }

    public void setChannelization(String channelization) {
        this.channelization = channelization;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("greenwaveId", getGreenwaveId())
            .append("crossId", getCrossId())
            .append("crossSn", getCrossSn())
            .append("corTime", getCorTime())
            .append("stageId", getStageId())
            .append("schemeId", getSchemeId())
            .append("planId", getPlanId())
            .append("scheduleId", getScheduleId())
            .append("channelization", getChannelization())
            .toString();
    }
}
