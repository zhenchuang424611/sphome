package com.ruoyi.domain;

import lombok.Getter;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 阶段对象 utc_stage
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@ApiModel(value="阶段")
public class UtcStage extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 阶段ID */
    @Getter
    private Long id;

    /** 路口ID全局唯一 12+5 */
    @Excel(name = "路口ID全局唯一 12+5")
    @ApiModelProperty(value="路口ID全局唯一 12+5")
    private String crossId;

    /** 阶段序号 1-64 */
    @Excel(name = "阶段序号 1-64")
    @ApiModelProperty(value="阶段序号 1-64")
    private Long stageNo;

    /** 阶段名称 */
    @Excel(name = "阶段名称")
    @ApiModelProperty(value="阶段名称")
    private String stageNam;

    /** 特征 */
    @Excel(name = "特征")
    @ApiModelProperty(value="特征")
    private String feature;

    /** 绿灯时间 */
    @Excel(name = "绿灯时间")
    @ApiModelProperty(value="绿灯时间")
    private Long green;

    /** 红黄时间 */
    @Excel(name = "红黄时间")
    @ApiModelProperty(value="红黄时间")
    private Long redYellow;

    /** 黄灯时间 */
    @Excel(name = "黄灯时间")
    @ApiModelProperty(value="黄灯时间")
    private Long yellow;

    /** 全红时间 */
    @Excel(name = "全红时间")
    @ApiModelProperty(value="全红时间")
    private Long allRed;

    /** 渠化信息 */
    @Excel(name = "渠化信息")
    @ApiModelProperty(value="渠化信息")
    private String channelization;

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

    public Long getStageNo() {
        return stageNo;
    }

    public void setStageNo(Long stageNo) {
        this.stageNo = stageNo;
    }

    public void setStageNam(String stageNam)
    {
        this.stageNam = stageNam;
    }

    public String getStageNam()
    {
        return stageNam;
    }

    public String getFeature() {
        return feature;
    }

    public void setFeature(String feature) {
        this.feature = feature;
    }

    public Long getGreen() {
        return green;
    }

    public void setGreen(Long green) {
        this.green = green;
    }

    public void setRedYellow(Long redYellow)
    {
        this.redYellow = redYellow;
    }

    public Long getRedYellow()
    {
        return redYellow;
    }

    public Long getYellow() {
        return yellow;
    }

    public void setYellow(Long yellow) {
        this.yellow = yellow;
    }

    public void setAllRed(Long allRed)
    {
        this.allRed = allRed;
    }

    public Long getAllRed()
    {
        return allRed;
    }

    public Long getId() {
        return id;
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
            .append("ID", getId())
            .append("crossId", getCrossId())
            .append("stageNo", getStageNo())
            .append("stageNam", getStageNam())
            .append("FEATURE", getFeature())
            .append("GREEN", getGreen())
            .append("redYellow", getRedYellow())
            .append("YELLOW", getYellow())
            .append("allRed", getAllRed())
            .append("channelization", getChannelization())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
