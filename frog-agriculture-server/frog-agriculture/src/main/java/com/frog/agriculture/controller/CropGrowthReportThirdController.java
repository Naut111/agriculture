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
import com.frog.agriculture.domain.CropGrowthReportThird;
import com.frog.agriculture.service.ICropGrowthReportThirdService;
import com.frog.common.utils.poi.ExcelUtil;
import com.frog.common.core.page.TableDataInfo;

/**
 * 第三次田间作物生长报告 Controller
 */
@RestController
@RequestMapping("/agriculture/cropGrowthReportThird")
public class CropGrowthReportThirdController extends BaseController
{
    @Autowired
    private ICropGrowthReportThirdService cropGrowthReportThirdService;

    /**
     * 查询第三次田间作物生长报告列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportThird:list')")
    @GetMapping("/list")
    public TableDataInfo list(CropGrowthReportThird cropGrowthReportThird)
    {
        startPage();
        List<CropGrowthReportThird> list = cropGrowthReportThirdService.selectCropGrowthReportThirdList(cropGrowthReportThird);
        return getDataTable(list);
    }

    /**
     * 导出第三次田间作物生长报告列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportThird:export')")
    @Log(title = "第三次田间作物生长报告", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CropGrowthReportThird cropGrowthReportThird)
    {
        List<CropGrowthReportThird> list = cropGrowthReportThirdService.selectCropGrowthReportThirdList(cropGrowthReportThird);
        ExcelUtil<CropGrowthReportThird> util = new ExcelUtil<CropGrowthReportThird>(CropGrowthReportThird.class);
        util.exportExcel(response, list, "第三次田间作物生长报告");
    }

    /**
     * 获取第三次田间作物生长报告详细信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportThird:query')")
    @GetMapping(value = "/{reportThirdId}")
    public AjaxResult getInfo(@PathVariable("reportThirdId") Long reportThirdId)
    {
        return AjaxResult.success(cropGrowthReportThirdService.selectCropGrowthReportThirdById(reportThirdId));
    }

    /**
     * 新增第三次田间作物生长报告
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportThird:add')")
    @Log(title = "第三次田间作物生长报告", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CropGrowthReportThird cropGrowthReportThird)
    {
        return toAjax(cropGrowthReportThirdService.insertCropGrowthReportThird(cropGrowthReportThird));
    }

    /**
     * 修改第三次田间作物生长报告
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportThird:edit')")
    @Log(title = "第三次田间作物生长报告", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CropGrowthReportThird cropGrowthReportThird)
    {
        return toAjax(cropGrowthReportThirdService.updateCropGrowthReportThird(cropGrowthReportThird));
    }

    /**
     * 删除第三次田间作物生长报告
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportThird:remove')")
    @Log(title = "第三次田间作物生长报告", businessType = BusinessType.DELETE)
    @DeleteMapping("/{reportThirdIds}")
    public AjaxResult remove(@PathVariable Long[] reportThirdIds)
    {
        return toAjax(cropGrowthReportThirdService.deleteCropGrowthReportThirdByIds(reportThirdIds));
    }
}
