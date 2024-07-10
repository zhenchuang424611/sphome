package com.ruoyi.domain;

import java.math.BigDecimal;

import lombok.Getter;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 路口信息对象 base_crosses
 *
 * @author ruoyi
 * @date 2024-05-14
 */
@ApiModel(value="路口信息")
public class BaseCrosses extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 路口ID全局唯一区域ID码+5-sn */
    private Long id;

    /** 区域ID码[6+3]+3 */
    @Excel(name = "区域ID码[6+3]+3")
    @ApiModelProperty(value="区域ID码[6+3]+3")
    private String regionId;

    /** 区域名 */
    @Excel(name = "区域名")
    @ApiModelProperty(value = "区域名")
    private String regionName;

    /** 信号机ID码 TCC12+5 */
    @Excel(name = "信号机ID码 TCC12+5")
    @ApiModelProperty(value="信号机ID码 TCC12+5")
    private String tsControlerId;

    /** 路口名称 */
    @Excel(name = "路口名称")
    @ApiModelProperty(value="路口名称")
    private String crossName;

    /** 路口特征 */
    @Getter
    @Excel(name = "路口特征")
    @ApiModelProperty(value="路口特征")
    private String feature;

    /** 是否关键路口：1，是；0，不是 */
    @Excel(name = "是否关键路口：1，是；0，不是")
    @ApiModelProperty(value="是否关键路口：1，是；0，不是")
    private Integer isKey;

    /** 纬度 */
    @Excel(name = "纬度")
    @ApiModelProperty(value="纬度")
    private BigDecimal lat;

    /** 经度 */
    @Excel(name = "经度")
    @ApiModelProperty(value="经度")
    private BigDecimal lon;

    /* 渠化信息 */
    @Excel(name = "渠化信息")
    @ApiModelProperty(value = "渠化信息")
    private String channelization;

    /** 路口渠化图片 */
    @Excel(name = "路口渠化图片")
    @ApiModelProperty(value="路口渠化图片")
    private String image;

    /** 矢量图二进制存储 */
    @Excel(name = "矢量图二进制存储")
    @ApiModelProperty(value="矢量图二进制存储")
    private String vecToGram;

    @ApiModelProperty(value = "信号机对象")
    private EmsTsControlers emsTsControlers;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setRegionId(String regionId)
    {
        this.regionId = regionId;
    }

    public String getRegionId()
    {
        return regionId;
    }

    public String getRegionName() {
        return regionName;
    }

    public void setRegionName(String regionName) {
        this.regionName = regionName;
    }

    public void setTsControlerId(String tsControlerId)
    {
        this.tsControlerId = tsControlerId;
    }

    public String getTsControlerId()
    {
        return tsControlerId;
    }
    public void setCrossName(String crossName)
    {
        this.crossName = crossName;
    }

    public String getCrossName()
    {
        return crossName;
    }

    public void setFeature(String feature) {
        this.feature = feature;
    }

    public String getFeature() {
        return feature;
    }

    public void setIsKey(Integer isKey)
    {
        this.isKey = isKey;
    }

    public Integer getIsKey()
    {
        return isKey;
    }

    public BigDecimal getLat() {
        return lat;
    }

    public void setLat(BigDecimal lat) {
        this.lat = lat;
    }

    public BigDecimal getLon() {
        return lon;
    }

    public String getChannelization() {
        return channelization;
    }

    public void setChannelization(String channelization) {
        this.channelization = channelization;
    }

    public void setLon(BigDecimal lon) {
        this.lon = lon;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getVecToGram() {
        return vecToGram;
    }

    public void setVecToGram(String vecToGram) {
        this.vecToGram = vecToGram;
    }

    public EmsTsControlers getEmsTsControlers() {
        return emsTsControlers;
    }

    public void setEmsTsControlers(EmsTsControlers emsTsControlers) {
        this.emsTsControlers = emsTsControlers;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getId())
            .append("regionId", getRegionId())
            .append("regionName", getRegionName())
            .append("tsControlerId", getTsControlerId())
            .append("crossName", getCrossName())
            .append("FEATURE", getFeature())
            .append("isKey", getIsKey())
            .append("LAT", getLat())
            .append("LON", getLon())
            .append("CHANNELIZATION", getChannelization())
            .append("IMAGE", getImage())
            .append("VECTOGRAM", getVecToGram())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
