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
import com.frog.agriculture.domain.LandSowing;
import com.frog.agriculture.service.ILandSowingService;
import com.frog.common.utils.poi.ExcelUtil;
import com.frog.common.core.page.TableDataInfo;

/**
 * 播种信息 Controller
 * 
 * @author nealtsiao
 * @date 2026-04-21
 */
@RestController
@RequestMapping("/agriculture/sowing")
public class LandSowingController extends BaseController
{
    @Autowired
    private ILandSowingService landSowingService;

    /**
     * 查询播种信息列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:sowing:list')")
    @GetMapping("/list")
    public TableDataInfo list(LandSowing landSowing)
    {
        startPage();
        List<LandSowing> list = landSowingService.selectLandSowingList(landSowing);
        return getDataTable(list);
    }

    /**
     * 导出播种信息列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:sowing:export')")
    @Log(title = "播种信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LandSowing landSowing)
    {
        List<LandSowing> list = landSowingService.selectLandSowingList(landSowing);
        ExcelUtil<LandSowing> util = new ExcelUtil<LandSowing>(LandSowing.class);
        util.exportExcel(response, list, "播种信息");
    }

    /**
     * 获取播种信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:sowing:query')")
    @GetMapping(value = "/{sowingId}")
    public AjaxResult getInfo(@PathVariable("sowingId") Long sowingId)
    {
        return AjaxResult.success(landSowingService.selectLandSowingById(sowingId));
    }

    /**
     * 新增播种信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:sowing:add')")
    @Log(title = "播种信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LandSowing landSowing)
    {
        return toAjax(landSowingService.insertLandSowing(landSowing));
    }

    /**
     * 修改播种信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:sowing:edit')")
    @Log(title = "播种信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LandSowing landSowing)
    {
        return toAjax(landSowingService.updateLandSowing(landSowing));
    }

    /**
     * 删除播种信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:sowing:remove')")
    @Log(title = "播种信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{sowingIds}")
    public AjaxResult remove(@PathVariable Long[] sowingIds)
    {
        return toAjax(landSowingService.deleteLandSowingByIds(sowingIds));
    }
}
