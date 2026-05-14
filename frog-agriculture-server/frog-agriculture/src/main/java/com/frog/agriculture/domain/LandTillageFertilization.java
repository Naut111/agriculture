package com.frog.agriculture.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.frog.common.annotation.Excel;
import com.frog.common.core.domain.TenantEntity;

/**
 * 中耕追肥对象 land_tillage_fertilization
 * 
 * @author nealtsiao
 * @date 2026-04-22
 */
public class LandTillageFertilization extends TenantEntity
{
    private static final long serialVersionUID = 1L;

    /** 中耕追肥 ID */
    private Long tillageFertilizationId;

    /** 地块 ID */
    @Excel(name = "地块 ID")
    private Long landId;

    /** 地块名称 */
    @Excel(name = "地块名称")
    private String landName;

    /** 作业日期开始 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "作业日期开始", width = 30, dateFormat = "yyyy-MM-dd")
    private Date operationDateStart;

    /** 作业日期结束 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "作业日期结束", width = 30, dateFormat = "yyyy-MM-dd")
    private Date operationDateEnd;

    /** 中耕深度（cm） */
    @Excel(name = "中耕深度")
    private BigDecimal tillageDepth;

    /** 中耕深度实际值（cm） */
    @Excel(name = "中耕深度实际值")
    private BigDecimal tillageDepthActual;

    /** 追肥深度（cm） */
    @Excel(name = "追肥深度")
    private BigDecimal fertilizationDepth;

    /** 追肥深度实际值（cm） */
    @Excel(name = "追肥深度实际值")
    private BigDecimal fertilizationDepthActual;

    /** 用肥量（斤） */
    @Excel(name = "用肥量")
    private BigDecimal fertilizerAmount;

    /** 是否压苗、豁苗（0 否 1 是） */
    @Excel(name = "是否压苗、豁苗", readConverterExp = "0=否，1=是")
    private String isCompacting;

    /** 压苗豁苗照片（多张图片 URL，逗号分隔） */
    @Excel(name = "压苗豁苗照片")
    private String compactingImages;

    /** 作业机手 */
    @Excel(name = "作业机手")
    private String operatorName;

    /** 作业机手电话 */
    @Excel(name = "作业机手电话")
    private String operatorPhone;

    /** 监管人员 */
    @Excel(name = "监管人员")
    private String supervisorName;

    /** 中耕照片（多张图片 URL，逗号分隔） */
    @Excel(name = "中耕照片")
    private String tillageImages;

    /** 追肥照片（多张图片 URL，逗号分隔） */
    @Excel(name = "追肥照片")
    private String fertilizationImages;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    /** 删除标志 */
    private String delFlag;

    public void setTillageFertilizationId(Long tillageFertilizationId) 
    {
        this.tillageFertilizationId = tillageFertilizationId;
    }

    public Long getTillageFertilizationId() 
    {
        return tillageFertilizationId;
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
    public void setOperationDateStart(Date operationDateStart) 
    {
        this.operationDateStart = operationDateStart;
    }

    public Date getOperationDateStart() 
    {
        return operationDateStart;
    }
    public void setOperationDateEnd(Date operationDateEnd) 
    {
        this.operationDateEnd = operationDateEnd;
    }

    public Date getOperationDateEnd() 
    {
        return operationDateEnd;
    }
    public void setTillageDepth(BigDecimal tillageDepth) 
    {
        this.tillageDepth = tillageDepth;
    }

    public BigDecimal getTillageDepth() 
    {
        return tillageDepth;
    }
    public void setTillageDepthActual(BigDecimal tillageDepthActual) 
    {
        this.tillageDepthActual = tillageDepthActual;
    }

    public BigDecimal getTillageDepthActual() 
    {
        return tillageDepthActual;
    }
    public void setFertilizationDepth(BigDecimal fertilizationDepth) 
    {
        this.fertilizationDepth = fertilizationDepth;
    }

    public BigDecimal getFertilizationDepth() 
    {
        return fertilizationDepth;
    }
    public void setFertilizationDepthActual(BigDecimal fertilizationDepthActual) 
    {
        this.fertilizationDepthActual = fertilizationDepthActual;
    }

    public BigDecimal getFertilizationDepthActual() 
    {
        return fertilizationDepthActual;
    }
    public void setFertilizerAmount(BigDecimal fertilizerAmount) 
    {
        this.fertilizerAmount = fertilizerAmount;
    }

    public BigDecimal getFertilizerAmount() 
    {
        return fertilizerAmount;
    }
    public void setIsCompacting(String isCompacting) 
    {
        this.isCompacting = isCompacting;
    }

    public String getIsCompacting() 
    {
        return isCompacting;
    }
    public void setCompactingImages(String compactingImages) 
    {
        this.compactingImages = compactingImages;
    }

    public String getCompactingImages() 
    {
        return compactingImages;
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
    public void setTillageImages(String tillageImages) 
    {
        this.tillageImages = tillageImages;
    }

    public String getTillageImages() 
    {
        return tillageImages;
    }
    public void setFertilizationImages(String fertilizationImages) 
    {
        this.fertilizationImages = fertilizationImages;
    }

    public String getFertilizationImages() 
    {
        return fertilizationImages;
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
            .append("tillageFertilizationId", getTillageFertilizationId())
            .append("landId", getLandId())
            .append("landName", getLandName())
            .append("operationDateStart", getOperationDateStart())
            .append("operationDateEnd", getOperationDateEnd())
            .append("tillageDepth", getTillageDepth())
            .append("tillageDepthActual", getTillageDepthActual())
            .append("fertilizationDepth", getFertilizationDepth())
            .append("fertilizationDepthActual", getFertilizationDepthActual())
            .append("fertilizerAmount", getFertilizerAmount())
            .append("isCompacting", getIsCompacting())
            .append("compactingImages", getCompactingImages())
            .append("operatorName", getOperatorName())
            .append("operatorPhone", getOperatorPhone())
            .append("supervisorName", getSupervisorName())
            .append("tillageImages", getTillageImages())
            .append("fertilizationImages", getFertilizationImages())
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
