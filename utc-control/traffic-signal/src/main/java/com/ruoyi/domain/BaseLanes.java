package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 车道对象 base_lanes
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@ApiModel(value="车道")
public class BaseLanes extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 路口ID编码12+5 */
    @Excel(name = "路口ID编码12+5")
    @ApiModelProperty(value="路口ID编码12+5")
    private String crossId;

    /** 所属分支编号 */
    @ApiModelProperty(value="所属分支编号")
    private Long branchId;

    /** 车道序号 */
    @Excel(name = "车道序号")
    @ApiModelProperty(value="车道序号")
    private Long laneNo;

    /** 进口车道所在的方向 取系统代码表 */
    // 先以1、2、3、4表示直行、左转、右转、调头
    @Excel(name = "进口车道所在的方向 取系统代码表")
    @ApiModelProperty(value="进口车道所在的方向 取系统代码表")
    private String direction;

    /** 车道属性 取系统代码表 */
    @Excel(name = "车道属性 取系统代码表")
    @ApiModelProperty(value="车道属性 取系统代码表")
    private String attribute;

    /** 车道交通流向 取系统代码表 */
    @Excel(name = "车道交通流向 取系统代码表")
    @ApiModelProperty(value="车道交通流向 取系统代码表")
    private String movement;

    /** 车道特性 取系统代码表 */
    @Excel(name = "车道特性 取系统代码表")
    @ApiModelProperty(value="车道特性 取系统代码表")
    private String feature;

    public void setCrossId(String crossId)
    {
        this.crossId = crossId;
    }

    public String getCrossId()
    {
        return crossId;
    }

    public Long getBranchId() {
        return branchId;
    }

    public void setBranchId(Long branchId) {
        this.branchId = branchId;
    }

    public void setLaneNo(Long laneNo)
    {
        this.laneNo = laneNo;
    }

    public Long getLaneNo()
    {
        return laneNo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public String getAttribute() {
        return attribute;
    }

    public void setAttribute(String attribute) {
        this.attribute = attribute;
    }

    public String getMovement() {
        return movement;
    }

    public void setMovement(String movement) {
        this.movement = movement;
    }

    public String getFeature() {
        return feature;
    }

    public void setFeature(String feature) {
        this.feature = feature;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("crossId", getCrossId())
            .append("branchId", getBranchId())
            .append("laneNo", getLaneNo())
            .append("direction", getDirection())
            .append("attribute", getAttribute())
            .append("movement", getMovement())
            .append("feature", getFeature())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
