package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 person_information
 * 
 *
 * @date 2024-10-27
 */
@ApiModel(value="【请填写功能名称】")
public class PersonInformation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private String name;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Long mathScore;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Long chineseScore;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Long englishScore;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Long physics;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Long chemistryScore;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Long historyScore;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Long politicsScore;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Long totalScore;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty(value="${comment}")
    private Long examId;

    private String examName;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getMathScore() {
        return mathScore;
    }

    public void setMathScore(Long mathScore) {
        this.mathScore = mathScore;
    }

    public Long getChineseScore() {
        return chineseScore;
    }

    public void setChineseScore(Long chineseScore) {
        this.chineseScore = chineseScore;
    }

    public Long getEnglishScore() {
        return englishScore;
    }

    public void setEnglishScore(Long englishScore) {
        this.englishScore = englishScore;
    }

    public Long getPhysics() {
        return physics;
    }

    public void setPhysics(Long physics) {
        this.physics = physics;
    }

    public Long getChemistryScore() {
        return chemistryScore;
    }

    public void setChemistryScore(Long chemistryScore) {
        this.chemistryScore = chemistryScore;
    }

    public Long getHistoryScore() {
        return historyScore;
    }

    public void setHistoryScore(Long historyScore) {
        this.historyScore = historyScore;
    }

    public Long getPoliticsScore() {
        return politicsScore;
    }

    public void setPoliticsScore(Long politicsScore) {
        this.politicsScore = politicsScore;
    }

    public Long getTotalScore() {
        return totalScore;
    }

    public void setTotalScore(Long totalScore) {
        this.totalScore = totalScore;
    }

    public Long getExamId() {
        return examId;
    }

    public void setExamId(Long examId) {
        this.examId = examId;
    }

    public String getExamName() {
        return examName;
    }

    public void setExamName(String examName) {
        this.examName = examName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("name", getName())
            .append("mathScore", getMathScore())
            .append("chineseScore", getChineseScore())
            .append("englishScore", getEnglishScore())
            .append("physics", getPhysics())
            .append("chemistryScore", getChemistryScore())
            .append("historyScore", getHistoryScore())
            .append("politicsScore", getPoliticsScore())
            .append("totalScore", getTotalScore())
            .append("examId", getExamId())
            .append("examName", getExamName())
            .toString();
    }
}
