package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

import java.util.List;

/**
 * 绿波线路对象 greenwave_info
 *
 * @author ruoyi
 * @date 2024-08-21
 */
@ApiModel(value="绿波线路")
public class GreenwaveInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long ID;

    /** 关键路口ID */
    @Excel(name = "关键路口ID")
    @ApiModelProperty(value="关键路口ID")
    private String keyCrossId;

    /** 绿波通行速度 */
    @Excel(name = "绿波通行速度")
    @ApiModelProperty(value="绿波通行速度")
    private Long throughSpeed;

    /** 绿波名称 */
    @Excel(name = "绿波名称")
    @ApiModelProperty(value="绿波名称")
    private String greenwaveName;

    @ApiModelProperty(value="绿波详细信息")
    private List<GreenwaveDetail> listDetail;
    public void setID(Long ID)
    {
        this.ID = ID;
    }

    public Long getID()
    {
        return ID;
    }
    public void setKeyCrossId(String keyCrossId)
    {
        this.keyCrossId = keyCrossId;
    }

    public String getKeyCrossId()
    {
        return keyCrossId;
    }
    public void setThroughSpeed(Long throughSpeed)
    {
        this.throughSpeed = throughSpeed;
    }

    public Long getThroughSpeed()
    {
        return throughSpeed;
    }

    public String getGreenwaveName() {
        return greenwaveName;
    }

    public void setGreenwaveName(String greenwaveName) {
        this.greenwaveName = greenwaveName;
    }

    public List<GreenwaveDetail> getListDetail() {
        return listDetail;
    }

    public void setListDetail(List<GreenwaveDetail> listDetail) {
        this.listDetail = listDetail;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getID())
            .append("keyCrossId", getKeyCrossId())
            .append("throughSpeed", getThroughSpeed())
            .append("greenwaveName", getGreenwaveName())
            .append("listDetail", getListDetail())
            .toString();
    }
}
