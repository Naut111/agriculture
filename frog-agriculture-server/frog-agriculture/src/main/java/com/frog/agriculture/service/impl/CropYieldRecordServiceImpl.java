package com.frog.agriculture.service.impl;

import java.util.List;
import com.frog.agriculture.domain.CropYieldRecord;
import com.frog.agriculture.domain.CropYieldRecordZone;
import com.frog.agriculture.mapper.CropYieldRecordMapper;
import com.frog.agriculture.service.ICropYieldRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.frog.common.utils.DateUtils;

/**
 * 作物测产记录 Service 业务层处理
 */
@Service
public class CropYieldRecordServiceImpl implements ICropYieldRecordService 
{
    @Autowired
    private CropYieldRecordMapper cropYieldRecordMapper;

    /**
     * 查询作物测产记录
     */
    @Override
    public CropYieldRecord selectCropYieldRecordById(Long yieldRecordId)
    {
        return cropYieldRecordMapper.selectCropYieldRecordById(yieldRecordId);
    }

    /**
     * 查询作物测产记录列表
     */
    @Override
    public List<CropYieldRecord> selectCropYieldRecordList(CropYieldRecord cropYieldRecord)
    {
        return cropYieldRecordMapper.selectCropYieldRecordList(cropYieldRecord);
    }

    /**
     * 新增作物测产记录
     */
    @Override
    @Transactional
    public int insertCropYieldRecord(CropYieldRecord cropYieldRecord)
    {
        cropYieldRecord.setCreateTime(DateUtils.getNowDate());
        int rows = cropYieldRecordMapper.insertCropYieldRecord(cropYieldRecord);
        insertCropYieldRecordZone(cropYieldRecord);
        return rows;
    }

    /**
     * 修改作物测产记录
     */
    @Override
    @Transactional
    public int updateCropYieldRecord(CropYieldRecord cropYieldRecord)
    {
        cropYieldRecord.setUpdateTime(DateUtils.getNowDate());
        cropYieldRecordMapper.deleteCropYieldRecordZoneByParentId(cropYieldRecord.getYieldRecordId());
        insertCropYieldRecordZone(cropYieldRecord);
        return cropYieldRecordMapper.updateCropYieldRecord(cropYieldRecord);
    }

    /**
     * 新增作物测产记录分区信息
     */
    public void insertCropYieldRecordZone(CropYieldRecord cropYieldRecord)
    {
        List<CropYieldRecordZone> zones = cropYieldRecord.getZones();
        Long yieldRecordId = cropYieldRecord.getYieldRecordId();
        if (zones != null)
        {
            for (CropYieldRecordZone zone : zones)
            {
                zone.setYieldRecordId(yieldRecordId);
                cropYieldRecordMapper.insertCropYieldRecordZone(zone);
            }
        }
    }

    /**
     * 批量删除作物测产记录
     */
    @Override
    @Transactional
    public int deleteCropYieldRecordByIds(Long[] yieldRecordIds)
    {
        for (Long yieldRecordId : yieldRecordIds)
        {
            cropYieldRecordMapper.deleteCropYieldRecordZoneByParentId(yieldRecordId);
        }
        return cropYieldRecordMapper.deleteCropYieldRecordByIds(yieldRecordIds);
    }

    /**
     * 删除作物测产记录信息
     */
    @Override
    @Transactional
    public int deleteCropYieldRecordById(Long yieldRecordId)
    {
        cropYieldRecordMapper.deleteCropYieldRecordZoneByParentId(yieldRecordId);
        return cropYieldRecordMapper.deleteCropYieldRecordById(yieldRecordId);
    }
}
