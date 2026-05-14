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
import com.frog.agriculture.domain.CropGrowthReportFirst;
import com.frog.agriculture.service.ICropGrowthReportFirstService;
import com.frog.common.utils.poi.ExcelUtil;
import com.frog.common.core.page.TableDataInfo;

/**
 * 第一次田间作物生长报告 Controller
 */
@RestController
@RequestMapping("/agriculture/cropGrowthReportFirst")
public class CropGrowthReportFirstController extends BaseController
{
    @Autowired
    private ICropGrowthReportFirstService cropGrowthReportFirstService;

    /**
     * 查询第一次田间作物生长报告列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportFirst:list')")
    @GetMapping("/list")
    public TableDataInfo list(CropGrowthReportFirst cropGrowthReportFirst)
    {
        startPage();
        List<CropGrowthReportFirst> list = cropGrowthReportFirstService.selectCropGrowthReportFirstList(cropGrowthReportFirst);
        return getDataTable(list);
    }

    /**
     * 导出第一次田间作物生长报告列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportFirst:export')")
    @Log(title = "第一次田间作物生长报告", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CropGrowthReportFirst cropGrowthReportFirst)
    {
        List<CropGrowthReportFirst> list = cropGrowthReportFirstService.selectCropGrowthReportFirstList(cropGrowthReportFirst);
        ExcelUtil<CropGrowthReportFirst> util = new ExcelUtil<CropGrowthReportFirst>(CropGrowthReportFirst.class);
        util.exportExcel(response, list, "第一次田间作物生长报告");
    }

    /**
     * 获取第一次田间作物生长报告详细信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportFirst:query')")
    @GetMapping(value = "/{reportFirstId}")
    public AjaxResult getInfo(@PathVariable("reportFirstId") Long reportFirstId)
    {
        return AjaxResult.success(cropGrowthReportFirstService.selectCropGrowthReportFirstById(reportFirstId));
    }

    /**
     * 新增第一次田间作物生长报告
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportFirst:add')")
    @Log(title = "第一次田间作物生长报告", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CropGrowthReportFirst cropGrowthReportFirst)
    {
        return toAjax(cropGrowthReportFirstService.insertCropGrowthReportFirst(cropGrowthReportFirst));
    }

    /**
     * 修改第一次田间作物生长报告
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportFirst:edit')")
    @Log(title = "第一次田间作物生长报告", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CropGrowthReportFirst cropGrowthReportFirst)
    {
        return toAjax(cropGrowthReportFirstService.updateCropGrowthReportFirst(cropGrowthReportFirst));
    }

    /**
     * 删除第一次田间作物生长报告
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportFirst:remove')")
    @Log(title = "第一次田间作物生长报告", businessType = BusinessType.DELETE)
    @DeleteMapping("/{reportFirstIds}")
    public AjaxResult remove(@PathVariable Long[] reportFirstIds)
    {
        return toAjax(cropGrowthReportFirstService.deleteCropGrowthReportFirstByIds(reportFirstIds));
    }
}
