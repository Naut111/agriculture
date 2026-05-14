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
import com.frog.agriculture.domain.CropGrowthReportFourth;
import com.frog.agriculture.service.ICropGrowthReportFourthService;
import com.frog.common.utils.poi.ExcelUtil;
import com.frog.common.core.page.TableDataInfo;

/**
 * 第四次田间作物生长报告 Controller
 */
@RestController
@RequestMapping("/agriculture/cropGrowthReportFourth")
public class CropGrowthReportFourthController extends BaseController
{
    @Autowired
    private ICropGrowthReportFourthService cropGrowthReportFourthService;

    /**
     * 查询第四次田间作物生长报告列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportFourth:list')")
    @GetMapping("/list")
    public TableDataInfo list(CropGrowthReportFourth cropGrowthReportFourth)
    {
        startPage();
        List<CropGrowthReportFourth> list = cropGrowthReportFourthService.selectCropGrowthReportFourthList(cropGrowthReportFourth);
        return getDataTable(list);
    }

    /**
     * 导出第四次田间作物生长报告列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportFourth:export')")
    @Log(title = "第四次田间作物生长报告", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CropGrowthReportFourth cropGrowthReportFourth)
    {
        List<CropGrowthReportFourth> list = cropGrowthReportFourthService.selectCropGrowthReportFourthList(cropGrowthReportFourth);
        ExcelUtil<CropGrowthReportFourth> util = new ExcelUtil<CropGrowthReportFourth>(CropGrowthReportFourth.class);
        util.exportExcel(response, list, "第四次田间作物生长报告");
    }

    /**
     * 获取第四次田间作物生长报告详细信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportFourth:query')")
    @GetMapping(value = "/{reportFourthId}")
    public AjaxResult getInfo(@PathVariable("reportFourthId") Long reportFourthId)
    {
        return AjaxResult.success(cropGrowthReportFourthService.selectCropGrowthReportFourthById(reportFourthId));
    }

    /**
     * 新增第四次田间作物生长报告
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportFourth:add')")
    @Log(title = "第四次田间作物生长报告", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CropGrowthReportFourth cropGrowthReportFourth)
    {
        return toAjax(cropGrowthReportFourthService.insertCropGrowthReportFourth(cropGrowthReportFourth));
    }

    /**
     * 修改第四次田间作物生长报告
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportFourth:edit')")
    @Log(title = "第四次田间作物生长报告", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CropGrowthReportFourth cropGrowthReportFourth)
    {
        return toAjax(cropGrowthReportFourthService.updateCropGrowthReportFourth(cropGrowthReportFourth));
    }

    /**
     * 删除第四次田间作物生长报告
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportFourth:remove')")
    @Log(title = "第四次田间作物生长报告", businessType = BusinessType.DELETE)
    @DeleteMapping("/{reportFourthIds}")
    public AjaxResult remove(@PathVariable Long[] reportFourthIds)
    {
        return toAjax(cropGrowthReportFourthService.deleteCropGrowthReportFourthByIds(reportFourthIds));
    }
}
