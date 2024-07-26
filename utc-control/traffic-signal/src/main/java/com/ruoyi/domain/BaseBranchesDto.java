package com.ruoyi.domain;

import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

@ApiModel(value="分支详细信息")
public class BaseBranchesDto {
    private static final long serialVersionUID = 1L;

    /** 分支id */
    @ApiModelProperty(value="分支id")
    private Long id;

    /** 分支名称 */
    @ApiModelProperty(value="分支名称")
    private String branchName;

    /** 分支偏转角 */
    @ApiModelProperty(value="分支偏转角")
    private Long deflectionAngle;

    /** 进口车道数 */
    @Excel(name = "进口车道数")
    @ApiModelProperty(value="进口车道数")
    private Long entranceNum;

    /** 出口车道数 */
    @Excel(name = "出口车道数")
    @ApiModelProperty(value="出口车道数")
    private Long exitNum;

    /** 是否有人行横道 */
    @Excel(name = "是否有人行横道")
    @ApiModelProperty(value="是否有人行横道")
    private Long isPedestrian = Long.valueOf(0);

    /** 是否有中央隔离带 */
    @Excel(name = "是否有中央隔离带")
    @ApiModelProperty(value="是否有中央隔离带")
    private Long medianStrip = Long.valueOf(0);

    /** 是否有二次过街 */
    @Excel(name = "是否有二次过街")
    @ApiModelProperty(value="是否有二次过街")
    private Long twiceCrossing = Long.valueOf(0);

    /** 灯组信息 */
    private List<UtcLampgroups> listUtcLampgroups;

    /** 人行灯组和二次过街 */
    private List<UtcLampgroups> listPedestrian;

    /** 车道信息 */
    private List<BaseLanes> listBaseLanes;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public Long getDeflectionAngle() {
        return deflectionAngle;
    }

    public void setDeflectionAngle(Long deflectionAngle) {
        this.deflectionAngle = deflectionAngle;
    }

    public Long getEntranceNum() {
        return entranceNum;
    }

    public void setEntranceNum(Long entranceNum) {
        this.entranceNum = entranceNum;
    }

    public Long getExitNum() {
        return exitNum;
    }

    public void setExitNum(Long exitNum) {
        this.exitNum = exitNum;
    }

    public Long getIsPedestrian() {
        return isPedestrian;
    }

    public void setIsPedestrian(Long isPedestrian) {
        this.isPedestrian = isPedestrian;
    }

    public Long getMedianStrip() {
        return medianStrip;
    }

    public void setMedianStrip(Long medianStrip) {
        this.medianStrip = medianStrip;
    }

    public Long getTwiceCrossing() {
        return twiceCrossing;
    }

    public void setTwiceCrossing(Long twiceCrossing) {
        this.twiceCrossing = twiceCrossing;
    }

    public List<UtcLampgroups> getListUtcLampgroups() {
        return listUtcLampgroups;
    }

    public void setListUtcLampgroups(List<UtcLampgroups> listUtcLampgroups) {
        this.listUtcLampgroups = listUtcLampgroups;
    }

    public List<UtcLampgroups> getListPedestrian() {
        return listPedestrian;
    }

    public void setListPedestrian(List<UtcLampgroups> listPedestrian) {
        this.listPedestrian = listPedestrian;
    }

    public List<BaseLanes> getListBaseLanes() {
        return listBaseLanes;
    }

    public void setListBaseLanes(List<BaseLanes> listBaseLanes) {
        this.listBaseLanes = listBaseLanes;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("branchName", getBranchName())
            .append("deflectionAngle", getDeflectionAngle())
            .append("entranceNum", getEntranceNum())
            .append("exitNum", getExitNum())
            .append("isPedestrian", getIsPedestrian())
            .append("medianStrip", getMedianStrip())
            .append("twiceCrossing", getTwiceCrossing())
            .append("listUtcLampgroups", getListUtcLampgroups())
            .append("listPedestrian", getListPedestrian())
            .append("listBaseLanes", getListBaseLanes())
            .toString();
    }
}
