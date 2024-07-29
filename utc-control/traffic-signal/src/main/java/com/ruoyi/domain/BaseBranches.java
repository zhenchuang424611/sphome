package com.ruoyi.domain;

import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 分支信息对象 base_branches
 *
 * @author ruoyi
 * @date 2024-06-24
 */
@ApiModel(value="分支信息")
public class BaseBranches extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long ID;

    /** 路口ID */
    @Excel(name = "路口ID")
    @ApiModelProperty(value="路口ID")
    private String crossId;

    /** 终点路口ID */
    @Excel(name = "终点路口ID")
    @ApiModelProperty(value="终点路口ID")
    private String desCrossId;

    /** 分支顺序号 */
    @Excel(name = "分支顺序号")
    @ApiModelProperty(value = "分支顺序号")
    private Long branchOrder;

    /** 分支名称 */
    @Excel(name = "分支名称")
    @ApiModelProperty(value="分支名称")
    private String branchName;

    /** 分支方向 */
    @Excel(name = "分支方向")
    @ApiModelProperty(value="分支方向")
    private Long location;

    /** 进口车道数 */
    @Excel(name = "进口车道数")
    @ApiModelProperty(value="进口车道数")
    private Long entranceNum;

    /** 出口车道数 */
    @Excel(name = "出口车道数")
    @ApiModelProperty(value="出口车道数")
    private Long exitNum;

    /** 偏转角度，单位：度 */
    @Excel(name = "偏转角度，单位：度")
    @ApiModelProperty(value="偏转角度，单位：度")
    private Long deflectionAngle = Long.valueOf(0);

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

    /** 信号灯数 */
    @Excel(name = "信号灯数")
    @ApiModelProperty(value="信号灯数")
    private Long signalNum;

    /** 是否有效 */
    @ApiModelProperty(value="是否有效")
    private Long isValid;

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

    public String getDesCrossId() {
        return desCrossId;
    }

    public void setDesCrossId(String desCrossId) {
        this.desCrossId = desCrossId;
    }

    public Long getBranchOrder() {
        return branchOrder;
    }

    public void setBranchOrder(Long branchOrder) {
        this.branchOrder = branchOrder;
    }

    public void setBranchName(String branchName)
    {
        this.branchName = branchName;
    }

    public String getBranchName()
    {
        return branchName;
    }

    public Long getLocation() {
        return location;
    }

    public void setLocation(Long location) {
        this.location = location;
    }

    public void setEntranceNum(Long entranceNum)
    {
        this.entranceNum = entranceNum;
    }

    public Long getEntranceNum()
    {
        return entranceNum;
    }
    public void setExitNum(Long exitNum)
    {
        this.exitNum = exitNum;
    }

    public Long getExitNum()
    {
        return exitNum;
    }
    public void setDeflectionAngle(Long deflectionAngle)
    {
        this.deflectionAngle = deflectionAngle;
    }

    public Long getDeflectionAngle()
    {
        return deflectionAngle;
    }
    public void setIsPedestrian(Long isPedestrian)
    {
        this.isPedestrian = isPedestrian;
    }

    public Long getIsPedestrian()
    {
        return isPedestrian;
    }
    public void setMedianStrip(Long medianStrip)
    {
        this.medianStrip = medianStrip;
    }

    public Long getMedianStrip()
    {
        return medianStrip;
    }
    public void setTwiceCrossing(Long twiceCrossing)
    {
        this.twiceCrossing = twiceCrossing;
    }

    public Long getTwiceCrossing()
    {
        return twiceCrossing;
    }
    public void setSignalNum(Long signalNum)
    {
        this.signalNum = signalNum;
    }

    public Long getSignalNum()
    {
        return signalNum;
    }

    public Long getIsValid() {
        return isValid;
    }

    public void setIsValid(Long isValid) {
        this.isValid = isValid;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getID())
            .append("crossId", getCrossId())
            .append("desCrossId", getDesCrossId())
            .append("branchOrder", getBranchOrder())
            .append("branchName", getBranchName())
            .append("entranceNum", getEntranceNum())
            .append("exitNum", getExitNum())
            .append("deflectionAngle", getDeflectionAngle())
            .append("isPedestrian", getIsPedestrian())
            .append("medianStrip", getMedianStrip())
            .append("twiceCrossing", getTwiceCrossing())
            .append("signalNum", getSignalNum())
            .append("isValid", getIsValid())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
