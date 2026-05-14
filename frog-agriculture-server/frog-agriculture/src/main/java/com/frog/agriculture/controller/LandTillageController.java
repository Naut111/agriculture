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
import com.frog.agriculture.domain.LandTillage;
import com.frog.agriculture.service.ILandTillageService;
import com.frog.common.utils.poi.ExcelUtil;
import com.frog.common.core.page.TableDataInfo;

/**
 * 整地信息 Controller
 * 
 * @author nealtsiao
 * @date 2026-04-21
 */
@RestController
@RequestMapping("/agriculture/tillage")
public class LandTillageController extends BaseController
{
    @Autowired
    private ILandTillageService landTillageService;

    /**
     * 查询整地信息列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:tillage:list')")
    @GetMapping("/list")
    public TableDataInfo list(LandTillage landTillage)
    {
        startPage();
        List<LandTillage> list = landTillageService.selectLandTillageList(landTillage);
        return getDataTable(list);
    }

    /**
     * 根据地块 ID 查询整地信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:tillage:query')")
    @GetMapping("/getByLandId/{landId}")
    public AjaxResult getByLandId(@PathVariable Long landId)
    {
        LandTillage tillage = landTillageService.selectLandTillageByLandId(landId);
        if (tillage == null) {
            return AjaxResult.success("暂无整地信息", null);
        }
        return AjaxResult.success(tillage);
    }

    /**
     * 导出整地信息列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:tillage:export')")
    @Log(title = "整地信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LandTillage landTillage)
    {
        List<LandTillage> list = landTillageService.selectLandTillageList(landTillage);
        ExcelUtil<LandTillage> util = new ExcelUtil<LandTillage>(LandTillage.class);
        util.exportExcel(response, list, "整地信息");
    }

    /**
     * 获取整地信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:tillage:query')")
    @GetMapping(value = "/{tillageId}")
    public AjaxResult getInfo(@PathVariable("tillageId") Long tillageId)
    {
        return AjaxResult.success(landTillageService.selectLandTillageById(tillageId));
    }

    /**
     * 新增整地信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:tillage:add')")
    @Log(title = "整地信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LandTillage landTillage)
    {
        return toAjax(landTillageService.insertLandTillage(landTillage));
    }

    /**
     * 修改整地信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:tillage:edit')")
    @Log(title = "整地信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LandTillage landTillage)
    {
        return toAjax(landTillageService.updateLandTillage(landTillage));
    }

    /**
     * 删除整地信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:tillage:remove')")
    @Log(title = "整地信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{tillageIds}")
    public AjaxResult remove(@PathVariable Long[] tillageIds)
    {
        return toAjax(landTillageService.deleteLandTillageByIds(tillageIds));
    }
}
