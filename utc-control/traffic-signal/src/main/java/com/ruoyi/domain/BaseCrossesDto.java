package com.ruoyi.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

@ApiModel(value = "路口所有信息（包含详细分支、灯组、车道）")
public class BaseCrossesDto extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 路口id */
    private Long id;

    /** 路口名称 */
    private String crossName;

    /** 分支信息 */
    private List<BaseBranchesDto> listBaseBranchDto;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCrossName() {
        return crossName;
    }

    public void setCrossName(String crossName) {
        this.crossName = crossName;
    }

    public List<BaseBranchesDto> getListBaseBranchDto() {
        return listBaseBranchDto;
    }

    public void setListBaseBranchDto(List<BaseBranchesDto> listBaseBranchDto) {
        this.listBaseBranchDto = listBaseBranchDto;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("crossName", getCrossName())
            .append("listBaseBranchDto", getListBaseBranchDto())
            .toString();
    }
}
