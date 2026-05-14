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
import com.frog.agriculture.domain.CropGrowthReportSecond;
import com.frog.agriculture.service.ICropGrowthReportSecondService;
import com.frog.common.utils.poi.ExcelUtil;
import com.frog.common.core.page.TableDataInfo;

/**
 * 第二次田间作物生长报告 Controller
 */
@RestController
@RequestMapping("/agriculture/cropGrowthReportSecond")
public class CropGrowthReportSecondController extends BaseController
{
    @Autowired
    private ICropGrowthReportSecondService cropGrowthReportSecondService;

    /**
     * 查询第二次田间作物生长报告列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportSecond:list')")
    @GetMapping("/list")
    public TableDataInfo list(CropGrowthReportSecond cropGrowthReportSecond)
    {
        startPage();
        List<CropGrowthReportSecond> list = cropGrowthReportSecondService.selectCropGrowthReportSecondList(cropGrowthReportSecond);
        return getDataTable(list);
    }

    /**
     * 导出第二次田间作物生长报告列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportSecond:export')")
    @Log(title = "第二次田间作物生长报告", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CropGrowthReportSecond cropGrowthReportSecond)
    {
        List<CropGrowthReportSecond> list = cropGrowthReportSecondService.selectCropGrowthReportSecondList(cropGrowthReportSecond);
        ExcelUtil<CropGrowthReportSecond> util = new ExcelUtil<CropGrowthReportSecond>(CropGrowthReportSecond.class);
        util.exportExcel(response, list, "第二次田间作物生长报告");
    }

    /**
     * 获取第二次田间作物生长报告详细信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportSecond:query')")
    @GetMapping(value = "/{reportSecondId}")
    public AjaxResult getInfo(@PathVariable("reportSecondId") Long reportSecondId)
    {
        return AjaxResult.success(cropGrowthReportSecondService.selectCropGrowthReportSecondById(reportSecondId));
    }

    /**
     * 新增第二次田间作物生长报告
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportSecond:add')")
    @Log(title = "第二次田间作物生长报告", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CropGrowthReportSecond cropGrowthReportSecond)
    {
        return toAjax(cropGrowthReportSecondService.insertCropGrowthReportSecond(cropGrowthReportSecond));
    }

    /**
     * 修改第二次田间作物生长报告
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportSecond:edit')")
    @Log(title = "第二次田间作物生长报告", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CropGrowthReportSecond cropGrowthReportSecond)
    {
        return toAjax(cropGrowthReportSecondService.updateCropGrowthReportSecond(cropGrowthReportSecond));
    }

    /**
     * 删除第二次田间作物生长报告
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropGrowthReportSecond:remove')")
    @Log(title = "第二次田间作物生长报告", businessType = BusinessType.DELETE)
    @DeleteMapping("/{reportSecondIds}")
    public AjaxResult remove(@PathVariable Long[] reportSecondIds)
    {
        return toAjax(cropGrowthReportSecondService.deleteCropGrowthReportSecondByIds(reportSecondIds));
    }
}
