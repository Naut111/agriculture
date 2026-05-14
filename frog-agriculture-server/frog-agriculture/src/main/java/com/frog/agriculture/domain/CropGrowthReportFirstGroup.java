package com.frog.agriculture.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 第一次生长报告分组对象 crop_growth_report_first_group
 */
public class CropGrowthReportFirstGroup
{
    private Long groupId;
    private Long reportFirstId;
    private String groupName;
    private Integer plantCountLeft;
    private Integer plantCountRight;
    private Integer sortOrder;

    public void setGroupId(Long groupId) { this.groupId = groupId; }
    public Long getGroupId() { return groupId; }
    public void setReportFirstId(Long reportFirstId) { this.reportFirstId = reportFirstId; }
    public Long getReportFirstId() { return reportFirstId; }
    public void setGroupName(String groupName) { this.groupName = groupName; }
    public String getGroupName() { return groupName; }
    public void setPlantCountLeft(Integer plantCountLeft) { this.plantCountLeft = plantCountLeft; }
    public Integer getPlantCountLeft() { return plantCountLeft; }
    public void setPlantCountRight(Integer plantCountRight) { this.plantCountRight = plantCountRight; }
    public Integer getPlantCountRight() { return plantCountRight; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }
    public Integer getSortOrder() { return sortOrder; }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("groupId", getGroupId())
            .append("reportFirstId", getReportFirstId())
            .append("groupName", getGroupName())
            .append("plantCountLeft", getPlantCountLeft())
            .append("plantCountRight", getPlantCountRight())
            .append("sortOrder", getSortOrder())
            .toString();
    }
}
