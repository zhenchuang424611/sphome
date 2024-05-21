package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 ems_ts_controlers
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@ApiModel(value="【请填写功能名称】")
public class EmsTsControlers extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 12位交管部门机构代码+5位序号 */
    private String id;

    /** 产品制造商id */
    @Excel(name = "产品制造商id")
    @ApiModelProperty(value="产品制造商id")
    private Long emsId;

    /** 规格型号ID */
    @Excel(name = "规格型号ID")
    @ApiModelProperty(value="规格型号ID")
    private Long typeId;

    /** 通信协议版本ID */
    @Excel(name = "通信协议版本ID")
    @ApiModelProperty(value="通信协议版本ID")
    private Long protocolVerid;

    /** 产品序列号 */
    @Excel(name = "产品序列号")
    @ApiModelProperty(value="产品序列号")
    private String serialNo;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setEmsId(Long emsId)
    {
        this.emsId = emsId;
    }

    public Long getEmsId()
    {
        return emsId;
    }
    public void setTypeId(Long typeId)
    {
        this.typeId = typeId;
    }

    public Long getTypeId()
    {
        return typeId;
    }
    public void setProtocolVerid(Long protocolVerid)
    {
        this.protocolVerid = protocolVerid;
    }

    public Long getProtocolVerid()
    {
        return protocolVerid;
    }
    public void setSerialNo(String serialNo)
    {
        this.serialNo = serialNo;
    }

    public String getSerialNo()
    {
        return serialNo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getId())
            .append("emsId", getEmsId())
            .append("typeId", getTypeId())
            .append("protocolVerid", getProtocolVerid())
            .append("serialNo", getSerialNo())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
