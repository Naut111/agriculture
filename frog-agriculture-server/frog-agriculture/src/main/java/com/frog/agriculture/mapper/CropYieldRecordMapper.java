package com.frog.agriculture.mapper;

import java.util.List;
import com.frog.agriculture.domain.CropYieldRecord;
import com.frog.agriculture.domain.CropYieldRecordZone;

/**
 * 作物测产记录 Mapper 接口
 */
public interface CropYieldRecordMapper 
{
    /**
     * 查询作物测产记录
     */
    public CropYieldRecord selectCropYieldRecordById(Long yieldRecordId);

    /**
     * 查询作物测产记录列表
     */
    public List<CropYieldRecord> selectCropYieldRecordList(CropYieldRecord cropYieldRecord);

    /**
     * 新增作物测产记录
     */
    public int insertCropYieldRecord(CropYieldRecord cropYieldRecord);

    /**
     * 修改作物测产记录
     */
    public int updateCropYieldRecord(CropYieldRecord cropYieldRecord);

    /**
     * 删除作物测产记录
     */
    public int deleteCropYieldRecordById(Long yieldRecordId);

    /**
     * 批量删除作物测产记录
     */
    public int deleteCropYieldRecordByIds(Long[] yieldRecordIds);

    /**
     * 删除作物测产记录分区信息
     */
    public int deleteCropYieldRecordZoneByParentId(Long yieldRecordId);

    /**
     * 批量删除作物测产记录分区信息
     */
    public int deleteCropYieldRecordZone(Long[] zoneIds);

    /**
     * 新增作物测产记录分区信息
     */
    public int insertCropYieldRecordZone(CropYieldRecordZone cropYieldRecordZone);

    /**
     * 修改作物测产记录分区信息
     */
    public int updateCropYieldRecordZone(CropYieldRecordZone cropYieldRecordZone);
}
