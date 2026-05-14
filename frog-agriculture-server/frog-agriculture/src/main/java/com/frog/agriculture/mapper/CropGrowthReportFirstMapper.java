package com.frog.agriculture.mapper;

import java.util.List;
import com.frog.agriculture.domain.CropGrowthReportFirst;
import com.frog.agriculture.domain.CropGrowthReportFirstGroup;

/**
 * 第一次田间作物生长报告 Mapper 接口
 */
public interface CropGrowthReportFirstMapper 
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
     * 删除第一次田间作物生长报告
     */
    public int deleteCropGrowthReportFirstById(Long reportFirstId);

    /**
     * 批量删除第一次田间作物生长报告
     */
    public int deleteCropGrowthReportFirstByIds(Long[] reportFirstIds);

    /**
     * 删除第一次生长报告分组信息
     */
    public int deleteCropGrowthReportFirstGroupByParentId(Long reportFirstId);

    /**
     * 批量删除第一次生长报告分组信息
     */
    public int deleteCropGrowthReportFirstGroup(Long[] groupIds);

    /**
     * 新增第一次生长报告分组信息
     */
    public int insertCropGrowthReportFirstGroup(CropGrowthReportFirstGroup cropGrowthReportFirstGroup);

    /**
     * 修改第一次生长报告分组信息
     */
    public int updateCropGrowthReportFirstGroup(CropGrowthReportFirstGroup cropGrowthReportFirstGroup);
}
