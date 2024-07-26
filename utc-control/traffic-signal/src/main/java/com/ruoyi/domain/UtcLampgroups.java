package com.ruoyi.domain;

import lombok.Getter;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 灯组对象 utc_lampgroups
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@ApiModel(value="灯组")
public class UtcLampgroups extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 灯组id */
    @Getter
    private Long id;

    /** 信号机id 12+5_sn */
    @Excel(name = "信号机id 12+5_sn")
    @ApiModelProperty(value="信号机id 12+5_sn")
    private String signalId;

    /** 分支id */
    @ApiModelProperty(value="分支id")
    private Long branchId;

    /** 信号机路口名称+序号 */
    @Excel(name = "信号机路口名称+序号")
    @ApiModelProperty(value="信号机路口名称+序号")
    private String lampgroupName;

    /** 灯组序号 */
    @Excel(name = "灯组序号")
    @ApiModelProperty(value="灯组序号")
    private Long lampgroupNo;

    /** 方向 */
    @Excel(name = "方向")
    @ApiModelProperty(value="方向")
    private String direction;

    /** 信号灯组类型ID */
    @Excel(name = "信号灯组类型ID")
    @ApiModelProperty(value="信号灯组类型ID")
    private Long lampgroupTypeid;

    /** 实际路口信号灯编号 */
    @Excel(name = "实际路口信号灯编号")
    @ApiModelProperty(value="实际路口信号灯编号")
    private Long lightId;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setSignalId(String signalId)
    {
        this.signalId = signalId;
    }

    public String getSignalId()
    {
        return signalId;
    }

    public Long getBranchId() {
        return branchId;
    }

    public void setBranchId(Long branchId) {
        this.branchId = branchId;
    }

    public void setLampgroupName(String lampgroupName)
    {
        this.lampgroupName = lampgroupName;
    }

    public String getLampgroupName()
    {
        return lampgroupName;
    }
    public void setLampgroupNo(Long lampgroupNo)
    {
        this.lampgroupNo = lampgroupNo;
    }

    public Long getLampgroupNo()
    {
        return lampgroupNo;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public void setLampgroupTypeid(Long lampgroupTypeid)
    {
        this.lampgroupTypeid = lampgroupTypeid;
    }

    public Long getLampgroupTypeid()
    {
        return lampgroupTypeid;
    }

    public Long getLightId() {
        return lightId;
    }

    public void setLightId(Long lightId) {
        this.lightId = lightId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getId())
            .append("signalId", getSignalId())
            .append("branchId", getBranchId())
            .append("lampgroupName", getLampgroupName())
            .append("lampgroupNo", getLampgroupNo())
            .append("DIRECTION", getDirection())
            .append("lampgroupTypeid", getLampgroupTypeid())
            .append("lightId", getLightId())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
