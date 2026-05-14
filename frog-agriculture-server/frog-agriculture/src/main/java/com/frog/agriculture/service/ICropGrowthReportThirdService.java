package com.frog.agriculture.service;

import java.util.List;
import com.frog.agriculture.domain.CropGrowthReportThird;

/**
 * 第三次田间作物生长报告 Service 接口
 */
public interface ICropGrowthReportThirdService 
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
     * 批量删除第三次田间作物生长报告
     */
    public int deleteCropGrowthReportThirdByIds(Long[] reportThirdIds);

    /**
     * 删除第三次田间作物生长报告信息
     */
    public int deleteCropGrowthReportThirdById(Long reportThirdId);
}
