package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

import java.util.List;

/**
 * 相位对象 utc_phase
 *
 * @author ruoyi
 * @date 2024-05-15
 */
@ApiModel(value="相位类")
public class UtcPhase extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 相位id */
    private Long id;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private String crossId;

    /** 相位序号 1-64 */
    @Excel(name = "相位序号 1-64")
    @ApiModelProperty(value="相位序号 1-64")
    private Long phaseNo;

    /** 相位名称 */
    @Excel(name = "相位名称")
    @ApiModelProperty(value="相位名称")
    private String phaseName;

    /** 相位特征：是否为关键相位 0/1 */
    @Excel(name = "相位特征：是否为关键相位 0/1")
    @ApiModelProperty(value="相位特征：是否为关键相位 0/1")
    private Integer feature;

    /** 行人绿灯-s    0-255 */
    @Excel(name = "行人绿灯-s    0-255")
    @ApiModelProperty(value="行人绿灯-s    0-255")
    private Long pedestrianCross;

    /** 行人清空-s    0-255 */
    @Excel(name = "行人清空-s    0-255")
    @ApiModelProperty(value="行人清空-s    0-255")
    private Long pedestrianClear;

    /** 最小绿 */
    @Excel(name = "最小绿")
    @ApiModelProperty(value="最小绿")
    private Long minGreen;

    /** 延长绿 */
    @Excel(name = "延长绿")
    @ApiModelProperty(value="延长绿")
    private Long delayGreen;

    /** 最大绿1 */
    @Excel(name = "最大绿1")
    @ApiModelProperty(value="最大绿1")
    private Long maxGreen1;

    /** 最大绿2 */
    @Excel(name = "最大绿2")
    @ApiModelProperty(value="最大绿2")
    private Long maxGreen2;

    /** 固定绿 */
    @Excel(name = "固定绿")
    @ApiModelProperty(value="固定绿")
    private Long regularGreen;

    /** 绿闪时间 */
    @Excel(name = "绿闪时间")
    @ApiModelProperty(value="绿闪时间")
    private Long flashGreen;

    /** 红闪时间 */
    @Excel(name = "红闪时间")
    @ApiModelProperty(value="红闪时间")
    private Long flashRed;

    /** 黄灯时间 */
    @Excel(name = "黄灯时间")
    @ApiModelProperty(value="黄灯时间")
    private Long yellow;

    /** 全红时间 */
    @Excel(name = "全红时间")
    @ApiModelProperty(value="全红时间")
    private Long allRed;

    /** 扩展 */
    @Excel(name = "扩展")
    @ApiModelProperty(value="扩展")
    private Long additional;

    /** 是否固定相位 */
    @Excel(name = "是否固定相位")
    @ApiModelProperty(value="是否固定相位")
    private Integer isFixed;

    /** 是否待定相位 */
    @Excel(name = "是否待定相位")
    @ApiModelProperty(value="是否待定相位")
    private Integer isTbd;

    /** 是否弹性相位 */
    @Excel(name = "是否弹性相位")
    @ApiModelProperty(value="是否弹性相位")
    private Integer isElastic;

    /** 是否行人相位 */
    @Excel(name = "是否行人相位")
    @ApiModelProperty(value="是否行人相位")
    private Integer isPed;

    /** 是否自行车相位 */
    @Excel(name = "是否自行车相位")
    @ApiModelProperty(value="是否自行车相位")
    private Integer isBike;

    /** 是否机动车相位 */
    @Excel(name = "是否机动车相位")
    @ApiModelProperty(value="是否机动车相位")
    private Integer isVehicle;

    /** 无检测器请求同阶段跟随（待定、弹性时可选） */
    @Excel(name = "无检测器请求同阶段跟随", readConverterExp = "待=定、弹性时可选")
    @ApiModelProperty(value="无检测器请求同阶段跟随")
    private Integer stageFollow;

    /** 行人跟随机动车放行（待定、弹性、行人相位时可选） */
    @Excel(name = "行人跟随机动车放行", readConverterExp = "待=定、弹性、行人相位时可选")
    @ApiModelProperty(value="行人跟随机动车放行")
    private Integer followVehicle;

    /** 待定相位，同阶段相位出现时，本相位是否出现 */
    @Excel(name = "待定相位，同阶段相位出现时，本相位是否出现")
    @ApiModelProperty(value="待定相位，同阶段相位出现时，本相位是否出现")
    private Integer stageShow;

    /** 是否路段行人过街 */
    @Excel(name = "是否路段行人过街")
    @ApiModelProperty(value="是否路段行人过街")
    private Integer roadPed;

    /** 此相位是否有效 */
    @Excel(name = "此相位是否有效")
    @ApiModelProperty(value="此相位是否有效")
    private Integer isEnabled;

    @Excel(name = "渠化信息")
    @ApiModelProperty(value = "渠化信息")
    private String channelization;

    public Long getId() {
        return id;
    }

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
    public void setPhaseNo(Long phaseNo)
    {
        this.phaseNo = phaseNo;
    }

    public Long getPhaseNo()
    {
        return phaseNo;
    }
    public void setPhaseName(String phaseName)
    {
        this.phaseName = phaseName;
    }

    public String getPhaseName()
    {
        return phaseName;
    }

    public Integer getFeature() {
        return feature;
    }

    public void setFeature(Integer feature) {
        this.feature = feature;
    }

    public void setPedestrianCross(Long pedestrianCross)
    {
        this.pedestrianCross = pedestrianCross;
    }

    public Long getPedestrianCross()
    {
        return pedestrianCross;
    }
    public void setPedestrianClear(Long pedestrianClear)
    {
        this.pedestrianClear = pedestrianClear;
    }

    public Long getPedestrianClear()
    {
        return pedestrianClear;
    }
    public void setMinGreen(Long minGreen)
    {
        this.minGreen = minGreen;
    }

    public Long getMinGreen()
    {
        return minGreen;
    }
    public void setDelayGreen(Long delayGreen)
    {
        this.delayGreen = delayGreen;
    }

    public Long getDelayGreen()
    {
        return delayGreen;
    }
    public void setMaxGreen1(Long maxGreen1)
    {
        this.maxGreen1 = maxGreen1;
    }

    public Long getMaxGreen1()
    {
        return maxGreen1;
    }
    public void setMaxGreen2(Long maxGreen2)
    {
        this.maxGreen2 = maxGreen2;
    }

    public Long getMaxGreen2()
    {
        return maxGreen2;
    }
    public void setRegularGreen(Long regularGreen)
    {
        this.regularGreen = regularGreen;
    }

    public Long getRegularGreen()
    {
        return regularGreen;
    }
    public void setFlashGreen(Long flashGreen)
    {
        this.flashGreen = flashGreen;
    }

    public Long getFlashGreen()
    {
        return flashGreen;
    }

    public Long getFlashRed() {
        return flashRed;
    }

    public void setFlashRed(Long flashRed) {
        this.flashRed = flashRed;
    }

    public Long getYellow() {
        return yellow;
    }

    public void setYellow(Long yellow) {
        this.yellow = yellow;
    }

    public Long getAllRed() {
        return allRed;
    }

    public void setAllRed(Long allRed) {
        this.allRed = allRed;
    }

    public Long getAdditional() {
        return additional;
    }

    public void setAdditional(Long additional) {
        this.additional = additional;
    }

    public void setIsFixed(Integer isFixed)
    {
        this.isFixed = isFixed;
    }

    public Integer getIsFixed()
    {
        return isFixed;
    }
    public void setIsTbd(Integer isTbd)
    {
        this.isTbd = isTbd;
    }

    public Integer getIsTbd()
    {
        return isTbd;
    }
    public void setIsElastic(Integer isElastic)
    {
        this.isElastic = isElastic;
    }

    public Integer getIsElastic()
    {
        return isElastic;
    }
    public void setIsPed(Integer isPed)
    {
        this.isPed = isPed;
    }

    public Integer getIsPed()
    {
        return isPed;
    }
    public void setIsBike(Integer isBike)
    {
        this.isBike = isBike;
    }

    public Integer getIsBike()
    {
        return isBike;
    }
    public void setIsVehicle(Integer isVehicle)
    {
        this.isVehicle = isVehicle;
    }

    public Integer getIsVehicle()
    {
        return isVehicle;
    }
    public void setStageFollow(Integer stageFollow)
    {
        this.stageFollow = stageFollow;
    }

    public Integer getStageFollow()
    {
        return stageFollow;
    }
    public void setFollowVehicle(Integer followVehicle)
    {
        this.followVehicle = followVehicle;
    }

    public Integer getFollowVehicle()
    {
        return followVehicle;
    }
    public void setStageShow(Integer stageShow)
    {
        this.stageShow = stageShow;
    }

    public Integer getStageShow()
    {
        return stageShow;
    }
    public void setRoadPed(Integer roadPed)
    {
        this.roadPed = roadPed;
    }

    public Integer getRoadPed()
    {
        return roadPed;
    }
    public void setIsEnabled(Integer isEnabled)
    {
        this.isEnabled = isEnabled;
    }

    public Integer getIsEnabled()
    {
        return isEnabled;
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
            .append("phaseNo", getPhaseNo())
            .append("phaseName", getPhaseName())
            .append("FEATURE", getFeature())
            .append("pedestrianCross", getPedestrianCross())
            .append("pedestrianClear", getPedestrianClear())
            .append("minGreen", getMinGreen())
            .append("delayGreen", getDelayGreen())
            .append("maxGreen1", getMaxGreen1())
            .append("maxGreen2", getMaxGreen2())
            .append("regularGreen", getRegularGreen())
            .append("flashGreen", getFlashGreen())
            .append("flashRed", getFlashRed())
            .append("yellow", getYellow())
            .append("allRed", getAllRed())
            .append("ADDITIONAL", getAdditional())
            .append("isFixed", getIsFixed())
            .append("isTbd", getIsTbd())
            .append("isElastic", getIsElastic())
            .append("isPed", getIsPed())
            .append("isBike", getIsBike())
            .append("isVehicle", getIsVehicle())
            .append("stageFollow", getStageFollow())
            .append("followVehicle", getFollowVehicle())
            .append("stageShow", getStageShow())
            .append("roadPed", getRoadPed())
            .append("isEnabled", getIsEnabled())
            .append("channelization", getChannelization())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
