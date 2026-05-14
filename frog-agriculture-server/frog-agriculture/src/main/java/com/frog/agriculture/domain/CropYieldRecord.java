package com.frog.agriculture.domain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.frog.common.core.domain.TenantEntity;

/**
 * 作物测产记录对象 crop_yield_record
 */
public class CropYieldRecord extends TenantEntity
{
    private static final long serialVersionUID = 1L;

    private Long yieldRecordId;
    private Long landId;
    private String landName;
    private Integer zoneCount;
    private BigDecimal yieldPerMu;
    private BigDecimal yieldPerHectare;
    private Integer grainsPerEar;
    private BigDecimal hundredGrainWeight;
    private Integer effectiveEarsPerMu;
    private BigDecimal moistureContent;
    private String surveyor;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date surveyDate;
    private String remark;
    private String delFlag;
    
    private List<CropYieldRecordZone> zones;

    public void setYieldRecordId(Long yieldRecordId) { this.yieldRecordId = yieldRecordId; }
    public Long getYieldRecordId() { return yieldRecordId; }
    public void setLandId(Long landId) { this.landId = landId; }
    public Long getLandId() { return landId; }
    public void setLandName(String landName) { this.landName = landName; }
    public String getLandName() { return landName; }
    public void setZoneCount(Integer zoneCount) { this.zoneCount = zoneCount; }
    public Integer getZoneCount() { return zoneCount; }
    public void setYieldPerMu(BigDecimal yieldPerMu) { this.yieldPerMu = yieldPerMu; }
    public BigDecimal getYieldPerMu() { return yieldPerMu; }
    public void setYieldPerHectare(BigDecimal yieldPerHectare) { this.yieldPerHectare = yieldPerHectare; }
    public BigDecimal getYieldPerHectare() { return yieldPerHectare; }
    public void setGrainsPerEar(Integer grainsPerEar) { this.grainsPerEar = grainsPerEar; }
    public Integer getGrainsPerEar() { return grainsPerEar; }
    public void setHundredGrainWeight(BigDecimal hundredGrainWeight) { this.hundredGrainWeight = hundredGrainWeight; }
    public BigDecimal getHundredGrainWeight() { return hundredGrainWeight; }
    public void setEffectiveEarsPerMu(Integer effectiveEarsPerMu) { this.effectiveEarsPerMu = effectiveEarsPerMu; }
    public Integer getEffectiveEarsPerMu() { return effectiveEarsPerMu; }
    public void setMoistureContent(BigDecimal moistureContent) { this.moistureContent = moistureContent; }
    public BigDecimal getMoistureContent() { return moistureContent; }
    public void setSurveyor(String surveyor) { this.surveyor = surveyor; }
    public String getSurveyor() { return surveyor; }
    public void setSurveyDate(Date surveyDate) { this.surveyDate = surveyDate; }
    public Date getSurveyDate() { return surveyDate; }
    public void setRemark(String remark) { this.remark = remark; }
    public String getRemark() { return remark; }
    public void setDelFlag(String delFlag) { this.delFlag = delFlag; }
    public String getDelFlag() { return delFlag; }
    public List<CropYieldRecordZone> getZones() { return zones; }
    public void setZones(List<CropYieldRecordZone> zones) { this.zones = zones; }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("yieldRecordId", getYieldRecordId())
            .append("landId", getLandId())
            .append("landName", getLandName())
            .append("zoneCount", getZoneCount())
            .append("yieldPerMu", getYieldPerMu())
            .append("yieldPerHectare", getYieldPerHectare())
            .append("grainsPerEar", getGrainsPerEar())
            .append("hundredGrainWeight", getHundredGrainWeight())
            .append("effectiveEarsPerMu", getEffectiveEarsPerMu())
            .append("moistureContent", getMoistureContent())
            .append("surveyor", getSurveyor())
            .append("surveyDate", getSurveyDate())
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
