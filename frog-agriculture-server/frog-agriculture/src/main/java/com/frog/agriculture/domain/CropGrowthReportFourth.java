package com.frog.agriculture.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.frog.common.core.domain.TenantEntity;

/**
 * 第四次田间作物生长报告对象 crop_growth_report_fourth
 */
public class CropGrowthReportFourth extends TenantEntity
{
    private static final long serialVersionUID = 1L;

    private Long reportFourthId;
    private Long landId;
    private String landName;
    private String maturity;
    private String naturalDisasterName;
    private BigDecimal naturalDisasterArea;
    private String diseaseName;
    private BigDecimal diseaseArea;
    private String pestName;
    private BigDecimal pestArea;
    private String yieldEstimate;
    private BigDecimal yieldReducePercent;
    private String surveyor;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date surveyDate;
    private String remark;
    private String images;
    private String delFlag;

    public void setReportFourthId(Long reportFourthId) { this.reportFourthId = reportFourthId; }
    public Long getReportFourthId() { return reportFourthId; }
    public void setLandId(Long landId) { this.landId = landId; }
    public Long getLandId() { return landId; }
    public void setLandName(String landName) { this.landName = landName; }
    public String getLandName() { return landName; }
    public void setMaturity(String maturity) { this.maturity = maturity; }
    public String getMaturity() { return maturity; }
    public void setNaturalDisasterName(String naturalDisasterName) { this.naturalDisasterName = naturalDisasterName; }
    public String getNaturalDisasterName() { return naturalDisasterName; }
    public void setNaturalDisasterArea(BigDecimal naturalDisasterArea) { this.naturalDisasterArea = naturalDisasterArea; }
    public BigDecimal getNaturalDisasterArea() { return naturalDisasterArea; }
    public void setDiseaseName(String diseaseName) { this.diseaseName = diseaseName; }
    public String getDiseaseName() { return diseaseName; }
    public void setDiseaseArea(BigDecimal diseaseArea) { this.diseaseArea = diseaseArea; }
    public BigDecimal getDiseaseArea() { return diseaseArea; }
    public void setPestName(String pestName) { this.pestName = pestName; }
    public String getPestName() { return pestName; }
    public void setPestArea(BigDecimal pestArea) { this.pestArea = pestArea; }
    public BigDecimal getPestArea() { return pestArea; }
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
    public void setImages(String images) { this.images = images; }
    public String getImages() { return images; }
    public void setDelFlag(String delFlag) { this.delFlag = delFlag; }
    public String getDelFlag() { return delFlag; }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("reportFourthId", getReportFourthId())
            .append("landId", getLandId())
            .append("landName", getLandName())
            .append("maturity", getMaturity())
            .append("naturalDisasterName", getNaturalDisasterName())
            .append("naturalDisasterArea", getNaturalDisasterArea())
            .append("diseaseName", getDiseaseName())
            .append("diseaseArea", getDiseaseArea())
            .append("pestName", getPestName())
            .append("pestArea", getPestArea())
            .append("yieldEstimate", getYieldEstimate())
            .append("yieldReducePercent", getYieldReducePercent())
            .append("surveyor", getSurveyor())
            .append("surveyDate", getSurveyDate())
            .append("remark", getRemark())
            .append("images", getImages())
            .append("companyId", getCompanyId())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
