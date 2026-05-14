package com.frog.agriculture.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.frog.common.annotation.Excel;
import com.frog.common.core.domain.TenantEntity;

/**
 * 飞防作业对象 land_aerial_spray
 * 
 * @author nealtsiao
 * @date 2026-04-22
 */
public class LandAerialSpray extends TenantEntity
{
    private static final long serialVersionUID = 1L;

    /** 飞防作业 ID */
    private Long aerialSprayId;

    /** 地块 ID */
    @Excel(name = "地块 ID")
    private Long landId;

    /** 地块名称 */
    @Excel(name = "地块名称")
    private String landName;

    /** 第几次飞防 */
    @Excel(name = "第几次飞防")
    private Integer sprayTimes;

    /** 作业日期开始 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "作业日期开始", width = 30, dateFormat = "yyyy-MM-dd")
    private Date operationDateStart;

    /** 作业日期结束 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "作业日期结束", width = 30, dateFormat = "yyyy-MM-dd")
    private Date operationDateEnd;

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

    /** 二次稀释照片（多张图片 URL，逗号分隔） */
    @Excel(name = "二次稀释照片")
    private String dilutionImages;

    /** 喷施工具（无人机） */
    @Excel(name = "喷施工具")
    private String sprayTool;

    /** 公顷用水量（斤/公顷） */
    @Excel(name = "公顷用水量")
    private BigDecimal waterAmount;

    /** 飞防作业机手 */
    @Excel(name = "飞防作业机手")
    private String operatorName;

    /** 飞防作业机手电话 */
    @Excel(name = "飞防作业机手电话")
    private String operatorPhone;

    /** 监管人员 */
    @Excel(name = "监管人员")
    private String supervisorName;

    /** 飞防照片（多张图片 URL，逗号分隔） */
    @Excel(name = "飞防照片")
    private String sprayImages;

    /** 实际作业面积（亩） */
    @Excel(name = "实际作业面积")
    private BigDecimal actualArea;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    /** 删除标志 */
    private String delFlag;

    public void setAerialSprayId(Long aerialSprayId) 
    {
        this.aerialSprayId = aerialSprayId;
    }

    public Long getAerialSprayId() 
    {
        return aerialSprayId;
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
    public void setSprayTimes(Integer sprayTimes) 
    {
        this.sprayTimes = sprayTimes;
    }

    public Integer getSprayTimes() 
    {
        return sprayTimes;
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
    public void setDilutionImages(String dilutionImages) 
    {
        this.dilutionImages = dilutionImages;
    }

    public String getDilutionImages() 
    {
        return dilutionImages;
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
    public void setSupervisorName(String supervisorName) 
    {
        this.supervisorName = supervisorName;
    }

    public String getSupervisorName() 
    {
        return supervisorName;
    }
    public void setSprayImages(String sprayImages) 
    {
        this.sprayImages = sprayImages;
    }

    public String getSprayImages() 
    {
        return sprayImages;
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
            .append("aerialSprayId", getAerialSprayId())
            .append("landId", getLandId())
            .append("landName", getLandName())
            .append("sprayTimes", getSprayTimes())
            .append("operationDateStart", getOperationDateStart())
            .append("operationDateEnd", getOperationDateEnd())
            .append("materialId", getMaterialId())
            .append("pesticideName", getPesticideName())
            .append("pesticideAmount", getPesticideAmount())
            .append("isDilution", getIsDilution())
            .append("dilutionImages", getDilutionImages())
            .append("sprayTool", getSprayTool())
            .append("waterAmount", getWaterAmount())
            .append("operatorName", getOperatorName())
            .append("operatorPhone", getOperatorPhone())
            .append("supervisorName", getSupervisorName())
            .append("sprayImages", getSprayImages())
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
