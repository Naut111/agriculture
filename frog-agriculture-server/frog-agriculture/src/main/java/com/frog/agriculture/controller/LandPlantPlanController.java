package com.frog.agriculture.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.frog.common.annotation.Log;
import com.frog.common.core.controller.BaseController;
import com.frog.common.core.domain.AjaxResult;
import com.frog.common.enums.BusinessType;
import com.frog.agriculture.domain.LandPlantPlan;
import com.frog.agriculture.service.ILandPlantPlanService;
import com.frog.common.utils.poi.ExcelUtil;
import com.frog.common.core.page.TableDataInfo;

/**
 * 种植计划 Controller
 * 
 * @author nealtsiao
 * @date 2026-04-21
 */
@RestController
@RequestMapping("/agriculture/plantPlan")
public class LandPlantPlanController extends BaseController
{
    @Autowired
    private ILandPlantPlanService landPlantPlanService;

    /**
     * 查询种植计划列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:plantPlan:list')")
    @GetMapping("/list")
    public TableDataInfo list(LandPlantPlan landPlantPlan)
    {
        startPage();
        List<LandPlantPlan> list = landPlantPlanService.selectLandPlantPlanList(landPlantPlan);
        return getDataTable(list);
    }

    /**
     * 导出种植计划列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:plantPlan:export')")
    @Log(title = "种植计划", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LandPlantPlan landPlantPlan)
    {
        List<LandPlantPlan> list = landPlantPlanService.selectLandPlantPlanList(landPlantPlan);
        ExcelUtil<LandPlantPlan> util = new ExcelUtil<LandPlantPlan>(LandPlantPlan.class);
        util.exportExcel(response, list, "种植计划");
    }

    /**
     * 获取种植计划详细信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:plantPlan:query')")
    @GetMapping(value = "/{planId}")
    public AjaxResult getInfo(@PathVariable("planId") Long planId)
    {
        return AjaxResult.success(landPlantPlanService.selectLandPlantPlanById(planId));
    }

    /**
     * 新增种植计划
     */
    @PreAuthorize("@ss.hasPermi('agriculture:plantPlan:add')")
    @Log(title = "种植计划", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LandPlantPlan landPlantPlan)
    {
        return toAjax(landPlantPlanService.insertLandPlantPlan(landPlantPlan));
    }

    /**
     * 修改种植计划
     */
    @PreAuthorize("@ss.hasPermi('agriculture:plantPlan:edit')")
    @Log(title = "种植计划", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LandPlantPlan landPlantPlan)
    {
        return toAjax(landPlantPlanService.updateLandPlantPlan(landPlantPlan));
    }

    /**
     * 删除种植计划
     */
    @PreAuthorize("@ss.hasPermi('agriculture:plantPlan:remove')")
    @Log(title = "种植计划", businessType = BusinessType.DELETE)
	@DeleteMapping("/{planIds}")
    public AjaxResult remove(@PathVariable Long[] planIds)
    {
        return toAjax(landPlantPlanService.deleteLandPlantPlanByIds(planIds));
    }
}
