package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 utc_stage
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public class UtcStage extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 阶段ID */
    private Long ID;

    /** 路口ID全局唯一 12+5 */
    @Excel(name = "路口ID全局唯一 12+5")
    private String crossId;

    /** 阶段名称 */
    @Excel(name = "阶段名称")
    private String stageNam;

    /** 特征 */
    @Excel(name = "特征")
    private String FEATURE;

    /** 绿灯时间 */
    @Excel(name = "绿灯时间")
    private Long GREEN;

    /** 红黄时间 */
    @Excel(name = "红黄时间")
    private Long redYellow;

    /** 黄灯时间 */
    @Excel(name = "黄灯时间")
    private Long YELLOW;

    /** 全红时间 */
    @Excel(name = "全红时间")
    private Long allRed;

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
    public void setStageNam(String stageNam) 
    {
        this.stageNam = stageNam;
    }

    public String getStageNam() 
    {
        return stageNam;
    }
    public void setFEATURE(String FEATURE) 
    {
        this.FEATURE = FEATURE;
    }

    public String getFEATURE() 
    {
        return FEATURE;
    }
    public void setGREEN(Long GREEN) 
    {
        this.GREEN = GREEN;
    }

    public Long getGREEN() 
    {
        return GREEN;
    }
    public void setRedYellow(Long redYellow) 
    {
        this.redYellow = redYellow;
    }

    public Long getRedYellow() 
    {
        return redYellow;
    }
    public void setYELLOW(Long YELLOW) 
    {
        this.YELLOW = YELLOW;
    }

    public Long getYELLOW() 
    {
        return YELLOW;
    }
    public void setAllRed(Long allRed) 
    {
        this.allRed = allRed;
    }

    public Long getAllRed() 
    {
        return allRed;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getID())
            .append("crossId", getCrossId())
            .append("stageNam", getStageNam())
            .append("FEATURE", getFEATURE())
            .append("GREEN", getGREEN())
            .append("redYellow", getRedYellow())
            .append("YELLOW", getYELLOW())
            .append("allRed", getAllRed())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
