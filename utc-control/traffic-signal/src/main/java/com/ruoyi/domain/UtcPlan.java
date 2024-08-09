package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 日计划对象 utc_plan
 *
 * @author ruoyi
 * @date 2024-05-28
 */
@ApiModel(value="日计划")
public class UtcPlan extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    @Excel(name = "")
    @ApiModelProperty(value="")
    private Long crossId;

    /**  */
    private Long planId;

    /** 方案序号 */
    private Long planNo;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private String planName;

    public void setCrossId(Long crossId)
    {
        this.crossId = crossId;
    }

    public Long getCrossId()
    {
        return crossId;
    }
    public void setPlanId(Long planId)
    {
        this.planId = planId;
    }

    public Long getPlanId()
    {
        return planId;
    }

    public Long getPlanNo() {
        return planNo;
    }

    public void setPlanNo(Long planNo) {
        this.planNo = planNo;
    }

    public void setPlanName(String planName)
    {
        this.planName = planName;
    }

    public String getPlanName()
    {
        return planName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("crossId", getCrossId())
            .append("planId", getPlanId())
            .append("planNo", getPlanNo())
            .append("planName", getPlanName())
            .toString();
    }
}
