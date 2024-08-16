package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 配时方案对象 utc_plan
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@ApiModel(value="配时方案")
public class UtcScheme extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 配时ID */
    private Long id;

    /** 路口ID全局唯一  12+5 */
    @Excel(name = "路口ID全局唯一  12+5")
    @ApiModelProperty(value="路口ID全局唯一  12+5")
    private String crossId;

    /** 方案名称 */
    @Excel(name = "方案名称")
    @ApiModelProperty(value="方案名称")
    private String schemeName;

    /** 方案序号 */
    @Excel(name = "方案序号")
    @ApiModelProperty(value="方案序号")
    private Long schemeNo;

    /** 周期 */
    @Excel(name = "周期")
    @ApiModelProperty(value="周期")
    private Long cycleLen;

    /** 协调相位号 */
    @Excel(name = "协调相位号")
    @ApiModelProperty(value="协调相位号")
    private Long coordPhaseNo;

    /** 协调相位差 */
    @Excel(name = "协调相位差")
    @ApiModelProperty(value="协调相位差")
    private Long offSet;

    /** 渠化信息 */
    @Excel(name = "渠化信息")
    @ApiModelProperty(value="渠化信息")
    private String channelization;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCrossId(String crossId)
    {
        this.crossId = crossId;
    }

    public String getCrossId()
    {
        return crossId;
    }

    public String getSchemeName() {
        return schemeName;
    }

    public void setSchemeName(String schemeName) {
        this.schemeName = schemeName;
    }

    public Long getSchemeNo() {
        return schemeNo;
    }

    public void setSchemeNo(Long schemeNo) {
        this.schemeNo = schemeNo;
    }

    public void setCycleLen(Long cycleLen)
    {
        this.cycleLen = cycleLen;
    }

    public Long getCycleLen()
    {
        return cycleLen;
    }
    public void setCoordPhaseNo(Long coordPhaseNo)
    {
        this.coordPhaseNo = coordPhaseNo;
    }

    public Long getCoordPhaseNo()
    {
        return coordPhaseNo;
    }
    public void setOffSet(Long offSet)
    {
        this.offSet = offSet;
    }

    public Long getOffSet()
    {
        return offSet;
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
            .append("ID", getId())
            .append("crossId", getCrossId())
            .append("schemeName", getSchemeName())
            .append("schemeNo", getSchemeNo())
            .append("cycleLen", getCycleLen())
            .append("coordPhaseNo", getCoordPhaseNo())
            .append("offSet", getOffSet())
            .append("channelization", getChannelization())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
