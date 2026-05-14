package com.frog.agriculture.controller;

import java.util.List;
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
import com.frog.agriculture.domain.LandTillageFertilization;
import com.frog.agriculture.service.ILandTillageFertilizationService;
import com.frog.common.utils.poi.ExcelUtil;
import com.frog.common.core.page.TableDataInfo;

/**
 * 中耕追肥 Controller
 * 
 * @author nealtsiao
 * @date 2026-04-22
 */
@RestController
@RequestMapping("/agriculture/tillageFertilization")
public class LandTillageFertilizationController extends BaseController
{
    @Autowired
    private ILandTillageFertilizationService landTillageFertilizationService;

    /**
     * 查询中耕追肥列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:tillageFertilization:list')")
    @GetMapping("/list")
    public TableDataInfo list(LandTillageFertilization landTillageFertilization)
    {
        startPage();
        List<LandTillageFertilization> list = landTillageFertilizationService.selectLandTillageFertilizationList(landTillageFertilization);
        return getDataTable(list);
    }

    /**
     * 导出中耕追肥列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:tillageFertilization:export')")
    @Log(title = "中耕追肥", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(LandTillageFertilization landTillageFertilization)
    {
        List<LandTillageFertilization> list = landTillageFertilizationService.selectLandTillageFertilizationList(landTillageFertilization);
        ExcelUtil<LandTillageFertilization> util = new ExcelUtil<LandTillageFertilization>(LandTillageFertilization.class);
        return util.exportExcel(list, "中耕追肥");
    }

    /**
     * 获取中耕追肥详细信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:tillageFertilization:query')")
    @GetMapping(value = "/{tillageFertilizationId}")
    public AjaxResult getInfo(@PathVariable("tillageFertilizationId") Long tillageFertilizationId)
    {
        return AjaxResult.success(landTillageFertilizationService.selectLandTillageFertilizationById(tillageFertilizationId));
    }

    /**
     * 新增中耕追肥
     */
    @PreAuthorize("@ss.hasPermi('agriculture:tillageFertilization:add')")
    @Log(title = "中耕追肥", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LandTillageFertilization landTillageFertilization)
    {
        return toAjax(landTillageFertilizationService.insertLandTillageFertilization(landTillageFertilization));
    }

    /**
     * 修改中耕追肥
     */
    @PreAuthorize("@ss.hasPermi('agriculture:tillageFertilization:edit')")
    @Log(title = "中耕追肥", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LandTillageFertilization landTillageFertilization)
    {
        return toAjax(landTillageFertilizationService.updateLandTillageFertilization(landTillageFertilization));
    }

    /**
     * 删除中耕追肥
     */
    @PreAuthorize("@ss.hasPermi('agriculture:tillageFertilization:remove')")
    @Log(title = "中耕追肥", businessType = BusinessType.DELETE)
	@DeleteMapping("/{tillageFertilizationIds}")
    public AjaxResult remove(@PathVariable Long[] tillageFertilizationIds)
    {
        return toAjax(landTillageFertilizationService.deleteLandTillageFertilizationByIds(tillageFertilizationIds));
    }
}
