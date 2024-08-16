package com.ruoyi.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 阶段方案配时对象 utc_stage_plan
 *
 * @author ruoyi
 * @date 2024-05-14
 */
@ApiModel(value="阶段方案配时")
public class UtcStageScheme extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 阶段配时方案ID */
    private Long stageSchemeId;

    /** 阶段ID */
    private Long stageId;

    /** 阶段名称 */
    private String stageName;

    /** 阶段链中相对序号 */
    @Excel(name = "阶段链中相对序号")
    @ApiModelProperty(value="阶段链中相对序号")
    private Integer stageSn;

    /** 阶段绿灯长度s */
    @Excel(name = "阶段绿灯长度s")
    @ApiModelProperty(value="阶段绿灯长度s")
    private Integer stageTime;

    /** 相位阶段屏蔽标志 */
    @Excel(name = "相位阶段屏蔽标志")
    @ApiModelProperty(value="相位阶段屏蔽标志")
    private Integer shieldFlag;

    /** 相位阶段禁止标志 */
    @Excel(name = "相位阶段禁止标志")
    @ApiModelProperty(value="相位阶段禁止标志")
    private Integer forbidFlag;

    /** 渠化信息 */
    @Excel(name = "渠化信息")
    @ApiModelProperty(value="渠化信息")
    private String channelization;

    public Long getStageSchemeId() {
        return stageSchemeId;
    }

    public void setStageSchemeId(Long stageSchemeId) {
        this.stageSchemeId = stageSchemeId;
    }

    public void setStageId(Long stageId)
    {
        this.stageId = stageId;
    }

    public Long getStageId()
    {
        return stageId;
    }

    public String getStageName() {
        return stageName;
    }

    public void setStageName(String stageName) {
        this.stageName = stageName;
    }

    public void setStageSn(Integer stageSn)
    {
        this.stageSn = stageSn;
    }

    public Integer getStageSn()
    {
        return stageSn;
    }
    public void setStageTime(Integer stageTime)
    {
        this.stageTime = stageTime;
    }

    public Integer getStageTime()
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

    public String getChannelization() {
        return channelization;
    }

    public void setChannelization(String channelization) {
        this.channelization = channelization;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("stageSchemeId", getStageSchemeId())
            .append("stageId", getStageId())
            .append("stageName", getStageName())
            .append("stageSn", getStageSn())
            .append("stageTime", getStageTime())
            .append("shieldFlag", getShieldFlag())
            .append("forbidFlag", getForbidFlag())
            .append("channelization", getChannelization())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
