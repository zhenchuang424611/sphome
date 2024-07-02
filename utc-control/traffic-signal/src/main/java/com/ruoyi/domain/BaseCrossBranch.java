package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 路网信息对象 base_cross_branch
 *
 * @author ruoyi
 * @date 2024-07-02
 */
@ApiModel(value="路网信息")
public class BaseCrossBranch extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private String crossId1;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private String crossName1;

    /** 经度 */
    @Excel(name = "经度")
    @ApiModelProperty(value="经度")
    private Double lat1;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Double lon1;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private String crossId2;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private String crossName2;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Double lat2;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Double lon2;

    public void setCrossId1(String crossId1)
    {
        this.crossId1 = crossId1;
    }

    public String getCrossId1()
    {
        return crossId1;
    }
    public void setCrossName1(String crossName1)
    {
        this.crossName1 = crossName1;
    }

    public String getCrossName1()
    {
        return crossName1;
    }
    public void setLat1(Double lat1)
    {
        this.lat1 = lat1;
    }

    public Double getLat1()
    {
        return lat1;
    }
    public void setLon1(Double lon1)
    {
        this.lon1 = lon1;
    }

    public Double getLon1()
    {
        return lon1;
    }
    public void setCrossId2(String crossId2)
    {
        this.crossId2 = crossId2;
    }

    public String getCrossId2()
    {
        return crossId2;
    }
    public void setCrossName2(String crossName2)
    {
        this.crossName2 = crossName2;
    }

    public String getCrossName2()
    {
        return crossName2;
    }
    public void setLat2(Double lat2)
    {
        this.lat2 = lat2;
    }

    public Double getLat2()
    {
        return lat2;
    }
    public void setLon2(Double lon2)
    {
        this.lon2 = lon2;
    }

    public Double getLon2()
    {
        return lon2;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("crossId1", getCrossId1())
            .append("crossName1", getCrossName1())
            .append("lat1", getLat1())
            .append("lon1", getLon1())
            .append("crossId2", getCrossId2())
            .append("crossName2", getCrossName2())
            .append("lat2", getLat2())
            .append("lon2", getLon2())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
