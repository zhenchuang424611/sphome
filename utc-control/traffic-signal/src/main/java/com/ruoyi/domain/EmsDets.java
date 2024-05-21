package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 ems_dets
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@ApiModel(value="【请填写功能名称】")
public class EmsDets extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 检测器编号 全局唯一，取值路口编号+2位顺序号 */
    private String id;

    /** 路口ID 全局唯一，12+5 */
    @Excel(name = "路口ID 全局唯一，12+5")
    @ApiModelProperty(value="路口ID 全局唯一，12+5")
    private String crossId;

    /** 距停车线距离。单位cm */
    @Excel(name = "距停车线距离。单位cm")
    @ApiModelProperty(value="距停车线距离。单位cm")
    private Long distance;

    /** 检测器对应请求相位 */
    @Excel(name = "检测器对应请求相位")
    @ApiModelProperty(value="检测器对应请求相位")
    private Long detPhase;

    /** 检测器类型 */
    @Excel(name = "检测器类型")
    @ApiModelProperty(value="检测器类型")
    private Long detType;

    /** 检测器方向 */
    @Excel(name = "检测器方向")
    @ApiModelProperty(value="检测器方向")
    private Long detDirection;

    /** 有效时间 */
    @Excel(name = "有效时间")
    @ApiModelProperty(value="有效时间")
    private Long availableTime;

    /** 检测器选项参数 */
    @Excel(name = "检测器选项参数")
    @ApiModelProperty(value="检测器选项参数")
    private Long detOption;

    /** 对应车道饱和流量 */
    @Excel(name = "对应车道饱和流量")
    @ApiModelProperty(value="对应车道饱和流量")
    private Long saturationFlow;

    /** 对应车道饱和占有率 */
    @Excel(name = "对应车道饱和占有率")
    @ApiModelProperty(value="对应车道饱和占有率")
    private Long occupancyRate;

    public void setCrossId(String crossId)
    {
        this.crossId = crossId;
    }

    public String getCrossId()
    {
        return crossId;
    }

    public void setDetPhase(Long detPhase)
    {
        this.detPhase = detPhase;
    }

    public Long getDetPhase()
    {
        return detPhase;
    }
    public void setDetType(Long detType)
    {
        this.detType = detType;
    }

    public Long getDetType()
    {
        return detType;
    }
    public void setDetDirection(Long detDirection)
    {
        this.detDirection = detDirection;
    }

    public Long getDetDirection()
    {
        return detDirection;
    }
    public void setAvailableTime(Long availableTime)
    {
        this.availableTime = availableTime;
    }

    public Long getAvailableTime()
    {
        return availableTime;
    }
    public void setDetOption(Long detOption)
    {
        this.detOption = detOption;
    }

    public Long getDetOption()
    {
        return detOption;
    }
    public void setSaturationFlow(Long saturationFlow)
    {
        this.saturationFlow = saturationFlow;
    }

    public Long getSaturationFlow()
    {
        return saturationFlow;
    }
    public void setOccupancyRate(Long occupancyRate)
    {
        this.occupancyRate = occupancyRate;
    }

    public Long getOccupancyRate()
    {
        return occupancyRate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Long getDistance() {
        return distance;
    }

    public void setDistance(Long distance) {
        this.distance = distance;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getId())
            .append("crossId", getCrossId())
            .append("DISTANCE", getDistance())
            .append("detPhase", getDetPhase())
            .append("detType", getDetType())
            .append("detDirection", getDetDirection())
            .append("availableTime", getAvailableTime())
            .append("detOption", getDetOption())
            .append("saturationFlow", getSaturationFlow())
            .append("occupancyRate", getOccupancyRate())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
