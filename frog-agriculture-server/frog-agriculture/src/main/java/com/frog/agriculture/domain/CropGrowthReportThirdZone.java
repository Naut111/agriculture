package com.frog.agriculture.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 第三次生长报告分区对象 crop_growth_report_third_zone
 */
public class CropGrowthReportThirdZone
{
    private Long zoneId;
    private Long reportThirdId;
    private String zoneName;
    private Integer totalPlants;
    private Integer emptyStalks;
    private String naturalDisaster;
    private String pestDisease;
    private String fertilizerEffect;
    private Integer sortOrder;

    public void setZoneId(Long zoneId) { this.zoneId = zoneId; }
    public Long getZoneId() { return zoneId; }
    public void setReportThirdId(Long reportThirdId) { this.reportThirdId = reportThirdId; }
    public Long getReportThirdId() { return reportThirdId; }
    public void setZoneName(String zoneName) { this.zoneName = zoneName; }
    public String getZoneName() { return zoneName; }
    public void setTotalPlants(Integer totalPlants) { this.totalPlants = totalPlants; }
    public Integer getTotalPlants() { return totalPlants; }
    public void setEmptyStalks(Integer emptyStalks) { this.emptyStalks = emptyStalks; }
    public Integer getEmptyStalks() { return emptyStalks; }
    public void setNaturalDisaster(String naturalDisaster) { this.naturalDisaster = naturalDisaster; }
    public String getNaturalDisaster() { return naturalDisaster; }
    public void setPestDisease(String pestDisease) { this.pestDisease = pestDisease; }
    public String getPestDisease() { return pestDisease; }
    public void setFertilizerEffect(String fertilizerEffect) { this.fertilizerEffect = fertilizerEffect; }
    public String getFertilizerEffect() { return fertilizerEffect; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }
    public Integer getSortOrder() { return sortOrder; }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("zoneId", getZoneId())
            .append("reportThirdId", getReportThirdId())
            .append("zoneName", getZoneName())
            .append("totalPlants", getTotalPlants())
            .append("emptyStalks", getEmptyStalks())
            .append("naturalDisaster", getNaturalDisaster())
            .append("pestDisease", getPestDisease())
            .append("fertilizerEffect", getFertilizerEffect())
            .append("sortOrder", getSortOrder())
            .toString();
    }
}
