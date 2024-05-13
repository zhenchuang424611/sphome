package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 utc_stage_plan
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public class UtcStagePlan extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 阶段配时方案ID */
    private Long stageplanId;

    /** 阶段ID */
    private Long stageId;

    /** 阶段链中相对序号 */
    @Excel(name = "阶段链中相对序号")
    private Long stageSn;

    /** 阶段绿灯长度s */
    @Excel(name = "阶段绿灯长度s")
    private Long stageTime;

    /** 相位阶段屏蔽标志 */
    @Excel(name = "相位阶段屏蔽标志")
    private Integer shieldFlag;

    /** 相位阶段禁止标志 */
    @Excel(name = "相位阶段禁止标志")
    private Integer forbidFlag;

    public void setStageplanId(Long stageplanId) 
    {
        this.stageplanId = stageplanId;
    }

    public Long getStageplanId() 
    {
        return stageplanId;
    }
    public void setStageId(Long stageId) 
    {
        this.stageId = stageId;
    }

    public Long getStageId() 
    {
        return stageId;
    }
    public void setStageSn(Long stageSn) 
    {
        this.stageSn = stageSn;
    }

    public Long getStageSn() 
    {
        return stageSn;
    }
    public void setStageTime(Long stageTime) 
    {
        this.stageTime = stageTime;
    }

    public Long getStageTime() 
    {
        return stageTime;
    }
    public void setShieldFlag(Integer shieldFlag) 
    {
        this.shieldFlag = shieldFlag;
    }

    public Integer getShieldFlag() 
    {
        return shieldFlag;
    }
    public void setForbidFlag(Integer forbidFlag) 
    {
        this.forbidFlag = forbidFlag;
    }

    public Integer getForbidFlag() 
    {
        return forbidFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("stageplanId", getStageplanId())
            .append("stageId", getStageId())
            .append("stageSn", getStageSn())
            .append("stageTime", getStageTime())
            .append("shieldFlag", getShieldFlag())
            .append("forbidFlag", getForbidFlag())
            .toString();
    }
}
