package com.frog.agriculture.mapper;

import java.util.List;
import com.frog.agriculture.domain.CropGrowthReportSecond;

/**
 * 第二次田间作物生长报告 Mapper 接口
 */
public interface CropGrowthReportSecondMapper 
{
    /**
     * 查询第二次田间作物生长报告
     */
    public CropGrowthReportSecond selectCropGrowthReportSecondById(Long reportSecondId);

    /**
     * 查询第二次田间作物生长报告列表
     */
    public List<CropGrowthReportSecond> selectCropGrowthReportSecondList(CropGrowthReportSecond cropGrowthReportSecond);

    /**
     * 新增第二次田间作物生长报告
     */
    public int insertCropGrowthReportSecond(CropGrowthReportSecond cropGrowthReportSecond);

    /**
     * 修改第二次田间作物生长报告
     */
    public int updateCropGrowthReportSecond(CropGrowthReportSecond cropGrowthReportSecond);

    /**
     * 删除第二次田间作物生长报告
     */
    public int deleteCropGrowthReportSecondById(Long reportSecondId);

    /**
     * 批量删除第二次田间作物生长报告
     */
    public int deleteCropGrowthReportSecondByIds(Long[] reportSecondIds);
}
