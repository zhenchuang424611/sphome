package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 utc_plan
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@ApiModel(value="【请填写功能名称】")
public class UtcPlan extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 配时ID */
    private Long id;

    /** 路口ID全局唯一  12+5 */
    @Excel(name = "路口ID全局唯一  12+5")
    @ApiModelProperty(value="路口ID全局唯一  12+5")
    private String crossId;

    /** 方案序号 */
    @Excel(name = "方案序号")
    @ApiModelProperty(value="方案序号")
    private Long planNo;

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
    public void setPlanNo(Long planNo)
    {
        this.planNo = planNo;
    }

    public Long getPlanNo()
    {
        return planNo;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getId())
            .append("crossId", getCrossId())
            .append("planNo", getPlanNo())
            .append("cycleLen", getCycleLen())
            .append("coordPhaseNo", getCoordPhaseNo())
            .append("offSet", getOffSet())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
