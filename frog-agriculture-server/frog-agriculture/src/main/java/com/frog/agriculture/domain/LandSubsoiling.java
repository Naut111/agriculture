package com.frog.agriculture.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.frog.common.annotation.Excel;
import com.frog.common.core.domain.TenantEntity;

/**
 * 深松信息对象 land_subsoiling
 * 
 * @author nealtsiao
 * @date 2026-04-22
 */
public class LandSubsoiling extends TenantEntity
{
    private static final long serialVersionUID = 1L;

    /** 深松 ID */
    private Long subsoilingId;

    /** 地块 ID */
    @Excel(name = "地块 ID")
    private Long landId;

    /** 地块名称 */
    @Excel(name = "地块名称")
    private String landName;

    /** 开始日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startDate;

    /** 结束日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结束日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date endDate;

    /** 深松深度 (cm) */
    @Excel(name = "深松深度")
    private BigDecimal subsoilingDepth;

    /** 是否压苗、豁苗（0 否 1 是） */
    @Excel(name = "是否压苗、豁苗", readConverterExp = "0=否，1=是")
    private String isCompact;

    /** 作业机手 */
    @Excel(name = "作业机手")
    private String operatorName;

    /** 作业机手电话 */
    @Excel(name = "作业机手电话")
    private String operatorPhone;

    /** 监管人员 */
    @Excel(name = "监管人员")
    private String supervisorName;

    /** 深松照片（多张图片 URL，逗号分隔） */
    @Excel(name = "深松照片")
    private String subsoilingImages;

    /** 实际深松面积（亩） */
    @Excel(name = "实际深松面积")
    private BigDecimal actualArea;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    /** 删除标志 */
    private String delFlag;

    public void setSubsoilingId(Long subsoilingId) 
    {
        this.subsoilingId = subsoilingId;
    }

    public Long getSubsoilingId() 
    {
        return subsoilingId;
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
    public void setStartDate(Date startDate) 
    {
        this.startDate = startDate;
    }

    public Date getStartDate() 
    {
        return startDate;
    }
    public void setEndDate(Date endDate) 
    {
        this.endDate = endDate;
    }

    public Date getEndDate() 
    {
        return endDate;
    }
    public void setSubsoilingDepth(BigDecimal subsoilingDepth) 
    {
        this.subsoilingDepth = subsoilingDepth;
    }

    public BigDecimal getSubsoilingDepth() 
    {
        return subsoilingDepth;
    }
    public void setIsCompact(String isCompact) 
    {
        this.isCompact = isCompact;
    }

    public String getIsCompact() 
    {
        return isCompact;
    }
    public void setOperatorName(String operatorName) 
    {
        this.operatorName = operatorName;
    }

    public String getOperatorName() 
    {
        return operatorName;
    }
    public void setOperatorPhone(String operatorPhone) 
    {
        this.operatorPhone = operatorPhone;
    }

    public String getOperatorPhone() 
    {
        return operatorPhone;
    }
    public void setSupervisorName(String supervisorName) 
    {
        this.supervisorName = supervisorName;
    }

    public String getSupervisorName() 
    {
        return supervisorName;
    }
    public void setSubsoilingImages(String subsoilingImages) 
    {
        this.subsoilingImages = subsoilingImages;
    }

    public String getSubsoilingImages() 
    {
        return subsoilingImages;
    }
    public void setActualArea(BigDecimal actualArea) 
    {
        this.actualArea = actualArea;
    }

    public BigDecimal getActualArea() 
    {
        return actualArea;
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
            .append("subsoilingId", getSubsoilingId())
            .append("landId", getLandId())
            .append("landName", getLandName())
            .append("startDate", getStartDate())
            .append("endDate", getEndDate())
            .append("subsoilingDepth", getSubsoilingDepth())
            .append("isCompact", getIsCompact())
            .append("operatorName", getOperatorName())
            .append("operatorPhone", getOperatorPhone())
            .append("supervisorName", getSupervisorName())
            .append("subsoilingImages", getSubsoilingImages())
            .append("actualArea", getActualArea())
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
