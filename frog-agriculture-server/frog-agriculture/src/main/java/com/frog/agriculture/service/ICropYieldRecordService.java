package com.frog.agriculture.service;

import java.util.List;
import com.frog.agriculture.domain.CropYieldRecord;

/**
 * 作物测产记录 Service 接口
 */
public interface ICropYieldRecordService 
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
     * 批量删除作物测产记录
     */
    public int deleteCropYieldRecordByIds(Long[] yieldRecordIds);

    /**
     * 删除作物测产记录信息
     */
    public int deleteCropYieldRecordById(Long yieldRecordId);
}
