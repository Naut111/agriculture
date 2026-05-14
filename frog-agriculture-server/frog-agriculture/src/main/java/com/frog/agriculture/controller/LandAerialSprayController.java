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
import com.frog.agriculture.domain.LandAerialSpray;
import com.frog.agriculture.service.ILandAerialSprayService;
import com.frog.common.utils.poi.ExcelUtil;
import com.frog.common.core.page.TableDataInfo;

/**
 * 飞防作业 Controller
 * 
 * @author nealtsiao
 * @date 2026-04-22
 */
@RestController
@RequestMapping("/agriculture/aerialSpray")
public class LandAerialSprayController extends BaseController
{
    @Autowired
    private ILandAerialSprayService landAerialSprayService;

    /**
     * 查询飞防作业列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:aerialSpray:list')")
    @GetMapping("/list")
    public TableDataInfo list(LandAerialSpray landAerialSpray)
    {
        startPage();
        List<LandAerialSpray> list = landAerialSprayService.selectLandAerialSprayList(landAerialSpray);
        return getDataTable(list);
    }

    /**
     * 导出飞防作业列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:aerialSpray:export')")
    @Log(title = "飞防作业", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LandAerialSpray landAerialSpray)
    {
        List<LandAerialSpray> list = landAerialSprayService.selectLandAerialSprayList(landAerialSpray);
        ExcelUtil<LandAerialSpray> util = new ExcelUtil<LandAerialSpray>(LandAerialSpray.class);
        util.exportExcel(response, list, "飞防作业");
    }

    /**
     * 获取飞防作业详细信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:aerialSpray:query')")
    @GetMapping(value = "/{aerialSprayId}")
    public AjaxResult getInfo(@PathVariable("aerialSprayId") Long aerialSprayId)
    {
        return AjaxResult.success(landAerialSprayService.selectLandAerialSprayById(aerialSprayId));
    }

    /**
     * 新增飞防作业
     */
    @PreAuthorize("@ss.hasPermi('agriculture:aerialSpray:add')")
    @Log(title = "飞防作业", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LandAerialSpray landAerialSpray)
    {
        return toAjax(landAerialSprayService.insertLandAerialSpray(landAerialSpray));
    }

    /**
     * 修改飞防作业
     */
    @PreAuthorize("@ss.hasPermi('agriculture:aerialSpray:edit')")
    @Log(title = "飞防作业", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LandAerialSpray landAerialSpray)
    {
        return toAjax(landAerialSprayService.updateLandAerialSpray(landAerialSpray));
    }

    /**
     * 删除飞防作业
     */
    @PreAuthorize("@ss.hasPermi('agriculture:aerialSpray:remove')")
    @Log(title = "飞防作业", businessType = BusinessType.DELETE)
	@DeleteMapping("/{aerialSprayIds}")
    public AjaxResult remove(@PathVariable Long[] aerialSprayIds)
    {
        return toAjax(landAerialSprayService.deleteLandAerialSprayByIds(aerialSprayIds));
    }
}
