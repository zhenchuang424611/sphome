package com.ruoyi.domain;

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

    /** 灯组信息 */
    private List<UtcLampgroups> listUtcLampgroups;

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

    public List<UtcLampgroups> getListUtcLampgroups() {
        return listUtcLampgroups;
    }

    public void setListUtcLampgroups(List<UtcLampgroups> listUtcLampgroups) {
        this.listUtcLampgroups = listUtcLampgroups;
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
            .append("listUtcLampgroups", getListUtcLampgroups())
            .append("listBaseLanes", getListBaseLanes())
            .toString();
    }
}
