package com.ruoyi.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

import java.util.Date;

/**
 * 日计划与方案关系对象 utc_plan_scheme
 *
 * @author ruoyi
 * @date 2024-05-28
 */
@ApiModel(value="日计划与方案关系")
public class UtcPlanScheme extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @Excel(name = "主键ID")
    @ApiModelProperty(value="主键ID")
    private Long id;

    /** 路口id */
    @Excel(name = "路口id")
    @ApiModelProperty(value="路口id")
    private Long crossId;

    /** 方案名称 */
    @Excel(name = "方案名称")
    @ApiModelProperty(value="方案名称")
    private String schemeName;

    /** 开始时间相较0点偏移分钟数 */
    @Excel(name = "开始时间相较0点偏移分钟数")
    @ApiModelProperty(value="开始时间相较0点偏移分钟数")
    private String startTime;

    /** 运行模式 */
    @Excel(name = "运行模式")
    @ApiModelProperty(value="运行模式")
    private Long operatingMode;

    /** 方案id */
    @Excel(name = "方案id")
    @ApiModelProperty(value="方案id")
    private Long schemeId;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Long planId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCrossId(Long crossId)
    {
        this.crossId = crossId;
    }

    public Long getCrossId()
    {
        return crossId;
    }

    public String getSchemeName() {
        return schemeName;
    }

    public void setSchemeName(String schemeName) {
        this.schemeName = schemeName;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public void setOperatingMode(Long operatingMode) {
        this.operatingMode = operatingMode;
    }

    public Long getOperatingMode()
    {
        return operatingMode;
    }
    public void setSchemeId(Long schemeId)
    {
        this.schemeId = schemeId;
    }

    public Long getSchemeId()
    {
        return schemeId;
    }
    public void setPlanId(Long planId)
    {
        this.planId = planId;
    }

    public Long getPlanId()
    {
        return planId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("crossId", getCrossId())
            .append("schemeName", getSchemeName())
            .append("startTime", getStartTime())
            .append("operatingMode", getOperatingMode())
            .append("schemeId", getSchemeId())
            .append("planId", getPlanId())
            .toString();
    }
}
