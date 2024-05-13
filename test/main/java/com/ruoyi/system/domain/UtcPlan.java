package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 utc_plan
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public class UtcPlan extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 配时ID */
    private Long ID;

    /** 路口ID全局唯一  12+5 */
    @Excel(name = "路口ID全局唯一  12+5")
    private String crossId;

    /** 方案序号 */
    @Excel(name = "方案序号")
    private Long planNo;

    /** 周期 */
    @Excel(name = "周期")
    private Long cycleLen;

    /** 协调相位号 */
    @Excel(name = "协调相位号")
    private Long coordPhaseNo;

    /** 协调相位差 */
    @Excel(name = "协调相位差")
    private Long offSet;

    public void setID(Long ID) 
    {
        this.ID = ID;
    }

    public Long getID() 
    {
        return ID;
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
            .append("ID", getID())
            .append("crossId", getCrossId())
            .append("planNo", getPlanNo())
            .append("cycleLen", getCycleLen())
            .append("coordPhaseNo", getCoordPhaseNo())
            .append("offSet", getOffSet())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
