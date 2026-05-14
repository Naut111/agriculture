package com.frog.agriculture.mapper;

import java.util.List;
import com.frog.agriculture.domain.CropGrowthReportThird;
import com.frog.agriculture.domain.CropGrowthReportThirdZone;

/**
 * 第三次田间作物生长报告 Mapper 接口
 */
public interface CropGrowthReportThirdMapper 
{
    /**
     * 查询第三次田间作物生长报告
     */
    public CropGrowthReportThird selectCropGrowthReportThirdById(Long reportThirdId);

    /**
     * 查询第三次田间作物生长报告列表
     */
    public List<CropGrowthReportThird> selectCropGrowthReportThirdList(CropGrowthReportThird cropGrowthReportThird);

    /**
     * 新增第三次田间作物生长报告
     */
    public int insertCropGrowthReportThird(CropGrowthReportThird cropGrowthReportThird);

    /**
     * 修改第三次田间作物生长报告
     */
    public int updateCropGrowthReportThird(CropGrowthReportThird cropGrowthReportThird);

    /**
     * 删除第三次田间作物生长报告
     */
    public int deleteCropGrowthReportThirdById(Long reportThirdId);

    /**
     * 批量删除第三次田间作物生长报告
     */
    public int deleteCropGrowthReportThirdByIds(Long[] reportThirdIds);

    /**
     * 删除第三次生长报告分区信息
     */
    public int deleteCropGrowthReportThirdZoneByParentId(Long reportThirdId);

    /**
     * 批量删除第三次生长报告分区信息
     */
    public int deleteCropGrowthReportThirdZone(Long[] zoneIds);

    /**
     * 新增第三次生长报告分区信息
     */
    public int insertCropGrowthReportThirdZone(CropGrowthReportThirdZone cropGrowthReportThirdZone);

    /**
     * 修改第三次生长报告分区信息
     */
    public int updateCropGrowthReportThirdZone(CropGrowthReportThirdZone cropGrowthReportThirdZone);
}
