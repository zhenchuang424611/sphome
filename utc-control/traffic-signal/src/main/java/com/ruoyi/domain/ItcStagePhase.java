package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 阶段相位对象 itc_stage_phase
 *
 * @author ruoyi
 * @date 2024-05-15
 */
@ApiModel(value="阶段相位实体类")
public class ItcStagePhase extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 阶段ID */
    private Long stageId;

    /** 相位ID */
    private Long phaseId;

    /** 相位名称 */
    private String phaseName;

    /** 相位顺序 */
    @Excel(name = "相位顺序")
    @ApiModelProperty(value="相位顺序")
    private Long phaseOrder;

    /** 推迟启动秒数 */
    @Excel(name = "推迟启动秒数")
    @ApiModelProperty(value="推迟启动秒数")
    private Integer deferSyTime;

    /** 提早结束秒数 */
    @Excel(name = "提早结束秒数")
    @ApiModelProperty(value="提早结束秒数")
    private Integer earlyEndTime;

    @Excel(name = "渠化数据")
    @ApiModelProperty(value = "渠化数据")
    private String channelization;

    public void setStageId(Long stageId)
    {
        this.stageId = stageId;
    }

    public Long getStageId()
    {
        return stageId;
    }
    public void setPhaseId(Long phaseId)
    {
        this.phaseId = phaseId;
    }

    public Long getPhaseId()
    {
        return phaseId;
    }

    public String getPhaseName() {
        return phaseName;
    }

    public void setPhaseName(String phaseName) {
        this.phaseName = phaseName;
    }

    public void setPhaseOrder(Long phaseOrder)
    {
        this.phaseOrder = phaseOrder;
    }

    public Long getPhaseOrder()
    {
        return phaseOrder;
    }
    public void setDeferSyTime(Integer deferSyTime)
    {
        this.deferSyTime = deferSyTime;
    }

    public Integer getDeferSyTime()
    {
        return deferSyTime;
    }
    public void setEarlyEndTime(Integer earlyEndTime)
    {
        this.earlyEndTime = earlyEndTime;
    }

    public Integer getEarlyEndTime()
    {
        return earlyEndTime;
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
            .append("stageId", getStageId())
            .append("phaseId", getPhaseId())
            .append("phaseName",getPhaseName())
            .append("phaseOrder", getPhaseOrder())
            .append("deferSyTime", getDeferSyTime())
            .append("earlyEndTime", getEarlyEndTime())
            .append("Channelization",getChannelization())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
