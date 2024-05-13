package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 base_pedestrians
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public class BasePedestrians extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 人行道id */
    private Long ID;

    /** 相位id */
    @Excel(name = "相位id")
    private Long phaseId;

    /** 人行道序号 */
    @Excel(name = "人行道序号")
    private Long pedestrianNo;

    /** 人行道放行方向 取系统代码表 */
    @Excel(name = "人行道放行方向 取系统代码表")
    private String DIRECTION;

    public void setID(Long ID) 
    {
        this.ID = ID;
    }

    public Long getID() 
    {
        return ID;
    }
    public void setPhaseId(Long phaseId) 
    {
        this.phaseId = phaseId;
    }

    public Long getPhaseId() 
    {
        return phaseId;
    }
    public void setPedestrianNo(Long pedestrianNo) 
    {
        this.pedestrianNo = pedestrianNo;
    }

    public Long getPedestrianNo() 
    {
        return pedestrianNo;
    }
    public void setDIRECTION(String DIRECTION) 
    {
        this.DIRECTION = DIRECTION;
    }

    public String getDIRECTION() 
    {
        return DIRECTION;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getID())
            .append("phaseId", getPhaseId())
            .append("pedestrianNo", getPedestrianNo())
            .append("DIRECTION", getDIRECTION())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
