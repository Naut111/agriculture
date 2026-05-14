package com.frog.agriculture.service.impl;

import java.util.List;
import com.frog.agriculture.domain.CropGrowthReportFirst;
import com.frog.agriculture.domain.CropGrowthReportFirstGroup;
import com.frog.agriculture.mapper.CropGrowthReportFirstMapper;
import com.frog.agriculture.service.ICropGrowthReportFirstService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.frog.common.utils.DateUtils;

/**
 * 第一次田间作物生长报告 Service 业务层处理
 */
@Service
public class CropGrowthReportFirstServiceImpl implements ICropGrowthReportFirstService 
{
    @Autowired
    private CropGrowthReportFirstMapper cropGrowthReportFirstMapper;

    /**
     * 查询第一次田间作物生长报告
     */
    @Override
    public CropGrowthReportFirst selectCropGrowthReportFirstById(Long reportFirstId)
    {
        return cropGrowthReportFirstMapper.selectCropGrowthReportFirstById(reportFirstId);
    }

    /**
     * 查询第一次田间作物生长报告列表
     */
    @Override
    public List<CropGrowthReportFirst> selectCropGrowthReportFirstList(CropGrowthReportFirst cropGrowthReportFirst)
    {
        return cropGrowthReportFirstMapper.selectCropGrowthReportFirstList(cropGrowthReportFirst);
    }

    /**
     * 新增第一次田间作物生长报告
     */
    @Override
    @Transactional
    public int insertCropGrowthReportFirst(CropGrowthReportFirst cropGrowthReportFirst)
    {
        cropGrowthReportFirst.setCreateTime(DateUtils.getNowDate());
        int rows = cropGrowthReportFirstMapper.insertCropGrowthReportFirst(cropGrowthReportFirst);
        insertCropGrowthReportFirstGroup(cropGrowthReportFirst);
        return rows;
    }

    /**
     * 修改第一次田间作物生长报告
     */
    @Override
    @Transactional
    public int updateCropGrowthReportFirst(CropGrowthReportFirst cropGrowthReportFirst)
    {
        cropGrowthReportFirst.setUpdateTime(DateUtils.getNowDate());
        cropGrowthReportFirstMapper.deleteCropGrowthReportFirstGroupByParentId(cropGrowthReportFirst.getReportFirstId());
        insertCropGrowthReportFirstGroup(cropGrowthReportFirst);
        return cropGrowthReportFirstMapper.updateCropGrowthReportFirst(cropGrowthReportFirst);
    }

    /**
     * 新增第一次生长报告分组信息
     */
    public void insertCropGrowthReportFirstGroup(CropGrowthReportFirst cropGrowthReportFirst)
    {
        List<CropGrowthReportFirstGroup> groups = cropGrowthReportFirst.getGroups();
        Long reportFirstId = cropGrowthReportFirst.getReportFirstId();
        if (groups != null)
        {
            for (CropGrowthReportFirstGroup group : groups)
            {
                group.setReportFirstId(reportFirstId);
                cropGrowthReportFirstMapper.insertCropGrowthReportFirstGroup(group);
            }
        }
    }

    /**
     * 批量删除第一次田间作物生长报告
     */
    @Override
    @Transactional
    public int deleteCropGrowthReportFirstByIds(Long[] reportFirstIds)
    {
        for (Long reportFirstId : reportFirstIds)
        {
            cropGrowthReportFirstMapper.deleteCropGrowthReportFirstGroupByParentId(reportFirstId);
        }
        return cropGrowthReportFirstMapper.deleteCropGrowthReportFirstByIds(reportFirstIds);
    }

    /**
     * 删除第一次田间作物生长报告信息
     */
    @Override
    @Transactional
    public int deleteCropGrowthReportFirstById(Long reportFirstId)
    {
        cropGrowthReportFirstMapper.deleteCropGrowthReportFirstGroupByParentId(reportFirstId);
        return cropGrowthReportFirstMapper.deleteCropGrowthReportFirstById(reportFirstId);
    }
}
