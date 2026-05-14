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
import com.frog.agriculture.domain.CropYieldRecord;
import com.frog.agriculture.service.ICropYieldRecordService;
import com.frog.common.utils.poi.ExcelUtil;
import com.frog.common.core.page.TableDataInfo;

/**
 * 作物测产记录 Controller
 */
@RestController
@RequestMapping("/agriculture/cropYieldRecord")
public class CropYieldRecordController extends BaseController
{
    @Autowired
    private ICropYieldRecordService cropYieldRecordService;

    /**
     * 查询作物测产记录列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropYieldRecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(CropYieldRecord cropYieldRecord)
    {
        startPage();
        List<CropYieldRecord> list = cropYieldRecordService.selectCropYieldRecordList(cropYieldRecord);
        return getDataTable(list);
    }

    /**
     * 导出作物测产记录列表
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropYieldRecord:export')")
    @Log(title = "作物测产记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CropYieldRecord cropYieldRecord)
    {
        List<CropYieldRecord> list = cropYieldRecordService.selectCropYieldRecordList(cropYieldRecord);
        ExcelUtil<CropYieldRecord> util = new ExcelUtil<CropYieldRecord>(CropYieldRecord.class);
        util.exportExcel(response, list, "作物测产记录");
    }

    /**
     * 获取作物测产记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropYieldRecord:query')")
    @GetMapping(value = "/{yieldRecordId}")
    public AjaxResult getInfo(@PathVariable("yieldRecordId") Long yieldRecordId)
    {
        return AjaxResult.success(cropYieldRecordService.selectCropYieldRecordById(yieldRecordId));
    }

    /**
     * 新增作物测产记录
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropYieldRecord:add')")
    @Log(title = "作物测产记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CropYieldRecord cropYieldRecord)
    {
        return toAjax(cropYieldRecordService.insertCropYieldRecord(cropYieldRecord));
    }

    /**
     * 修改作物测产记录
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropYieldRecord:edit')")
    @Log(title = "作物测产记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CropYieldRecord cropYieldRecord)
    {
        return toAjax(cropYieldRecordService.updateCropYieldRecord(cropYieldRecord));
    }

    /**
     * 删除作物测产记录
     */
    @PreAuthorize("@ss.hasPermi('agriculture:cropYieldRecord:remove')")
    @Log(title = "作物测产记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{yieldRecordIds}")
    public AjaxResult remove(@PathVariable Long[] yieldRecordIds)
    {
        return toAjax(cropYieldRecordService.deleteCropYieldRecordByIds(yieldRecordIds));
    }
}
