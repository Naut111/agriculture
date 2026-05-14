package com.frog.agriculture.service.impl;

import java.util.List;
import com.frog.agriculture.domain.CropGrowthReportFourth;
import com.frog.agriculture.mapper.CropGrowthReportFourthMapper;
import com.frog.agriculture.service.ICropGrowthReportFourthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.frog.common.utils.DateUtils;

/**
 * 第四次田间作物生长报告 Service 业务层处理
 */
@Service
public class CropGrowthReportFourthServiceImpl implements ICropGrowthReportFourthService 
{
    @Autowired
    private CropGrowthReportFourthMapper cropGrowthReportFourthMapper;

    /**
     * 查询第四次田间作物生长报告
     */
    @Override
    public CropGrowthReportFourth selectCropGrowthReportFourthById(Long reportFourthId)
    {
        return cropGrowthReportFourthMapper.selectCropGrowthReportFourthById(reportFourthId);
    }

    /**
     * 查询第四次田间作物生长报告列表
     */
    @Override
    public List<CropGrowthReportFourth> selectCropGrowthReportFourthList(CropGrowthReportFourth cropGrowthReportFourth)
    {
        return cropGrowthReportFourthMapper.selectCropGrowthReportFourthList(cropGrowthReportFourth);
    }

    /**
     * 新增第四次田间作物生长报告
     */
    @Override
    public int insertCropGrowthReportFourth(CropGrowthReportFourth cropGrowthReportFourth)
    {
        cropGrowthReportFourth.setCreateTime(DateUtils.getNowDate());
        return cropGrowthReportFourthMapper.insertCropGrowthReportFourth(cropGrowthReportFourth);
    }

    /**
     * 修改第四次田间作物生长报告
     */
    @Override
    public int updateCropGrowthReportFourth(CropGrowthReportFourth cropGrowthReportFourth)
    {
        cropGrowthReportFourth.setUpdateTime(DateUtils.getNowDate());
        return cropGrowthReportFourthMapper.updateCropGrowthReportFourth(cropGrowthReportFourth);
    }

    /**
     * 批量删除第四次田间作物生长报告
     */
    @Override
    public int deleteCropGrowthReportFourthByIds(Long[] reportFourthIds)
    {
        return cropGrowthReportFourthMapper.deleteCropGrowthReportFourthByIds(reportFourthIds);
    }

    /**
     * 删除第四次田间作物生长报告信息
     */
    @Override
    public int deleteCropGrowthReportFourthById(Long reportFourthId)
    {
        return cropGrowthReportFourthMapper.deleteCropGrowthReportFourthById(reportFourthId);
    }
}
