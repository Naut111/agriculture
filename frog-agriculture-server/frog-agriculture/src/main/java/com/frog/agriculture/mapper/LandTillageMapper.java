package com.frog.agriculture.mapper;

import java.util.List;
import com.frog.agriculture.domain.LandTillage;

/**
 * 整地信息 Mapper 接口
 * 
 * @author nealtsiao
 * @date 2026-04-21
 */
public interface LandTillageMapper 
{
    /**
     * 查询整地信息
     *
     * @param tillageId 整地 ID
     * @return 整地信息
     */
    public LandTillage selectLandTillageById(Long tillageId);

    /**
     * 根据地块 ID 查询整地信息
     *
     * @param landId 地块 ID
     * @return 整地信息
     */
    public LandTillage selectLandTillageByLandId(Long landId);

    /**
     * 查询整地信息列表
     *
     * @param landTillage 整地信息
     * @return 整地信息集合
     */
    public List<LandTillage> selectLandTillageList(LandTillage landTillage);

    /**
     * 新增整地信息
     *
     * @param landTillage 整地信息
     * @return 结果
     */
    public int insertLandTillage(LandTillage landTillage);

    /**
     * 修改整地信息
     *
     * @param landTillage 整地信息
     * @return 结果
     */
    public int updateLandTillage(LandTillage landTillage);

    /**
     * 删除整地信息
     *
     * @param tillageId 整地 ID
     * @return 结果
     */
    public int deleteLandTillageById(Long tillageId);

    /**
     * 批量删除整地信息
     *
     * @param tillageIds 需要删除的数据 ID
     * @return 结果
     */
    public int deleteLandTillageByIds(Long[] tillageIds);
}
