package com.ruoyi.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.domain.UtcStagePlan;
import com.ruoyi.service.IUtcStagePlanService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 阶段配时间方案Controller
 *
 * @author ruoyi
 * @date 2024-05-14
 */
@Api(tags = "阶段配时间方案")
@RestController
@RequestMapping("/utcplan/plan")
public class UtcStagePlanController extends BaseController
{
    @Autowired
    private IUtcStagePlanService utcStagePlanService;

    /**
     * 查询【请填写功能名称】列表
     */
    @ApiOperation(value="查询阶段配时间方案列表")
    @PreAuthorize("@ss.hasPermi('system:plan:list')")
    @GetMapping("/list")
    public TableDataInfo list(UtcStagePlan utcStagePlan) {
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
    public void export(HttpServletResponse response, UtcStagePlan utcStagePlan) {
        List<UtcStagePlan> list = utcStagePlanService.selectUtcStagePlanList(utcStagePlan);
        ExcelUtil<UtcStagePlan> util = new ExcelUtil<UtcStagePlan>(UtcStagePlan.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @ApiOperation(value="获取阶段配时间方案详细信息")
    @PreAuthorize("@ss.hasPermi('system:plan:query')")
    @GetMapping(value = "/{stageplanId}")
    public AjaxResult getInfo(@PathVariable("stageplanId") Long stageplanId) {
        return success(utcStagePlanService.selectUtcStagePlanByStageplanId(stageplanId));
    }

    /**
     * 新增【请填写功能名称】
     */
    @ApiOperation(value="新增阶段配时间方案")
    @PreAuthorize("@ss.hasPermi('system:plan:add')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcStagePlan utcStagePlan) {
        utcStagePlan.setCreateBy(getUsername());
        return toAjax(utcStagePlanService.insertUtcStagePlan(utcStagePlan));
    }

    /**
     * 修改【请填写功能名称】
     */
    @ApiOperation(value="修改【请填写功能名称】")
    @PreAuthorize("@ss.hasPermi('system:plan:edit')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcStagePlan utcStagePlan) {
        utcStagePlan.setUpdateBy(getUsername());
        return toAjax(utcStagePlanService.updateUtcStagePlan(utcStagePlan));
    }

    /**
     * 删除【请填写功能名称】
     */
    @ApiOperation(value="删除【请填写功能名称】")
    @PreAuthorize("@ss.hasPermi('system:plan:remove')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
	@DeleteMapping("/{stageplanIds}")
    public AjaxResult remove(@PathVariable Long[] stageplanIds) {
        return toAjax(utcStagePlanService.deleteUtcStagePlanByStageplanIds(stageplanIds));
    }
}
