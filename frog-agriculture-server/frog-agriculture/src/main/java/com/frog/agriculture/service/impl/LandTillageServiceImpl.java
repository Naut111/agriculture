package com.frog.agriculture.service.impl;

import java.util.List;
import com.frog.common.utils.DateUtils;
import com.frog.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.frog.agriculture.mapper.LandTillageMapper;
import com.frog.agriculture.domain.LandTillage;
import com.frog.agriculture.service.ILandTillageService;

/**
 * 整地信息 Service 业务层处理
 * 
 * @author nealtsiao
 * @date 2026-04-21
 */
@Service
public class LandTillageServiceImpl implements ILandTillageService 
{
    @Autowired
    private LandTillageMapper landTillageMapper;

    /**
     * 查询整地信息
     * 
     * @param tillageId 整地 ID
     * @return 整地信息
     */
    @Override
    public LandTillage selectLandTillageById(Long tillageId)
    {
        return landTillageMapper.selectLandTillageById(tillageId);
    }

    /**
     * 根据地块 ID 查询整地信息
     * 
     * @param landId 地块 ID
     * @return 整地信息
     */
    @Override
    public LandTillage selectLandTillageByLandId(Long landId)
    {
        return landTillageMapper.selectLandTillageByLandId(landId);
    }

    /**
     * 查询整地信息列表
     * 
     * @param landTillage 整地信息
     * @return 整地信息
     */
    @Override
    public List<LandTillage> selectLandTillageList(LandTillage landTillage)
    {
        return landTillageMapper.selectLandTillageList(landTillage);
    }

    /**
     * 新增整地信息
     * 
     * @param landTillage 整地信息
     * @return 结果
     */
    @Override
    public int insertLandTillage(LandTillage landTillage)
    {
        landTillage.setCreateTime(DateUtils.getNowDate());
        landTillage.setCreateBy(SecurityUtils.getUsername());
        return landTillageMapper.insertLandTillage(landTillage);
    }

    /**
     * 修改整地信息
     * 
     * @param landTillage 整地信息
     * @return 结果
     */
    @Override
    public int updateLandTillage(LandTillage landTillage)
    {
        landTillage.setUpdateTime(DateUtils.getNowDate());
        landTillage.setUpdateBy(SecurityUtils.getUsername());
        return landTillageMapper.updateLandTillage(landTillage);
    }

    /**
     * 批量删除整地信息
     * 
     * @param tillageIds 需要删除的整地 ID
     * @return 结果
     */
    @Override
    public int deleteLandTillageByIds(Long[] tillageIds)
    {
        for (Long tillageId : tillageIds)
        {
            landTillageMapper.deleteLandTillageById(tillageId);
        }
        return tillageIds.length;
    }

    /**
     * 删除整地信息
     * 
     * @param tillageId 整地 ID
     * @return 结果
     */
    @Override
    public int deleteLandTillageById(Long tillageId)
    {
        return landTillageMapper.deleteLandTillageById(tillageId);
    }
}
