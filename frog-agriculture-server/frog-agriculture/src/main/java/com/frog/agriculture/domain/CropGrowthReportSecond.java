package com.frog.agriculture.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.frog.common.core.domain.TenantEntity;

/**
 * 第二次田间作物生长报告对象 crop_growth_report_second
 */
public class CropGrowthReportSecond extends TenantEntity
{
    private static final long serialVersionUID = 1L;

    private Long reportSecondId;
    private Long landId;
    private String landName;
    private String pestDisease;
    private String pestDiseaseImages;
    private String weedCondition;
    private String weedImages;
    private String seedlingGrowth;
    private String seedlingImages;
    private String fertilizerEffect;
    private String fertilizerImages;
    private String naturalDisaster;
    private String yieldEstimate;
    private BigDecimal yieldReducePercent;
    private String surveyor;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date surveyDate;
    private String remark;
    private String delFlag;

    public void setReportSecondId(Long reportSecondId) { this.reportSecondId = reportSecondId; }
    public Long getReportSecondId() { return reportSecondId; }
    public void setLandId(Long landId) { this.landId = landId; }
    public Long getLandId() { return landId; }
    public void setLandName(String landName) { this.landName = landName; }
    public String getLandName() { return landName; }
    public void setPestDisease(String pestDisease) { this.pestDisease = pestDisease; }
    public String getPestDisease() { return pestDisease; }
    public void setPestDiseaseImages(String pestDiseaseImages) { this.pestDiseaseImages = pestDiseaseImages; }
    public String getPestDiseaseImages() { return pestDiseaseImages; }
    public void setWeedCondition(String weedCondition) { this.weedCondition = weedCondition; }
    public String getWeedCondition() { return weedCondition; }
    public void setWeedImages(String weedImages) { this.weedImages = weedImages; }
    public String getWeedImages() { return weedImages; }
    public void setSeedlingGrowth(String seedlingGrowth) { this.seedlingGrowth = seedlingGrowth; }
    public String getSeedlingGrowth() { return seedlingGrowth; }
    public void setSeedlingImages(String seedlingImages) { this.seedlingImages = seedlingImages; }
    public String getSeedlingImages() { return seedlingImages; }
    public void setFertilizerEffect(String fertilizerEffect) { this.fertilizerEffect = fertilizerEffect; }
    public String getFertilizerEffect() { return fertilizerEffect; }
    public void setFertilizerImages(String fertilizerImages) { this.fertilizerImages = fertilizerImages; }
    public String getFertilizerImages() { return fertilizerImages; }
    public void setNaturalDisaster(String naturalDisaster) { this.naturalDisaster = naturalDisaster; }
    public String getNaturalDisaster() { return naturalDisaster; }
    public void setYieldEstimate(String yieldEstimate) { this.yieldEstimate = yieldEstimate; }
    public String getYieldEstimate() { return yieldEstimate; }
    public void setYieldReducePercent(BigDecimal yieldReducePercent) { this.yieldReducePercent = yieldReducePercent; }
    public BigDecimal getYieldReducePercent() { return yieldReducePercent; }
    public void setSurveyor(String surveyor) { this.surveyor = surveyor; }
    public String getSurveyor() { return surveyor; }
    public void setSurveyDate(Date surveyDate) { this.surveyDate = surveyDate; }
    public Date getSurveyDate() { return surveyDate; }
    public void setRemark(String remark) { this.remark = remark; }
    public String getRemark() { return remark; }
    public void setDelFlag(String delFlag) { this.delFlag = delFlag; }
    public String getDelFlag() { return delFlag; }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("reportSecondId", getReportSecondId())
            .append("landId", getLandId())
            .append("landName", getLandName())
            .append("pestDisease", getPestDisease())
            .append("pestDiseaseImages", getPestDiseaseImages())
            .append("weedCondition", getWeedCondition())
            .append("weedImages", getWeedImages())
            .append("seedlingGrowth", getSeedlingGrowth())
            .append("seedlingImages", getSeedlingImages())
            .append("fertilizerEffect", getFertilizerEffect())
            .append("fertilizerImages", getFertilizerImages())
            .append("naturalDisaster", getNaturalDisaster())
            .append("yieldEstimate", getYieldEstimate())
            .append("yieldReducePercent", getYieldReducePercent())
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
