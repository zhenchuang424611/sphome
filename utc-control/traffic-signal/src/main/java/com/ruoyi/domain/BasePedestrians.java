package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 base_pedestrians
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@ApiModel(value="【请填写功能名称】")
public class BasePedestrians extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 人行道id */
    private Long id;

    /** 相位id */
    @Excel(name = "相位id")
    @ApiModelProperty(value="相位id")
    private Long phaseId;

    /** 人行道序号 */
    @Excel(name = "人行道序号")
    @ApiModelProperty(value="人行道序号")
    private Long pedestrianNo;

    /** 人行道放行方向 取系统代码表 */
    @Excel(name = "人行道放行方向 取系统代码表")
    @ApiModelProperty(value="人行道放行方向 取系统代码表")
    private String direction;

    public void setPhaseId(Long phaseId)
    {
        this.phaseId = phaseId;
    }

    public Long getPhaseId()
    {
        return phaseId;
    }
    public void setPedestrianNo(Long pedestrianNo)
    {
        this.pedestrianNo = pedestrianNo;
    }

    public Long getPedestrianNo()
    {
        return pedestrianNo;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getId())
            .append("phaseId", getPhaseId())
            .append("pedestrianNo", getPedestrianNo())
            .append("DIRECTION", getDirection())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
