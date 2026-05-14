package com.frog.agriculture.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.frog.common.annotation.Excel;
import com.frog.common.core.domain.TenantEntity;

/**
 * 种植计划对象 land_plant_plan
 * 
 * @author nealtsiao
 * @date 2026-04-21
 */
public class LandPlantPlan extends TenantEntity
{
    private static final long serialVersionUID = 1L;

    /** 计划 ID */
    private Long planId;

    /** 地块 ID */
    @Excel(name = "地块 ID")
    private Long landId;

    /** 地块名称 */
    @Excel(name = "地块名称")
    private String landName;

    /** 种质资源 ID */
    @Excel(name = "种质资源 ID")
    private Long germplasmId;

    /** 品种名称 */
    @Excel(name = "品种名称")
    private String varietyName;

    /** 种植模式 */
    @Excel(name = "种植模式")
    private String plantMode;

    /** 种植密度（株/亩） */
    @Excel(name = "种植密度")
    private BigDecimal plantDensity;

    /** 种植垄距（cm） */
    @Excel(name = "种植垄距")
    private BigDecimal rowSpacing;

    /** 种植株距（cm） */
    @Excel(name = "种植株距")
    private BigDecimal plantSpacing;

    /** 播种深度（cm） */
    @Excel(name = "播种深度")
    private BigDecimal sowingDepth;

    /** 滴灌带铺设深度（cm） */
    @Excel(name = "滴灌带铺设深度")
    private BigDecimal dripDepth;

    /** 底肥用量（斤/亩） */
    @Excel(name = "底肥用量")
    private BigDecimal baseFertilizer;

    /** 口肥用量（斤/亩） */
    @Excel(name = "口肥用量")
    private BigDecimal oralFertilizer;

    /** 种植计划图片（多张图片 URL，逗号分隔） */
    @Excel(name = "种植计划图片")
    private String plantImages;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    /** 删除标志 */
    private String delFlag;

    public void setPlanId(Long planId) 
    {
        this.planId = planId;
    }

    public Long getPlanId() 
    {
        return planId;
    }
    public void setLandId(Long landId) 
    {
        this.landId = landId;
    }

    public Long getLandId() 
    {
        return landId;
    }
    public void setLandName(String landName) 
    {
        this.landName = landName;
    }

    public String getLandName() 
    {
        return landName;
    }
    public void setGermplasmId(Long germplasmId) 
    {
        this.germplasmId = germplasmId;
    }

    public Long getGermplasmId() 
    {
        return germplasmId;
    }
    public void setVarietyName(String varietyName) 
    {
        this.varietyName = varietyName;
    }

    public String getVarietyName() 
    {
        return varietyName;
    }
    public void setPlantMode(String plantMode) 
    {
        this.plantMode = plantMode;
    }

    public String getPlantMode() 
    {
        return plantMode;
    }
    public void setPlantDensity(BigDecimal plantDensity) 
    {
        this.plantDensity = plantDensity;
    }

    public BigDecimal getPlantDensity() 
    {
        return plantDensity;
    }
    public void setRowSpacing(BigDecimal rowSpacing) 
    {
        this.rowSpacing = rowSpacing;
    }

    public BigDecimal getRowSpacing() 
    {
        return rowSpacing;
    }
    public void setPlantSpacing(BigDecimal plantSpacing) 
    {
        this.plantSpacing = plantSpacing;
    }

    public BigDecimal getPlantSpacing() 
    {
        return plantSpacing;
    }
    public void setSowingDepth(BigDecimal sowingDepth) 
    {
        this.sowingDepth = sowingDepth;
    }

    public BigDecimal getSowingDepth() 
    {
        return sowingDepth;
    }
    public void setDripDepth(BigDecimal dripDepth) 
    {
        this.dripDepth = dripDepth;
    }

    public BigDecimal getDripDepth() 
    {
        return dripDepth;
    }
    public void setBaseFertilizer(BigDecimal baseFertilizer) 
    {
        this.baseFertilizer = baseFertilizer;
    }

    public BigDecimal getBaseFertilizer() 
    {
        return baseFertilizer;
    }
    public void setOralFertilizer(BigDecimal oralFertilizer) 
    {
        this.oralFertilizer = oralFertilizer;
    }

    public BigDecimal getOralFertilizer() 
    {
        return oralFertilizer;
    }
    public void setPlantImages(String plantImages) 
    {
        this.plantImages = plantImages;
    }

    public String getPlantImages() 
    {
        return plantImages;
    }
    public void setRemark(String remark) 
    {
        this.remark = remark;
    }

    public String getRemark() 
    {
        return remark;
    }
    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("planId", getPlanId())
            .append("landId", getLandId())
            .append("landName", getLandName())
            .append("germplasmId", getGermplasmId())
            .append("varietyName", getVarietyName())
            .append("plantMode", getPlantMode())
            .append("plantDensity", getPlantDensity())
            .append("rowSpacing", getRowSpacing())
            .append("plantSpacing", getPlantSpacing())
            .append("sowingDepth", getSowingDepth())
            .append("dripDepth", getDripDepth())
            .append("baseFertilizer", getBaseFertilizer())
            .append("oralFertilizer", getOralFertilizer())
            .append("plantImages", getPlantImages())
            .append("remark", getRemark())
            .append("companyId", getCompanyId())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
