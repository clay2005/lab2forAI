package com.ruoyi.business.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.business.domain.DrugOut;
import com.ruoyi.business.service.IDrugOutService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 药品出库Controller
 *
 * @author Mr.Chang
 * @date 2026-03
 */
@RestController
@RequestMapping("/business/drugOut")
public class DrugOutController extends BaseController
{
    @Autowired
    private IDrugOutService drugOutService;

    /**
     * 查询药品出库列表
     */
    @PreAuthorize("@ss.hasPermi('business:drugOut:list')")
    @GetMapping("/list")
    public TableDataInfo list(DrugOut drugOut)
    {
        startPage();
        List<DrugOut> list = drugOutService.selectDrugOutList(drugOut);
        return getDataTable(list);
    }

    /**
     * 导出药品出库列表
     */
    @PreAuthorize("@ss.hasPermi('business:drugOut:export')")
    @Log(title = "药品出库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DrugOut drugOut)
    {
        List<DrugOut> list = drugOutService.selectDrugOutList(drugOut);
        ExcelUtil<DrugOut> util = new ExcelUtil<DrugOut>(DrugOut.class);
        util.exportExcel(response, list, "药品出库数据");
    }

    /**
     * 获取药品出库详细信息
     */
    @PreAuthorize("@ss.hasPermi('business:drugOut:query')")
    @GetMapping(value = "/{outId}")
    public AjaxResult getInfo(@PathVariable("outId") Long outId)
    {
        return success(drugOutService.selectDrugOutByOutId(outId));
    }

    /**
     * 新增药品出库
     */
    @PreAuthorize("@ss.hasPermi('business:drugOut:add')")
    @Log(title = "药品出库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody DrugOut drugOut)
    {
        return toAjax(drugOutService.insertDrugOut(drugOut));
    }

    /**
     * 修改药品出库
     */
    @PreAuthorize("@ss.hasPermi('business:drugOut:edit')")
    @Log(title = "药品出库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody DrugOut drugOut)
    {
        return toAjax(drugOutService.updateDrugOut(drugOut));
    }

    /**
     * 删除药品出库
     */
    @PreAuthorize("@ss.hasPermi('business:drugOut:remove')")
    @Log(title = "药品出库", businessType = BusinessType.DELETE)
	@DeleteMapping("/{outIds}")
    public AjaxResult remove(@PathVariable Long[] outIds)
    {
        return toAjax(drugOutService.deleteDrugOutByOutIds(outIds));
    }
}
