package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

import java.util.List;

/**
 * 【请填写功能名称】对象 school_list
 *
 *
 * @date 2024-10-31
 */
@ApiModel(value="【请填写功能名称】")
public class SchoolList extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long schoolId;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private String schoolName;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Long limitNumber;

    @ApiModelProperty(value="学生列表")
    private List<SchoolStudent> schoolStudentList;

    public void setSchoolId(Long schoolId)
    {
        this.schoolId = schoolId;
    }

    public Long getSchoolId()
    {
        return schoolId;
    }
    public void setSchoolName(String schoolName)
    {
        this.schoolName = schoolName;
    }

    public String getSchoolName()
    {
        return schoolName;
    }
    public void setLimitNumber(Long limitNumber)
    {
        this.limitNumber = limitNumber;
    }

    public Long getLimitNumber()
    {
        return limitNumber;
    }

    public List<SchoolStudent> getSchoolStudentList() {
        return schoolStudentList;
    }

    public void setSchoolStudentList(List<SchoolStudent> schoolStudentList) {
        this.schoolStudentList = schoolStudentList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("schoolId", getSchoolId())
            .append("schoolName", getSchoolName())
            .append("limitNumber", getLimitNumber())
            .append("schoolStudentList", getSchoolStudentList())
            .toString();
    }
}
