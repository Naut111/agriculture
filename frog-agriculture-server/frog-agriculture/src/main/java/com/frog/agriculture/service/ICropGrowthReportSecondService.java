package com.frog.agriculture.service;

import java.util.List;
import com.frog.agriculture.domain.CropGrowthReportSecond;

/**
 * 第二次田间作物生长报告 Service 接口
 */
public interface ICropGrowthReportSecondService 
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
     * 批量删除第二次田间作物生长报告
     */
    public int deleteCropGrowthReportSecondByIds(Long[] reportSecondIds);

    /**
     * 删除第二次田间作物生长报告信息
     */
    public int deleteCropGrowthReportSecondById(Long reportSecondId);
}
