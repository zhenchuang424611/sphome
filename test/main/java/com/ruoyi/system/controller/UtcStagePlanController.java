package com.ruoyi.system.controller;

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
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.UtcStagePlan;
import com.ruoyi.system.service.IUtcStagePlanService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 【请填写功能名称】Controller
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@RestController
@RequestMapping("/system/plan")
public class UtcStagePlanController extends BaseController
{
    @Autowired
    private IUtcStagePlanService utcStagePlanService;

    /**
     * 查询【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:plan:list')")
    @GetMapping("/list")
    public TableDataInfo list(UtcStagePlan utcStagePlan)
    {
        startPage();
        List<UtcStagePlan> list = utcStagePlanService.selectUtcStagePlanList(utcStagePlan);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:plan:export')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcStagePlan utcStagePlan)
    {
        List<UtcStagePlan> list = utcStagePlanService.selectUtcStagePlanList(utcStagePlan);
        ExcelUtil<UtcStagePlan> util = new ExcelUtil<UtcStagePlan>(UtcStagePlan.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:plan:query')")
    @GetMapping(value = "/{stageplanId}")
    public AjaxResult getInfo(@PathVariable("stageplanId") Long stageplanId)
    {
        return success(utcStagePlanService.selectUtcStagePlanByStageplanId(stageplanId));
    }

    /**
     * 新增【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('system:plan:add')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcStagePlan utcStagePlan)
    {
        return toAjax(utcStagePlanService.insertUtcStagePlan(utcStagePlan));
    }

    /**
     * 修改【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('system:plan:edit')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcStagePlan utcStagePlan)
    {
        return toAjax(utcStagePlanService.updateUtcStagePlan(utcStagePlan));
    }

    /**
     * 删除【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('system:plan:remove')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
	@DeleteMapping("/{stageplanIds}")
    public AjaxResult remove(@PathVariable Long[] stageplanIds)
    {
        return toAjax(utcStagePlanService.deleteUtcStagePlanByStageplanIds(stageplanIds));
    }
}
