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
import com.frog.agriculture.domain.LandSubsoiling;
import com.frog.agriculture.service.ILandSubsoilingService;
import com.frog.common.utils.poi.ExcelUtil;
import com.frog.common.core.page.TableDataInfo;

/**
 * 深松信息 Controller
 * 
 * @author nealtsiao
 * @date 2026-04-22
 */
@RestController
@RequestMapping("/agriculture/subsoiling")
public class LandSubsoilingController extends BaseController
{
    @Autowired
    private ILandSubsoilingService landSubsoilingService;

    /**
     * 查询深松信息列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:subsoiling:list')")
    @GetMapping("/list")
    public TableDataInfo list(LandSubsoiling landSubsoiling)
    {
        startPage();
        List<LandSubsoiling> list = landSubsoilingService.selectLandSubsoilingList(landSubsoiling);
        return getDataTable(list);
    }

    /**
     * 导出深松信息列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:subsoiling:export')")
    @Log(title = "深松信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LandSubsoiling landSubsoiling)
    {
        List<LandSubsoiling> list = landSubsoilingService.selectLandSubsoilingList(landSubsoiling);
        ExcelUtil<LandSubsoiling> util = new ExcelUtil<LandSubsoiling>(LandSubsoiling.class);
        util.exportExcel(response, list, "深松信息");
    }

    /**
     * 获取深松信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:subsoiling:query')")
    @GetMapping(value = "/{subsoilingId}")
    public AjaxResult getInfo(@PathVariable("subsoilingId") Long subsoilingId)
    {
        return AjaxResult.success(landSubsoilingService.selectLandSubsoilingById(subsoilingId));
    }

    /**
     * 新增深松信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:subsoiling:add')")
    @Log(title = "深松信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LandSubsoiling landSubsoiling)
    {
        return toAjax(landSubsoilingService.insertLandSubsoiling(landSubsoiling));
    }

    /**
     * 修改深松信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:subsoiling:edit')")
    @Log(title = "深松信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LandSubsoiling landSubsoiling)
    {
        return toAjax(landSubsoilingService.updateLandSubsoiling(landSubsoiling));
    }

    /**
     * 删除深松信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:subsoiling:remove')")
    @Log(title = "深松信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{subsoilingIds}")
    public AjaxResult remove(@PathVariable Long[] subsoilingIds)
    {
        return toAjax(landSubsoilingService.deleteLandSubsoilingByIds(subsoilingIds));
    }
}
