package com.frog.agriculture.domain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.frog.common.core.domain.TenantEntity;

/**
 * 第三次田间作物生长报告对象 crop_growth_report_third
 */
public class CropGrowthReportThird extends TenantEntity
{
    private static final long serialVersionUID = 1L;

    private Long reportThirdId;
    private Long landId;
    private String landName;
    private Integer zoneCount;
    private String yieldEstimate;
    private BigDecimal yieldReducePercent;
    private String surveyor;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date surveyDate;
    private String remark;
    private String delFlag;
    
    private List<CropGrowthReportThirdZone> zones;

    public void setReportThirdId(Long reportThirdId) { this.reportThirdId = reportThirdId; }
    public Long getReportThirdId() { return reportThirdId; }
    public void setLandId(Long landId) { this.landId = landId; }
    public Long getLandId() { return landId; }
    public void setLandName(String landName) { this.landName = landName; }
    public String getLandName() { return landName; }
    public void setZoneCount(Integer zoneCount) { this.zoneCount = zoneCount; }
    public Integer getZoneCount() { return zoneCount; }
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
    public List<CropGrowthReportThirdZone> getZones() { return zones; }
    public void setZones(List<CropGrowthReportThirdZone> zones) { this.zones = zones; }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("reportThirdId", getReportThirdId())
            .append("landId", getLandId())
            .append("landName", getLandName())
            .append("zoneCount", getZoneCount())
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
