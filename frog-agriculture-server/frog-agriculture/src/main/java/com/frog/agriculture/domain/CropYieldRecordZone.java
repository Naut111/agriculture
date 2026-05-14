package com.frog.agriculture.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 作物测产记录分区对象 crop_yield_record_zone
 */
public class CropYieldRecordZone
{
    private Long zoneId;
    private Long yieldRecordId;
    private String zoneName;
    private Integer effectiveEars;
    private Integer sortOrder;

    public void setZoneId(Long zoneId) { this.zoneId = zoneId; }
    public Long getZoneId() { return zoneId; }
    public void setYieldRecordId(Long yieldRecordId) { this.yieldRecordId = yieldRecordId; }
    public Long getYieldRecordId() { return yieldRecordId; }
    public void setZoneName(String zoneName) { this.zoneName = zoneName; }
    public String getZoneName() { return zoneName; }
    public void setEffectiveEars(Integer effectiveEars) { this.effectiveEars = effectiveEars; }
    public Integer getEffectiveEars() { return effectiveEars; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }
    public Integer getSortOrder() { return sortOrder; }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("zoneId", getZoneId())
            .append("yieldRecordId", getYieldRecordId())
            .append("zoneName", getZoneName())
            .append("effectiveEars", getEffectiveEars())
            .append("sortOrder", getSortOrder())
            .toString();
    }
}
