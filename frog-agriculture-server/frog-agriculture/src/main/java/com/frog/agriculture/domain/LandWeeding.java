package com.frog.agriculture.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.frog.common.annotation.Excel;
import com.frog.common.core.domain.TenantEntity;

/**
 * 除草作业对象 land_weeding
 * 
 * @author nealtsiao
 * @date 2026-04-22
 */
public class LandWeeding extends TenantEntity
{
    private static final long serialVersionUID = 1L;

    /** 除草作业 ID */
    private Long weedingId;

    /** 地块 ID */
    @Excel(name = "地块 ID")
    private Long landId;

    /** 地块名称 */
    @Excel(name = "地块名称")
    private String landName;

    /** 除草类型（苗前除草/苗后除草） */
    @Excel(name = "除草类型")
    private String weedingType;

    /** 开始日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startDate;

    /** 结束日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结束日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date endDate;

    /** 农资 ID（农药） */
    @Excel(name = "农资 ID")
    private Long materialId;

    /** 农药代称 */
    @Excel(name = "农药代称")
    private String pesticideName;

    /** 农药总用量（组或套） */
    @Excel(name = "农药总用量")
    private BigDecimal pesticideAmount;

    /** 是否二次稀释（0 否 1 是） */
    @Excel(name = "是否二次稀释", readConverterExp = "0=否，1=是")
    private String isDilution;

    /** 喷药工具 */
    @Excel(name = "喷药工具")
    private String sprayTool;

    /** 总用水量（斤/公顷） */
    @Excel(name = "总用水量")
    private BigDecimal waterAmount;

    /** 除草作业机手 */
    @Excel(name = "除草作业机手")
    private String operatorName;

    /** 除草作业机手电话 */
    @Excel(name = "除草作业机手电话")
    private String operatorPhone;

    /** 除草照片（多张图片 URL，逗号分隔） */
    @Excel(name = "除草照片")
    private String weedingImages;

    /** 实际除草面积（亩） */
    @Excel(name = "实际除草面积")
    private BigDecimal actualArea;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    /** 删除标志 */
    private String delFlag;

    public void setWeedingId(Long weedingId) 
    {
        this.weedingId = weedingId;
    }

    public Long getWeedingId() 
    {
        return weedingId;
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
    public void setWeedingType(String weedingType) 
    {
        this.weedingType = weedingType;
    }

    public String getWeedingType() 
    {
        return weedingType;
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
    public void setMaterialId(Long materialId) 
    {
        this.materialId = materialId;
    }

    public Long getMaterialId() 
    {
        return materialId;
    }
    public void setPesticideName(String pesticideName) 
    {
        this.pesticideName = pesticideName;
    }

    public String getPesticideName() 
    {
        return pesticideName;
    }
    public void setPesticideAmount(BigDecimal pesticideAmount) 
    {
        this.pesticideAmount = pesticideAmount;
    }

    public BigDecimal getPesticideAmount() 
    {
        return pesticideAmount;
    }
    public void setIsDilution(String isDilution) 
    {
        this.isDilution = isDilution;
    }

    public String getIsDilution() 
    {
        return isDilution;
    }
    public void setSprayTool(String sprayTool) 
    {
        this.sprayTool = sprayTool;
    }

    public String getSprayTool() 
    {
        return sprayTool;
    }
    public void setWaterAmount(BigDecimal waterAmount) 
    {
        this.waterAmount = waterAmount;
    }

    public BigDecimal getWaterAmount() 
    {
        return waterAmount;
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
    public void setWeedingImages(String weedingImages) 
    {
        this.weedingImages = weedingImages;
    }

    public String getWeedingImages() 
    {
        return weedingImages;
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
            .append("weedingId", getWeedingId())
            .append("landId", getLandId())
            .append("landName", getLandName())
            .append("weedingType", getWeedingType())
            .append("startDate", getStartDate())
            .append("endDate", getEndDate())
            .append("materialId", getMaterialId())
            .append("pesticideName", getPesticideName())
            .append("pesticideAmount", getPesticideAmount())
            .append("isDilution", getIsDilution())
            .append("sprayTool", getSprayTool())
            .append("waterAmount", getWaterAmount())
            .append("operatorName", getOperatorName())
            .append("operatorPhone", getOperatorPhone())
            .append("weedingImages", getWeedingImages())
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
