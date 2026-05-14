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
import com.frog.agriculture.domain.LandWeeding;
import com.frog.agriculture.service.ILandWeedingService;
import com.frog.common.utils.poi.ExcelUtil;
import com.frog.common.core.page.TableDataInfo;

/**
 * 除草作业 Controller
 * 
 * @author nealtsiao
 * @date 2026-04-22
 */
@RestController
@RequestMapping("/agriculture/weeding")
public class LandWeedingController extends BaseController
{
    @Autowired
    private ILandWeedingService landWeedingService;

    /**
     * 查询除草作业列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:weeding:list')")
    @GetMapping("/list")
    public TableDataInfo list(LandWeeding landWeeding)
    {
        startPage();
        List<LandWeeding> list = landWeedingService.selectLandWeedingList(landWeeding);
        return getDataTable(list);
    }

    /**
     * 导出除草作业列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:weeding:export')")
    @Log(title = "除草作业", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LandWeeding landWeeding)
    {
        List<LandWeeding> list = landWeedingService.selectLandWeedingList(landWeeding);
        ExcelUtil<LandWeeding> util = new ExcelUtil<LandWeeding>(LandWeeding.class);
        util.exportExcel(response, list, "除草作业");
    }

    /**
     * 获取除草作业详细信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:weeding:query')")
    @GetMapping(value = "/{weedingId}")
    public AjaxResult getInfo(@PathVariable("weedingId") Long weedingId)
    {
        return AjaxResult.success(landWeedingService.selectLandWeedingById(weedingId));
    }

    /**
     * 新增除草作业
     */
    @PreAuthorize("@ss.hasPermi('agriculture:weeding:add')")
    @Log(title = "除草作业", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LandWeeding landWeeding)
    {
        return toAjax(landWeedingService.insertLandWeeding(landWeeding));
    }

    /**
     * 修改除草作业
     */
    @PreAuthorize("@ss.hasPermi('agriculture:weeding:edit')")
    @Log(title = "除草作业", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LandWeeding landWeeding)
    {
        return toAjax(landWeedingService.updateLandWeeding(landWeeding));
    }

    /**
     * 删除除草作业
     */
    @PreAuthorize("@ss.hasPermi('agriculture:weeding:remove')")
    @Log(title = "除草作业", businessType = BusinessType.DELETE)
	@DeleteMapping("/{weedingIds}")
    public AjaxResult remove(@PathVariable Long[] weedingIds)
    {
        return toAjax(landWeedingService.deleteLandWeedingByIds(weedingIds));
    }
}
