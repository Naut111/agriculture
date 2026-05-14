package com.frog.agriculture.service;

import java.util.List;
import com.frog.agriculture.domain.CropGrowthReportFourth;

/**
 * 第四次田间作物生长报告 Service 接口
 */
public interface ICropGrowthReportFourthService 
{
    /**
     * 查询第四次田间作物生长报告
     */
    public CropGrowthReportFourth selectCropGrowthReportFourthById(Long reportFourthId);

    /**
     * 查询第四次田间作物生长报告列表
     */
    public List<CropGrowthReportFourth> selectCropGrowthReportFourthList(CropGrowthReportFourth cropGrowthReportFourth);

    /**
     * 新增第四次田间作物生长报告
     */
    public int insertCropGrowthReportFourth(CropGrowthReportFourth cropGrowthReportFourth);

    /**
     * 修改第四次田间作物生长报告
     */
    public int updateCropGrowthReportFourth(CropGrowthReportFourth cropGrowthReportFourth);

    /**
     * 批量删除第四次田间作物生长报告
     */
    public int deleteCropGrowthReportFourthByIds(Long[] reportFourthIds);

    /**
     * 删除第四次田间作物生长报告信息
     */
    public int deleteCropGrowthReportFourthById(Long reportFourthId);
}
