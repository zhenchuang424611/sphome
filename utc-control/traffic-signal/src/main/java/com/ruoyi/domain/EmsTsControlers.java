package com.ruoyi.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 信号机对象 ems_ts_controlers
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@ApiModel(value="信号机")
public class EmsTsControlers extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 12位交管部门机构代码+5位序号 */
    private Long id;

    /** 路口id */
    @ApiModelProperty(value = "路口id")
    private String crossId;

    /** 路口名 */
    @Excel(name = "路口名")
    @ApiModelProperty(value = "路口名")
    private String crossName;

    /** 区域id */
    @Excel(name = "区域id")
    @ApiModelProperty(value = "区域id")
    private Long areaId;

    /** 所属区域 */
    @Excel(name = "所属区域")
    @ApiModelProperty(value = "所属区域")
    private String areaName;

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

    @Excel(name = "信号机状态")
    @ApiModelProperty(value = "信号机状态")
    private Long emsStatus;

    @Excel(name = "项目名称")
    @ApiModelProperty(value = "项目名称")
    private String projectName;

    @Excel(name = "施工单位")
    @ApiModelProperty(value = "施工单位")
    private String constructUnit;

    @Excel(name = "录入人")
    @ApiModelProperty(value = "录入人")
    private String enterBy;

    @Excel(name = "录入人联系方式")
    @ApiModelProperty(value = "录入人联系方式")
    private String enterTel;

//    @ApiModelProperty(value = "信号机制造商信息")
//    private EmsInfo emsInfo;
//
//    @ApiModelProperty(value = "信号机类型编码表")
//    private EmsTsControlerTypes emsTsControlerTypes;

    @Excel(name = "信号机ip")
    @ApiModelProperty(value = "信号机ip")
    private String signalIp;

    @Excel(name = "信号机制造商名称")
    @ApiModelProperty(value = "信号机制造商名")
    private String emsInfoName;

    @Excel(name = "信号机类型名称")
    @ApiModelProperty(value = "信号机类型名")
    private String emsTsControlerTypesName;

    public String getCrossId() {
        return crossId;
    }

    public void setCrossId(String crossId) {
        this.crossId = crossId;
    }

    public String getCrossName() {
        return crossName;
    }

    public void setCrossName(String crossName) {
        this.crossName = crossName;
    }

    public Long getAreaId() {
        return areaId;
    }

    public void setAreaId(Long areaId) {
        this.areaId = areaId;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public Long getEmsStatus() {
        return emsStatus;
    }

    public void setEmsStatus(Long status) {
        this.emsStatus = status;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getConstructUnit() {
        return constructUnit;
    }

    public void setConstructUnit(String constructUnit) {
        this.constructUnit = constructUnit;
    }

    public String getEnterBy() {
        return enterBy;
    }

    public void setEnterBy(String enterBy) {
        this.enterBy = enterBy;
    }

    public String getEnterTel() {
        return enterTel;
    }

    public void setEnterTel(String enterTel) {
        this.enterTel = enterTel;
    }

    public String getEmsInfoName() {
        return emsInfoName;
    }

    public void setEmsInfoName(String emsInfoName) {
        this.emsInfoName = emsInfoName;
    }

    public String getEmsTsControlerTypesName() {
        return emsTsControlerTypesName;
    }

    public void setEmsTsControlerTypesName(String emsTsControlerTypesName) {
        this.emsTsControlerTypesName = emsTsControlerTypesName;
    }

    public String getSignalIp() {
        return signalIp;
    }

    public void setSignalIp(String signalIp) {
        this.signalIp = signalIp;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getId())
            .append("crossId", getCrossId())
            .append("crossName", getCrossName())
            .append("areaId", getAreaId())
            .append("areaName", getAreaName())
            .append("emsId", getEmsId())
            .append("typeId", getTypeId())
            .append("protocolVerid", getProtocolVerid())
            .append("serialNo", getSerialNo())
            .append("emsStatus", getEmsStatus())
            .append("projectName", getProjectName())
            .append("constructUnit", getConstructUnit())
            .append("enterBy", getEnterBy())
            .append("enterTel", getEnterTel())
            .append("signalIp", getSignalIp())
            .append("emsInfoName", getEmsInfoName())
            .append("emsTsControlerTypesName", getEmsTsControlerTypesName())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
