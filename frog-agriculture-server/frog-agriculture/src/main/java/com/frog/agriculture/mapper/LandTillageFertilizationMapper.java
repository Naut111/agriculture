package com.frog.agriculture.mapper;

import java.util.List;
import com.frog.agriculture.domain.LandTillageFertilization;

/**
 * 中耕追肥 Mapper 接口
 * 
 * @author nealtsiao
 * @date 2026-04-22
 */
public interface LandTillageFertilizationMapper 
{
    /**
     * 查询中耕追肥
     * 
     * @param tillageFertilizationId 中耕追肥 ID
     * @return 中耕追肥
     */
    public LandTillageFertilization selectLandTillageFertilizationById(Long tillageFertilizationId);

    /**
     * 查询中耕追肥列表
     * 
     * @param landTillageFertilization 中耕追肥
     * @return 中耕追肥集合
     */
    public List<LandTillageFertilization> selectLandTillageFertilizationList(LandTillageFertilization landTillageFertilization);

    /**
     * 新增中耕追肥
     * 
     * @param landTillageFertilization 中耕追肥
     * @return 结果
     */
    public int insertLandTillageFertilization(LandTillageFertilization landTillageFertilization);

    /**
     * 修改中耕追肥
     * 
     * @param landTillageFertilization 中耕追肥
     * @return 结果
     */
    public int updateLandTillageFertilization(LandTillageFertilization landTillageFertilization);

    /**
     * 删除中耕追肥
     * 
     * @param tillageFertilizationId 中耕追肥 ID
     * @return 结果
     */
    public int deleteLandTillageFertilizationById(Long tillageFertilizationId);

    /**
     * 批量删除中耕追肥
     * 
     * @param tillageFertilizationIds 需要删除的数据 ID
     * @return 结果
     */
    public int deleteLandTillageFertilizationByIds(Long[] tillageFertilizationIds);
}
