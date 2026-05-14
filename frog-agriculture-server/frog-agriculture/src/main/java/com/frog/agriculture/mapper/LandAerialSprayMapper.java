package com.frog.agriculture.mapper;

import java.util.List;
import com.frog.agriculture.domain.LandAerialSpray;

/**
 * 飞防作业 Mapper 接口
 * 
 * @author nealtsiao
 * @date 2026-04-22
 */
public interface LandAerialSprayMapper 
{
    /**
     * 查询飞防作业
     * 
     * @param aerialSprayId 飞防作业 ID
     * @return 飞防作业
     */
    public LandAerialSpray selectLandAerialSprayById(Long aerialSprayId);

    /**
     * 查询飞防作业列表
     * 
     * @param landAerialSpray 飞防作业
     * @return 飞防作业集合
     */
    public List<LandAerialSpray> selectLandAerialSprayList(LandAerialSpray landAerialSpray);

    /**
     * 新增飞防作业
     * 
     * @param landAerialSpray 飞防作业
     * @return 结果
     */
    public int insertLandAerialSpray(LandAerialSpray landAerialSpray);

    /**
     * 修改飞防作业
     * 
     * @param landAerialSpray 飞防作业
     * @return 结果
     */
    public int updateLandAerialSpray(LandAerialSpray landAerialSpray);

    /**
     * 删除飞防作业
     * 
     * @param aerialSprayId 飞防作业 ID
     * @return 结果
     */
    public int deleteLandAerialSprayById(Long aerialSprayId);

    /**
     * 批量删除飞防作业
     * 
     * @param aerialSprayIds 需要删除的数据 ID
     * @return 结果
     */
    public int deleteLandAerialSprayByIds(Long[] aerialSprayIds);
}
