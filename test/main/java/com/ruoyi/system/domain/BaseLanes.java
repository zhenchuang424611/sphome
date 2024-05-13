package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 base_lanes
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public class BaseLanes extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long ID;

    /** 路口ID编码12+5 */
    @Excel(name = "路口ID编码12+5")
    private String crossId;

    /** 车道序号 */
    @Excel(name = "车道序号")
    private Long laneNo;

    /** 进口车道所在的方向 取系统代码表 */
    @Excel(name = "进口车道所在的方向 取系统代码表")
    private String DIRECTION;

    /** 车道属性 取系统代码表 */
    @Excel(name = "车道属性 取系统代码表")
    private String ATTRIBUTE;

    /** 车道交通流向 取系统代码表 */
    @Excel(name = "车道交通流向 取系统代码表")
    private String MOVEMENT;

    /** 车道特性 取系统代码表 */
    @Excel(name = "车道特性 取系统代码表")
    private String FEATURE;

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
    public void setLaneNo(Long laneNo) 
    {
        this.laneNo = laneNo;
    }

    public Long getLaneNo() 
    {
        return laneNo;
    }
    public void setDIRECTION(String DIRECTION) 
    {
        this.DIRECTION = DIRECTION;
    }

    public String getDIRECTION() 
    {
        return DIRECTION;
    }
    public void setATTRIBUTE(String ATTRIBUTE) 
    {
        this.ATTRIBUTE = ATTRIBUTE;
    }

    public String getATTRIBUTE() 
    {
        return ATTRIBUTE;
    }
    public void setMOVEMENT(String MOVEMENT) 
    {
        this.MOVEMENT = MOVEMENT;
    }

    public String getMOVEMENT() 
    {
        return MOVEMENT;
    }
    public void setFEATURE(String FEATURE) 
    {
        this.FEATURE = FEATURE;
    }

    public String getFEATURE() 
    {
        return FEATURE;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getID())
            .append("crossId", getCrossId())
            .append("laneNo", getLaneNo())
            .append("DIRECTION", getDIRECTION())
            .append("ATTRIBUTE", getATTRIBUTE())
            .append("MOVEMENT", getMOVEMENT())
            .append("FEATURE", getFEATURE())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
