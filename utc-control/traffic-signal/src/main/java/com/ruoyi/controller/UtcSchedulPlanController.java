package com.ruoyi.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import io.swagger.annotations.ApiParam;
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
import com.ruoyi.domain.UtcSchedulPlan;
import com.ruoyi.service.IUtcSchedulPlanService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 调度计划Controller
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Api(tags = "调度计划接口")
@RestController
@RequestMapping("/system/schedulePlan")
public class UtcSchedulPlanController extends BaseController
{
    @Autowired
    private IUtcSchedulPlanService utcSchedulPlanService;

    /**
     * 查询调度计划列表
     */
    @ApiOperation(value="查询调度计划列表")
    @PreAuthorize("@ss.hasPermi('system:plan:list')")
    @GetMapping("/list")
    public TableDataInfo list(UtcSchedulPlan utcSchedulPlan)
    {
        startPage();
        List<UtcSchedulPlan> list = utcSchedulPlanService.selectUtcSchedulPlanList(utcSchedulPlan);
        return getDataTable(list);
    }

    /**
     * 导出调度计划列表
     */
    @PreAuthorize("@ss.hasPermi('system:plan:export')")
    @Log(title = "调度计划", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcSchedulPlan utcSchedulPlan)
    {
        List<UtcSchedulPlan> list = utcSchedulPlanService.selectUtcSchedulPlanList(utcSchedulPlan);
        ExcelUtil<UtcSchedulPlan> util = new ExcelUtil<UtcSchedulPlan>(UtcSchedulPlan.class);
        util.exportExcel(response, list, "调度计划数据");
    }

    /**
     * 获取调度计划详细信息
     */
    @ApiOperation(value="获取调度计划详细信息")
    @PreAuthorize("@ss.hasPermi('system:plan:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(utcSchedulPlanService.selectUtcSchedulPlanByID(ID));
    }

    @ApiOperation(value = "通过路口id获取详细信息")
    @PreAuthorize("@ss.hasPermi('system:plan:query')")
    @GetMapping
    public AjaxResult getByCrossId(@ApiParam(value = "路口id",required = true) String crossId){
        return success(utcSchedulPlanService.selectByCrossId(crossId));
    }

    /**
     * 新增调度计划
     */
    @ApiOperation(value="新增调度计划")
    @PreAuthorize("@ss.hasPermi('system:plan:add')")
    @Log(title = "调度计划", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcSchedulPlan utcSchedulPlan)
    {
        utcSchedulPlan.setCreateBy(getUsername());
        int result = utcSchedulPlanService.insertUtcSchedulPlan(utcSchedulPlan);
        if (result == -1) {
            return error("调度计划未分配路口，或调度计划数量过多，不允许添加");
        }
        return toAjax(Math.toIntExact(utcSchedulPlan.getId()));
    }

    /**
     * 修改调度计划
     */
    @ApiOperation(value="修改调度计划")
    @PreAuthorize("@ss.hasPermi('system:plan:edit')")
    @Log(title = "调度计划", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcSchedulPlan utcSchedulPlan)
    {
        utcSchedulPlan.setUpdateBy(getUsername());
        return toAjax(utcSchedulPlanService.updateUtcSchedulPlan(utcSchedulPlan));
    }

    /**
     * 根据id删除调度计划
     */
    @ApiOperation(value="根据id删除调度计划")
    @PreAuthorize("@ss.hasPermi('system:plan:remove')")
    @Log(title = "调度计划", businessType = BusinessType.DELETE)
    @DeleteMapping("/id")
    public AjaxResult deleteById(@RequestBody UtcSchedulPlan utcSchedulPlan){
        Long id = utcSchedulPlan.getId();
        return toAjax(utcSchedulPlanService.deleteUtcSchedulPlanByID(id));
    }

    @ApiOperation(value="根据id删除调度计划")
    @PreAuthorize("@ss.hasPermi('system:plan:remove')")
    @Log(title = "调度计划", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteByIdAndPlanName(@RequestBody UtcSchedulPlan utcSchedulPlan){
        return toAjax(utcSchedulPlanService.deleteUtcSchedulPlanByIdAndCrossId(utcSchedulPlan));
    }

    /**
     * 删除调度计划
     */
    @ApiOperation(value="删除调度计划")
    @PreAuthorize("@ss.hasPermi('system:plan:remove')")
    @Log(title = "调度计划", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(utcSchedulPlanService.deleteUtcSchedulPlanByIDs(IDs));
    }
}
