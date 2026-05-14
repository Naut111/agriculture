package com.frog.agriculture.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.frog.common.annotation.Excel;
import com.frog.common.core.domain.TenantEntity;

/**
 * 播种信息对象 land_sowing
 * 
 * @author nealtsiao
 * @date 2026-04-21
 */
public class LandSowing extends TenantEntity
{
    private static final long serialVersionUID = 1L;

    /** 播种 ID */
    private Long sowingId;

    /** 地块 ID */
    @Excel(name = "地块 ID")
    private Long landId;

    /** 地块名称 */
    @Excel(name = "地块名称")
    private String landName;

    /** 农机 ID */
    @Excel(name = "农机 ID")
    private Long machineId;

    /** 农机名称 */
    @Excel(name = "农机名称")
    private String machineName;

    /** 预计播种开始日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "播种开始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date sowingStartDate;

    /** 预计播种结束日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "播种结束日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date sowingEndDate;

    /** 播种机类型（垄上/轻免/重免） */
    @Excel(name = "播种机类型")
    private String machineType;

    /** 播种机编号 */
    @Excel(name = "播种机编号")
    private String machineNumber;

    /** 播种机手姓名 */
    @Excel(name = "播种机手姓名")
    private String operatorName;

    /** 播种机手电话 */
    @Excel(name = "播种机手电话")
    private String operatorPhone;

    /** 试电试水试井状态（正常/需要维修） */
    @Excel(name = "试电试水试井状态")
    private String testStatus;

    /** 播种监管人姓名 */
    @Excel(name = "播种监管人")
    private String supervisorName;

    /** 播种照片（多张图片 URL，逗号分隔） */
    @Excel(name = "播种照片")
    private String sowingImages;

    /** 实际播种面积（亩） */
    @Excel(name = "实际播种面积")
    private BigDecimal actualArea;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    /** 删除标志 */
    private String delFlag;

    public void setSowingId(Long sowingId) 
    {
        this.sowingId = sowingId;
    }

    public Long getSowingId() 
    {
        return sowingId;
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
    public void setMachineId(Long machineId) 
    {
        this.machineId = machineId;
    }

    public Long getMachineId() 
    {
        return machineId;
    }
    public void setMachineName(String machineName) 
    {
        this.machineName = machineName;
    }

    public String getMachineName() 
    {
        return machineName;
    }
    public void setSowingStartDate(Date sowingStartDate) 
    {
        this.sowingStartDate = sowingStartDate;
    }

    public Date getSowingStartDate() 
    {
        return sowingStartDate;
    }
    public void setSowingEndDate(Date sowingEndDate) 
    {
        this.sowingEndDate = sowingEndDate;
    }

    public Date getSowingEndDate() 
    {
        return sowingEndDate;
    }
    public void setMachineType(String machineType) 
    {
        this.machineType = machineType;
    }

    public String getMachineType() 
    {
        return machineType;
    }
    public void setMachineNumber(String machineNumber) 
    {
        this.machineNumber = machineNumber;
    }

    public String getMachineNumber() 
    {
        return machineNumber;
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
    public void setTestStatus(String testStatus) 
    {
        this.testStatus = testStatus;
    }

    public String getTestStatus() 
    {
        return testStatus;
    }
    public void setSupervisorName(String supervisorName) 
    {
        this.supervisorName = supervisorName;
    }

    public String getSupervisorName() 
    {
        return supervisorName;
    }
    public void setSowingImages(String sowingImages) 
    {
        this.sowingImages = sowingImages;
    }

    public String getSowingImages() 
    {
        return sowingImages;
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
            .append("sowingId", getSowingId())
            .append("landId", getLandId())
            .append("landName", getLandName())
            .append("machineId", getMachineId())
            .append("machineName", getMachineName())
            .append("sowingStartDate", getSowingStartDate())
            .append("sowingEndDate", getSowingEndDate())
            .append("machineType", getMachineType())
            .append("machineNumber", getMachineNumber())
            .append("operatorName", getOperatorName())
            .append("operatorPhone", getOperatorPhone())
            .append("testStatus", getTestStatus())
            .append("supervisorName", getSupervisorName())
            .append("sowingImages", getSowingImages())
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
