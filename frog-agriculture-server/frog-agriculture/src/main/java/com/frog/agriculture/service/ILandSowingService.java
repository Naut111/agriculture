package com.frog.agriculture.service;

import java.util.List;
import com.frog.agriculture.domain.LandSowing;

/**
 * 播种信息 Service 接口
 * 
 * @author nealtsiao
 * @date 2026-04-21
 */
public interface ILandSowingService 
{
    /**
     * 查询播种信息
     * 
     * @param sowingId 播种 ID
     * @return 播种信息
     */
    public LandSowing selectLandSowingById(Long sowingId);

    /**
     * 查询播种信息列表
     * 
     * @param landSowing 播种信息
     * @return 播种信息集合
     */
    public List<LandSowing> selectLandSowingList(LandSowing landSowing);

    /**
     * 新增播种信息
     * 
     * @param landSowing 播种信息
     * @return 结果
     */
    public int insertLandSowing(LandSowing landSowing);

    /**
     * 修改播种信息
     * 
     * @param landSowing 播种信息
     * @return 结果
     */
    public int updateLandSowing(LandSowing landSowing);

    /**
     * 批量删除播种信息
     * 
     * @param sowingIds 需要删除的播种 ID
     * @return 结果
     */
    public int deleteLandSowingByIds(Long[] sowingIds);

    /**
     * 删除播种信息
     * 
     * @param sowingId 播种 ID
     * @return 结果
     */
    public int deleteLandSowingById(Long sowingId);
}
