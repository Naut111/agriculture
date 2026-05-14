package com.frog.agriculture.service.impl;

import java.util.List;
import com.frog.common.utils.DateUtils;
import com.frog.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.frog.agriculture.mapper.LandPlantPlanMapper;
import com.frog.agriculture.domain.LandPlantPlan;
import com.frog.agriculture.service.ILandPlantPlanService;

/**
 * 种植计划 Service 业务层处理
 * 
 * @author nealtsiao
 * @date 2026-04-21
 */
@Service
public class LandPlantPlanServiceImpl implements ILandPlantPlanService 
{
    @Autowired
    private LandPlantPlanMapper landPlantPlanMapper;

    /**
     * 查询种植计划
     * 
     * @param planId 计划 ID
     * @return 种植计划
     */
    @Override
    public LandPlantPlan selectLandPlantPlanById(Long planId)
    {
        return landPlantPlanMapper.selectLandPlantPlanById(planId);
    }

    /**
     * 查询种植计划列表
     * 
     * @param landPlantPlan 种植计划
     * @return 种植计划
     */
    @Override
    public List<LandPlantPlan> selectLandPlantPlanList(LandPlantPlan landPlantPlan)
    {
        return landPlantPlanMapper.selectLandPlantPlanList(landPlantPlan);
    }

    /**
     * 新增种植计划
     * 
     * @param landPlantPlan 种植计划
     * @return 结果
     */
    @Override
    public int insertLandPlantPlan(LandPlantPlan landPlantPlan)
    {
        landPlantPlan.setCreateTime(DateUtils.getNowDate());
        landPlantPlan.setCreateBy(SecurityUtils.getUsername());
        return landPlantPlanMapper.insertLandPlantPlan(landPlantPlan);
    }

    /**
     * 修改种植计划
     * 
     * @param landPlantPlan 种植计划
     * @return 结果
     */
    @Override
    public int updateLandPlantPlan(LandPlantPlan landPlantPlan)
    {
        landPlantPlan.setUpdateTime(DateUtils.getNowDate());
        landPlantPlan.setUpdateBy(SecurityUtils.getUsername());
        return landPlantPlanMapper.updateLandPlantPlan(landPlantPlan);
    }

    /**
     * 批量删除种植计划
     * 
     * @param planIds 需要删除的计划 ID
     * @return 结果
     */
    @Override
    public int deleteLandPlantPlanByIds(Long[] planIds)
    {
        for (Long planId : planIds)
        {
            landPlantPlanMapper.deleteLandPlantPlanById(planId);
        }
        return planIds.length;
    }

    /**
     * 删除种植计划
     * 
     * @param planId 计划 ID
     * @return 结果
     */
    @Override
    public int deleteLandPlantPlanById(Long planId)
    {
        return landPlantPlanMapper.deleteLandPlantPlanById(planId);
    }
}
