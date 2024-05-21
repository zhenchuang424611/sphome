package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 utc_lane_lampgroup
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@ApiModel(value="【请填写功能名称】")
public class UtcLaneLampgroup extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 灯组id */
    private Long lampId;

    /** 车道id */
    private Long laneId;

    public void setLampId(Long lampId)
    {
        this.lampId = lampId;
    }

    public Long getLampId()
    {
        return lampId;
    }
    public void setLaneId(Long laneId)
    {
        this.laneId = laneId;
    }

    public Long getLaneId()
    {
        return laneId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("lampId", getLampId())
            .append("laneId", getLaneId())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
