package com.frog.agriculture.service.impl;

import java.util.List;
import com.frog.agriculture.domain.LandTillageFertilization;
import com.frog.agriculture.mapper.LandTillageFertilizationMapper;
import com.frog.agriculture.service.ILandTillageFertilizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.frog.common.utils.DateUtils;

/**
 * 中耕追肥 Service 业务层处理
 * 
 * @author nealtsiao
 * @date 2026-04-22
 */
@Service
public class LandTillageFertilizationServiceImpl implements ILandTillageFertilizationService 
{
    @Autowired
    private LandTillageFertilizationMapper landTillageFertilizationMapper;

    /**
     * 查询中耕追肥
     * 
     * @param tillageFertilizationId 中耕追肥 ID
     * @return 中耕追肥
     */
    @Override
    public LandTillageFertilization selectLandTillageFertilizationById(Long tillageFertilizationId)
    {
        return landTillageFertilizationMapper.selectLandTillageFertilizationById(tillageFertilizationId);
    }

    /**
     * 查询中耕追肥列表
     * 
     * @param landTillageFertilization 中耕追肥
     * @return 中耕追肥
     */
    @Override
    public List<LandTillageFertilization> selectLandTillageFertilizationList(LandTillageFertilization landTillageFertilization)
    {
        return landTillageFertilizationMapper.selectLandTillageFertilizationList(landTillageFertilization);
    }

    /**
     * 新增中耕追肥
     * 
     * @param landTillageFertilization 中耕追肥
     * @return 结果
     */
    @Override
    public int insertLandTillageFertilization(LandTillageFertilization landTillageFertilization)
    {
        landTillageFertilization.setCreateTime(DateUtils.getNowDate());
        return landTillageFertilizationMapper.insertLandTillageFertilization(landTillageFertilization);
    }

    /**
     * 修改中耕追肥
     * 
     * @param landTillageFertilization 中耕追肥
     * @return 结果
     */
    @Override
    public int updateLandTillageFertilization(LandTillageFertilization landTillageFertilization)
    {
        landTillageFertilization.setUpdateTime(DateUtils.getNowDate());
        return landTillageFertilizationMapper.updateLandTillageFertilization(landTillageFertilization);
    }

    /**
     * 批量删除中耕追肥
     * 
     * @param tillageFertilizationIds 需要删除的中耕追肥 ID
     * @return 结果
     */
    @Override
    public int deleteLandTillageFertilizationByIds(Long[] tillageFertilizationIds)
    {
        return landTillageFertilizationMapper.deleteLandTillageFertilizationByIds(tillageFertilizationIds);
    }

    /**
     * 删除中耕追肥信息
     * 
     * @param tillageFertilizationId 中耕追肥 ID
     * @return 结果
     */
    @Override
    public int deleteLandTillageFertilizationById(Long tillageFertilizationId)
    {
        return landTillageFertilizationMapper.deleteLandTillageFertilizationById(tillageFertilizationId);
    }
}
