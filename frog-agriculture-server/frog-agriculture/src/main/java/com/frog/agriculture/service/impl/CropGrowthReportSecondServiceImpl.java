package com.frog.agriculture.service.impl;

import java.util.List;
import com.frog.agriculture.domain.CropGrowthReportSecond;
import com.frog.agriculture.mapper.CropGrowthReportSecondMapper;
import com.frog.agriculture.service.ICropGrowthReportSecondService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.frog.common.utils.DateUtils;

/**
 * 第二次田间作物生长报告 Service 业务层处理
 */
@Service
public class CropGrowthReportSecondServiceImpl implements ICropGrowthReportSecondService 
{
    @Autowired
    private CropGrowthReportSecondMapper cropGrowthReportSecondMapper;

    /**
     * 查询第二次田间作物生长报告
     */
    @Override
    public CropGrowthReportSecond selectCropGrowthReportSecondById(Long reportSecondId)
    {
        return cropGrowthReportSecondMapper.selectCropGrowthReportSecondById(reportSecondId);
    }

    /**
     * 查询第二次田间作物生长报告列表
     */
    @Override
    public List<CropGrowthReportSecond> selectCropGrowthReportSecondList(CropGrowthReportSecond cropGrowthReportSecond)
    {
        return cropGrowthReportSecondMapper.selectCropGrowthReportSecondList(cropGrowthReportSecond);
    }

    /**
     * 新增第二次田间作物生长报告
     */
    @Override
    public int insertCropGrowthReportSecond(CropGrowthReportSecond cropGrowthReportSecond)
    {
        cropGrowthReportSecond.setCreateTime(DateUtils.getNowDate());
        return cropGrowthReportSecondMapper.insertCropGrowthReportSecond(cropGrowthReportSecond);
    }

    /**
     * 修改第二次田间作物生长报告
     */
    @Override
    public int updateCropGrowthReportSecond(CropGrowthReportSecond cropGrowthReportSecond)
    {
        cropGrowthReportSecond.setUpdateTime(DateUtils.getNowDate());
        return cropGrowthReportSecondMapper.updateCropGrowthReportSecond(cropGrowthReportSecond);
    }

    /**
     * 批量删除第二次田间作物生长报告
     */
    @Override
    public int deleteCropGrowthReportSecondByIds(Long[] reportSecondIds)
    {
        return cropGrowthReportSecondMapper.deleteCropGrowthReportSecondByIds(reportSecondIds);
    }

    /**
     * 删除第二次田间作物生长报告信息
     */
    @Override
    public int deleteCropGrowthReportSecondById(Long reportSecondId)
    {
        return cropGrowthReportSecondMapper.deleteCropGrowthReportSecondById(reportSecondId);
    }
}
