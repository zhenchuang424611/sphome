package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 ems_ts_controler_types
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@ApiModel(value="【请填写功能名称】")
public class EmsTsControlerTypes extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 信号机类型编码 */
    @Excel(name = "信号机类型编码")
    @ApiModelProperty(value="信号机类型编码")
    private String code;

    /** 信号机类型名称 */
    @Excel(name = "信号机类型名称")
    @ApiModelProperty(value="信号机类型名称")
    private String name;

    /** 备注 */
    @Excel(name = "备注")
    @ApiModelProperty(value="备注")
    private String comments;

    /** 产品制造商ID */
    @Excel(name = "产品制造商ID")
    @ApiModelProperty(value="产品制造商ID")
    private Long emsId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public void setEmsId(Long emsId)
    {
        this.emsId = emsId;
    }

    public Long getEmsId()
    {
        return emsId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getId())
            .append("CODE", getCode())
            .append("NAME", getName())
            .append("COMMENTS", getComments())
            .append("emsId", getEmsId())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
