package com.ruoyi.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.service.IUtcSchedulPlanService;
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
import com.ruoyi.domain.UtcPlan;
import com.ruoyi.service.IUtcPlanService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 日计划Controller
 *
 * @author ruoyi
 * @date 2024-05-28
 */
@Api(tags = "日计划")
@RestController
@RequestMapping("/system/plan")
public class UtcPlanController extends BaseController
{
    @Autowired
    private IUtcPlanService utcPlanService;

    @Autowired
    private IUtcSchedulPlanService utcSchedulPlanService;

    /**
     * 查询日计划列表
     */
    @ApiOperation(value="查询日计划列表")
    @PreAuthorize("@ss.hasPermi('system:plan:list')")
    @GetMapping("/list")
    public TableDataInfo list(UtcPlan utcPlan)
    {
        startPage();
        List<UtcPlan> list = utcPlanService.selectUtcPlanList(utcPlan);
        return getDataTable(list);
    }

    /**
     * 导出日计划列表
     */
    @PreAuthorize("@ss.hasPermi('system:plan:export')")
    @Log(title = "日计划", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcPlan utcPlan)
    {
        List<UtcPlan> list = utcPlanService.selectUtcPlanList(utcPlan);
        ExcelUtil<UtcPlan> util = new ExcelUtil<UtcPlan>(UtcPlan.class);
        util.exportExcel(response, list, "日计划数据");
    }

    /**
     * 获取日计划详细信息
     */
    @ApiOperation(value="获取日计划详细信息")
    @PreAuthorize("@ss.hasPermi('system:plan:query')")
    @GetMapping(value = "/{planId}")
    public AjaxResult getInfo(@PathVariable("planId") Long planId)
    {
        return success(utcPlanService.selectUtcPlanByPlanId(planId));
    }

    /**
     * 通过crossId查找数据
     */
    @ApiOperation(value="通过crossId查找数据")
    @PreAuthorize("@ss.hasPermi('system:plan:query')")
    @GetMapping(value = "/cross")
    public AjaxResult getByCrossId(Long crossId){
        return success(utcPlanService.selectUtcPlanByCrossId(crossId));
    }

    /**
     * 新增日计划
     */
    @ApiOperation(value="新增日计划")
    @PreAuthorize("@ss.hasPermi('system:plan:add')")
    @Log(title = "日计划", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcPlan utcPlan)
    {
        int result = utcPlanService.insertUtcPlan(utcPlan);
        if (result == -1) {
            return error("日计划未分配路口，或日计划数量过多，不允许添加");
        }
        return toAjax(Math.toIntExact(utcPlan.getPlanId()));
    }

    /**
     * 修改日计划
     */
    @ApiOperation(value="修改日计划")
    @PreAuthorize("@ss.hasPermi('system:plan:edit')")
    @Log(title = "日计划", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcPlan utcPlan)
    {
        utcPlan.setUpdateBy(getUsername());
        return toAjax(utcPlanService.updateUtcPlan(utcPlan));
    }

    /**
     * 删除日计划
     */
    @ApiOperation(value="删除日计划")
    @PreAuthorize("@ss.hasPermi('system:plan:remove')")
    @Log(title = "日计划", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult removeById(@RequestBody UtcPlan utcPlan){
        Long utcPlanId = utcPlan.getPlanId();
        if (utcSchedulPlanService.checkScheduleExistPlan(utcPlanId)) {
            return warn("日计划已被分配到调度表中，不允许删除");
        }
        return toAjax(utcPlanService.deleteUtcPlanByPlanId(utcPlanId));
    }

    /**
     * 删除日计划
     */
    @ApiOperation(value="删除日计划")
    @PreAuthorize("@ss.hasPermi('system:plan:remove')")
    @Log(title = "日计划", businessType = BusinessType.DELETE)
	@DeleteMapping("/{planIds}")
    public AjaxResult remove(@PathVariable Long[] planIds)
    {
        return toAjax(utcPlanService.deleteUtcPlanByPlanIds(planIds));
    }
}
