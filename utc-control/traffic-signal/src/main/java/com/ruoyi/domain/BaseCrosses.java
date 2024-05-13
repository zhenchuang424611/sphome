package com.ruoyi.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 路口信息对象 base_crosses
 * 
 * @author ruoyi
 * @date 2024-05-14
 */
@ApiModel(value="路口信息")
public class BaseCrosses extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 路口ID全局唯一区域ID码+5-sn */
    private String ID;

    /** 区域ID码[6+3]+3 */
    @Excel(name = "区域ID码[6+3]+3")
    @ApiModelProperty(value="区域ID码[6+3]+3")
    private String regionId;

    /** 信号机ID码 TCC12+5 */
    @Excel(name = "信号机ID码 TCC12+5")
    @ApiModelProperty(value="信号机ID码 TCC12+5")
    private String tsControlerId;

    /** 路口名称 */
    @Excel(name = "路口名称")
    @ApiModelProperty(value="路口名称")
    private String crossName;

    /** 路口特征 */
    @Excel(name = "路口特征")
    @ApiModelProperty(value="路口特征")
    private String FEATURE;

    /** 是否关键路口：1，是；0，不是 */
    @Excel(name = "是否关键路口：1，是；0，不是")
    @ApiModelProperty(value="是否关键路口：1，是；0，不是")
    private Integer isKey;

    /** 纬度 */
    @Excel(name = "纬度")
    @ApiModelProperty(value="纬度")
    private BigDecimal LAT;

    /** 经度 */
    @Excel(name = "经度")
    @ApiModelProperty(value="经度")
    private BigDecimal LON;

    /** 路口渠化图片 */
    @Excel(name = "路口渠化图片")
    @ApiModelProperty(value="路口渠化图片")
    private String IMAGE;

    /** 矢量图二进制存储 */
    @Excel(name = "矢量图二进制存储")
    @ApiModelProperty(value="矢量图二进制存储")
    private String VECTOGRAM;

    public void setID(String ID) 
    {
        this.ID = ID;
    }

    public String getID() 
    {
        return ID;
    }
    public void setRegionId(String regionId) 
    {
        this.regionId = regionId;
    }

    public String getRegionId() 
    {
        return regionId;
    }
    public void setTsControlerId(String tsControlerId) 
    {
        this.tsControlerId = tsControlerId;
    }

    public String getTsControlerId() 
    {
        return tsControlerId;
    }
    public void setCrossName(String crossName) 
    {
        this.crossName = crossName;
    }

    public String getCrossName() 
    {
        return crossName;
    }
    public void setFEATURE(String FEATURE) 
    {
        this.FEATURE = FEATURE;
    }

    public String getFEATURE() 
    {
        return FEATURE;
    }
    public void setIsKey(Integer isKey) 
    {
        this.isKey = isKey;
    }

    public Integer getIsKey() 
    {
        return isKey;
    }
    public void setLAT(BigDecimal LAT) 
    {
        this.LAT = LAT;
    }

    public BigDecimal getLAT() 
    {
        return LAT;
    }
    public void setLON(BigDecimal LON) 
    {
        this.LON = LON;
    }

    public BigDecimal getLON() 
    {
        return LON;
    }
    public void setIMAGE(String IMAGE) 
    {
        this.IMAGE = IMAGE;
    }

    public String getIMAGE() 
    {
        return IMAGE;
    }
    public void setVECTOGRAM(String VECTOGRAM) 
    {
        this.VECTOGRAM = VECTOGRAM;
    }

    public String getVECTOGRAM() 
    {
        return VECTOGRAM;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ID", getID())
            .append("regionId", getRegionId())
            .append("tsControlerId", getTsControlerId())
            .append("crossName", getCrossName())
            .append("FEATURE", getFEATURE())
            .append("isKey", getIsKey())
            .append("LAT", getLAT())
            .append("LON", getLON())
            .append("IMAGE", getIMAGE())
            .append("VECTOGRAM", getVECTOGRAM())
            .toString();
    }
}
