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
import com.ruoyi.business.domain.DrugType;
import com.ruoyi.business.service.IDrugTypeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 药品类型Controller
 *
 * @author Mr.Chang
 * @date 2026-02
 */
@RestController
@RequestMapping("/business/drupType")
public class DrugTypeController extends BaseController
{
    @Autowired
    private IDrugTypeService drugTypeService;

    /**
     * 查询药品类型列表
     */
    @PreAuthorize("@ss.hasPermi('business:drupType:list')")
    @GetMapping("/list")
    public TableDataInfo list(DrugType drugType)
    {
        startPage();
        List<DrugType> list = drugTypeService.selectDrugTypeList(drugType);
        return getDataTable(list);
    }

    /**
     * 导出药品类型列表
     */
    @PreAuthorize("@ss.hasPermi('business:drupType:export')")
    @Log(title = "药品类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DrugType drugType)
    {
        List<DrugType> list = drugTypeService.selectDrugTypeList(drugType);
        ExcelUtil<DrugType> util = new ExcelUtil<DrugType>(DrugType.class);
        util.exportExcel(response, list, "药品类型数据");
    }

    /**
     * 获取药品类型详细信息
     */
    @PreAuthorize("@ss.hasPermi('business:drupType:query')")
    @GetMapping(value = "/{typeId}")
    public AjaxResult getInfo(@PathVariable("typeId") Long typeId)
    {
        return success(drugTypeService.selectDrugTypeByTypeId(typeId));
    }

    /**
     * 新增药品类型
     */
    @PreAuthorize("@ss.hasPermi('business:drupType:add')")
    @Log(title = "药品类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody DrugType drugType)
    {
        return toAjax(drugTypeService.insertDrugType(drugType));
    }

    /**
     * 修改药品类型
     */
    @PreAuthorize("@ss.hasPermi('business:drupType:edit')")
    @Log(title = "药品类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody DrugType drugType)
    {
        return toAjax(drugTypeService.updateDrugType(drugType));
    }

    /**
     * 删除药品类型
     */
    @PreAuthorize("@ss.hasPermi('business:drupType:remove')")
    @Log(title = "药品类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{typeIds}")
    public AjaxResult remove(@PathVariable Long[] typeIds)
    {
        return toAjax(drugTypeService.deleteDrugTypeByTypeIds(typeIds));
    }
}
