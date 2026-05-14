package com.frog.agriculture.domain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.frog.common.annotation.Excel;
import com.frog.common.core.domain.TenantEntity;

/**
 * 第一次田间作物生长报告对象 crop_growth_report_first
 */
public class CropGrowthReportFirst extends TenantEntity
{
    private static final long serialVersionUID = 1L;

    private Long reportFirstId;
    private Long landId;
    private String landName;
    private Integer groupCount;
    private BigDecimal ridgeWidth;
    private String weedControlEffect;
    private String neatness;
    private String hasPestDisease;
    private String surveyor;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date surveyDate;
    private String remark;
    private String images;
    private String delFlag;
    
    private List<CropGrowthReportFirstGroup> groups;

    public void setReportFirstId(Long reportFirstId) { this.reportFirstId = reportFirstId; }
    public Long getReportFirstId() { return reportFirstId; }
    public void setLandId(Long landId) { this.landId = landId; }
    public Long getLandId() { return landId; }
    public void setLandName(String landName) { this.landName = landName; }
    public String getLandName() { return landName; }
    public void setGroupCount(Integer groupCount) { this.groupCount = groupCount; }
    public Integer getGroupCount() { return groupCount; }
    public void setRidgeWidth(BigDecimal ridgeWidth) { this.ridgeWidth = ridgeWidth; }
    public BigDecimal getRidgeWidth() { return ridgeWidth; }
    public void setWeedControlEffect(String weedControlEffect) { this.weedControlEffect = weedControlEffect; }
    public String getWeedControlEffect() { return weedControlEffect; }
    public void setNeatness(String neatness) { this.neatness = neatness; }
    public String getNeatness() { return neatness; }
    public void setHasPestDisease(String hasPestDisease) { this.hasPestDisease = hasPestDisease; }
    public String getHasPestDisease() { return hasPestDisease; }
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
    public List<CropGrowthReportFirstGroup> getGroups() { return groups; }
    public void setGroups(List<CropGrowthReportFirstGroup> groups) { this.groups = groups; }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("reportFirstId", getReportFirstId())
            .append("landId", getLandId())
            .append("landName", getLandName())
            .append("groupCount", getGroupCount())
            .append("ridgeWidth", getRidgeWidth())
            .append("weedControlEffect", getWeedControlEffect())
            .append("neatness", getNeatness())
            .append("hasPestDisease", getHasPestDisease())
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
