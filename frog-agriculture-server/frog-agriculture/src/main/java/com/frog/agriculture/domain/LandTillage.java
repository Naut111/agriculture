package com.frog.agriculture.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.frog.common.annotation.Excel;
import com.frog.common.core.domain.TenantEntity;

/**
 * 整地信息对象 land_tillage
 * 
 * @author nealtsiao
 * @date 2026-04-21
 */
public class LandTillage extends TenantEntity
{
    private static final long serialVersionUID = 1L;

    /** 整地 ID */
    private Long tillageId;

    /** 地块 ID */
    @Excel(name = "地块 ID")
    private Long landId;

    /** 地块名称 */
    @Excel(name = "地块名称")
    private String landName;

    /** 整地方式（秋整地/春整地/无） */
    @Excel(name = "整地方式")
    private String tillageMethod;

    /** 开始日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startDate;

    /** 结束日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结束日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date endDate;

    /** 整地方法（翻旋起垄镇压/旋地起垄镇压/耙地起垄镇压） */
    @Excel(name = "整地方法")
    private String tillageTechnique;

    /** 农机手姓名 */
    @Excel(name = "农机手姓名")
    private String operatorName;

    /** 农机手电话 */
    @Excel(name = "农机手电话")
    private String operatorPhone;

    /** 整地效果（优/良/中/差） */
    @Excel(name = "整地效果")
    private String tillageEffect;

    /** 整地照片（多张图片 URL，逗号分隔） */
    @Excel(name = "整地照片")
    private String tillageImages;

    /** 实际整地面积（亩） */
    @Excel(name = "实际整地面积")
    private BigDecimal actualArea;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    /** 删除标志 */
    private String delFlag;

    public void setTillageId(Long tillageId) 
    {
        this.tillageId = tillageId;
    }

    public Long getTillageId() 
    {
        return tillageId;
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
    public void setTillageMethod(String tillageMethod) 
    {
        this.tillageMethod = tillageMethod;
    }

    public String getTillageMethod() 
    {
        return tillageMethod;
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
    public void setTillageTechnique(String tillageTechnique) 
    {
        this.tillageTechnique = tillageTechnique;
    }

    public String getTillageTechnique() 
    {
        return tillageTechnique;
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
    public void setTillageEffect(String tillageEffect) 
    {
        this.tillageEffect = tillageEffect;
    }

    public String getTillageEffect() 
    {
        return tillageEffect;
    }
    public void setTillageImages(String tillageImages) 
    {
        this.tillageImages = tillageImages;
    }

    public String getTillageImages() 
    {
        return tillageImages;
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
            .append("tillageId", getTillageId())
            .append("landId", getLandId())
            .append("landName", getLandName())
            .append("tillageMethod", getTillageMethod())
            .append("startDate", getStartDate())
            .append("endDate", getEndDate())
            .append("tillageTechnique", getTillageTechnique())
            .append("operatorName", getOperatorName())
            .append("operatorPhone", getOperatorPhone())
            .append("tillageEffect", getTillageEffect())
            .append("tillageImages", getTillageImages())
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
