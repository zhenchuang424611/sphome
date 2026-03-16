package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class PersonalInformation {
    private static final long serialVersionUID = 1L;

    private Long id;

    private String name;

    private Long math_score;

    private Long chinese_score;

    private Long english_score;

    private Long biology_score;

    private Long physics_score;

    private Long chemistry_score;

    private Long history_score;

    private Long geography_score;

    private Long politics_score;


    // 快捷键 shift+alt+数字键盘的数字0（右边的）
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getMath_score() {
        return math_score;
    }

    public void setMath_score(Long math_score) {
        this.math_score = math_score;
    }

    public Long getChinese_score() {
        return chinese_score;
    }

    public void setChinese_score(Long chinese_score) {
        this.chinese_score = chinese_score;
    }

    public Long getEnglish_score() {
        return english_score;
    }

    public void setEnglish_score(Long english_score) {
        this.english_score = english_score;
    }

    public Long getBiology_score() {
        return biology_score;
    }

    public void setBiology_score(Long biology_score) {
        this.biology_score = biology_score;
    }

    public Long getPhysics_score() {
        return physics_score;
    }

    public void setPhysics_score(Long physics_score) {
        this.physics_score = physics_score;
    }

    public Long getChemistry_score() {
        return chemistry_score;
    }

    public void setChemistry_score(Long chemistry_score) {
        this.chemistry_score = chemistry_score;
    }

    public Long getHistory_score() {
        return history_score;
    }

    public void setHistory_score(Long history_score) {
        this.history_score = history_score;
    }

    public Long getGeography_score() {
        return geography_score;
    }

    public void setGeography_score(Long geography_score) {
        this.geography_score = geography_score;
    }

    public Long getPolitics_score() {
        return politics_score;
    }

    public void setPolitics_score(Long politics_score) {
        this.politics_score = politics_score;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("ID", getId())
                .append("name", getName())
                .append("math_score", getMath_score())
                .append("chinese_score", getChinese_score())
                .append("english_score", getEnglish_score())
                .append("biology_score", getBiology_score())
                .append("physics_score", getPhysics_score())
                .append("chemistry_score", getChemistry_score())
                .append("history_score", getHistory_score())
                .append("geography_score", getGeography_score())
                .append("politics_score", getPolitics_score())
                .toString();
    }

}
