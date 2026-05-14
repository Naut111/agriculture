package com.frog.agriculture.service;

import java.util.List;
import com.frog.agriculture.domain.LandPlantPlan;

/**
 * 种植计划 Service 接口
 * 
 * @author nealtsiao
 * @date 2026-04-21
 */
public interface ILandPlantPlanService 
{
    /**
     * 查询种植计划
     * 
     * @param planId 计划 ID
     * @return 种植计划
     */
    public LandPlantPlan selectLandPlantPlanById(Long planId);

    /**
     * 查询种植计划列表
     * 
     * @param landPlantPlan 种植计划
     * @return 种植计划集合
     */
    public List<LandPlantPlan> selectLandPlantPlanList(LandPlantPlan landPlantPlan);

    /**
     * 新增种植计划
     * 
     * @param landPlantPlan 种植计划
     * @return 结果
     */
    public int insertLandPlantPlan(LandPlantPlan landPlantPlan);

    /**
     * 修改种植计划
     * 
     * @param landPlantPlan 种植计划
     * @return 结果
     */
    public int updateLandPlantPlan(LandPlantPlan landPlantPlan);

    /**
     * 批量删除种植计划
     * 
     * @param planIds 需要删除的计划 ID
     * @return 结果
     */
    public int deleteLandPlantPlanByIds(Long[] planIds);

    /**
     * 删除种植计划
     * 
     * @param planId 计划 ID
     * @return 结果
     */
    public int deleteLandPlantPlanById(Long planId);
}
