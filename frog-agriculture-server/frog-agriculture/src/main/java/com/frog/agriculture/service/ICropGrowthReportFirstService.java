package com.frog.agriculture.service;

import java.util.List;
import com.frog.agriculture.domain.CropGrowthReportFirst;

/**
 * 第一次田间作物生长报告 Service 接口
 */
public interface ICropGrowthReportFirstService 
{
    /**
     * 查询第一次田间作物生长报告
     */
    public CropGrowthReportFirst selectCropGrowthReportFirstById(Long reportFirstId);

    /**
     * 查询第一次田间作物生长报告列表
     */
    public List<CropGrowthReportFirst> selectCropGrowthReportFirstList(CropGrowthReportFirst cropGrowthReportFirst);

    /**
     * 新增第一次田间作物生长报告
     */
    public int insertCropGrowthReportFirst(CropGrowthReportFirst cropGrowthReportFirst);

    /**
     * 修改第一次田间作物生长报告
     */
    public int updateCropGrowthReportFirst(CropGrowthReportFirst cropGrowthReportFirst);

    /**
     * 批量删除第一次田间作物生长报告
     */
    public int deleteCropGrowthReportFirstByIds(Long[] reportFirstIds);

    /**
     * 删除第一次田间作物生长报告信息
     */
    public int deleteCropGrowthReportFirstById(Long reportFirstId);
}
