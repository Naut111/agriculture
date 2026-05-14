package com.frog.agriculture.service.impl;

import java.util.List;
import com.frog.agriculture.domain.CropGrowthReportThird;
import com.frog.agriculture.domain.CropGrowthReportThirdZone;
import com.frog.agriculture.mapper.CropGrowthReportThirdMapper;
import com.frog.agriculture.service.ICropGrowthReportThirdService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.frog.common.utils.DateUtils;

/**
 * 第三次田间作物生长报告 Service 业务层处理
 */
@Service
public class CropGrowthReportThirdServiceImpl implements ICropGrowthReportThirdService 
{
    @Autowired
    private CropGrowthReportThirdMapper cropGrowthReportThirdMapper;

    /**
     * 查询第三次田间作物生长报告
     */
    @Override
    public CropGrowthReportThird selectCropGrowthReportThirdById(Long reportThirdId)
    {
        return cropGrowthReportThirdMapper.selectCropGrowthReportThirdById(reportThirdId);
    }

    /**
     * 查询第三次田间作物生长报告列表
     */
    @Override
    public List<CropGrowthReportThird> selectCropGrowthReportThirdList(CropGrowthReportThird cropGrowthReportThird)
    {
        return cropGrowthReportThirdMapper.selectCropGrowthReportThirdList(cropGrowthReportThird);
    }

    /**
     * 新增第三次田间作物生长报告
     */
    @Override
    @Transactional
    public int insertCropGrowthReportThird(CropGrowthReportThird cropGrowthReportThird)
    {
        cropGrowthReportThird.setCreateTime(DateUtils.getNowDate());
        int rows = cropGrowthReportThirdMapper.insertCropGrowthReportThird(cropGrowthReportThird);
        insertCropGrowthReportThirdZone(cropGrowthReportThird);
        return rows;
    }

    /**
     * 修改第三次田间作物生长报告
     */
    @Override
    @Transactional
    public int updateCropGrowthReportThird(CropGrowthReportThird cropGrowthReportThird)
    {
        cropGrowthReportThird.setUpdateTime(DateUtils.getNowDate());
        cropGrowthReportThirdMapper.deleteCropGrowthReportThirdZoneByParentId(cropGrowthReportThird.getReportThirdId());
        insertCropGrowthReportThirdZone(cropGrowthReportThird);
        return cropGrowthReportThirdMapper.updateCropGrowthReportThird(cropGrowthReportThird);
    }

    /**
     * 新增第三次生长报告分区信息
     */
    public void insertCropGrowthReportThirdZone(CropGrowthReportThird cropGrowthReportThird)
    {
        List<CropGrowthReportThirdZone> zones = cropGrowthReportThird.getZones();
        Long reportThirdId = cropGrowthReportThird.getReportThirdId();
        if (zones != null)
        {
            for (CropGrowthReportThirdZone zone : zones)
            {
                zone.setReportThirdId(reportThirdId);
                cropGrowthReportThirdMapper.insertCropGrowthReportThirdZone(zone);
            }
        }
    }

    /**
     * 批量删除第三次田间作物生长报告
     */
    @Override
    @Transactional
    public int deleteCropGrowthReportThirdByIds(Long[] reportThirdIds)
    {
        for (Long reportThirdId : reportThirdIds)
        {
            cropGrowthReportThirdMapper.deleteCropGrowthReportThirdZoneByParentId(reportThirdId);
        }
        return cropGrowthReportThirdMapper.deleteCropGrowthReportThirdByIds(reportThirdIds);
    }

    /**
     * 删除第三次田间作物生长报告信息
     */
    @Override
    @Transactional
    public int deleteCropGrowthReportThirdById(Long reportThirdId)
    {
        cropGrowthReportThirdMapper.deleteCropGrowthReportThirdZoneByParentId(reportThirdId);
        return cropGrowthReportThirdMapper.deleteCropGrowthReportThirdById(reportThirdId);
    }
}
