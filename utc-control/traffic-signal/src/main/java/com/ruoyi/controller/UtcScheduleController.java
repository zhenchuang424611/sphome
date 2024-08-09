package com.ruoyi.controller;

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
import com.ruoyi.domain.UtcSchedule;
import com.ruoyi.service.IUtcScheduleService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 调度计划Controller
 *
 * @author ruoyi
 * @date 2024-06-04
 */
@Api("调度计划表接口")
@RestController
@RequestMapping("/system/schedule")
public class UtcScheduleController extends BaseController
{
    @Autowired
    private IUtcScheduleService utcScheduleService;

    /**
     * 查询调度计划列表
     */
    @ApiOperation(value="查询调度计划列表")
    @PreAuthorize("@ss.hasPermi('system:schedule:list')")
    @GetMapping("/list")
    public TableDataInfo list(UtcSchedule utcSchedule)
    {
        startPage();
        List<UtcSchedule> list = utcScheduleService.selectUtcScheduleList(utcSchedule);
        return getDataTable(list);
    }

    /**
     * 导出调度计划列表
     */
    @PreAuthorize("@ss.hasPermi('system:schedule:export')")
    @Log(title = "调度计划", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcSchedule utcSchedule)
    {
        List<UtcSchedule> list = utcScheduleService.selectUtcScheduleList(utcSchedule);
        ExcelUtil<UtcSchedule> util = new ExcelUtil<UtcSchedule>(UtcSchedule.class);
        util.exportExcel(response, list, "调度计划数据");
    }

    /**
     * 获取调度计划详细信息
     */
    @ApiOperation(value="获取调度计划详细信息")
    @PreAuthorize("@ss.hasPermi('system:schedule:query')")
    @GetMapping(value = "/{scheduleId}")
    public AjaxResult getInfo(@PathVariable("scheduleId") Long scheduleId)
    {
        return success(utcScheduleService.selectUtcScheduleByScheduleId(scheduleId));
    }

    /** 根据路口id获取调度计划 */
    @ApiOperation(value = "根据路口id获取详细信息")
    @PreAuthorize("@ss.hasPermi('system:schedule:query')")
    @GetMapping
    public AjaxResult getByCrossId(Long crossId){
        return success(utcScheduleService.selectUtcScheduleByCrossId(crossId));
    }

    /**
     * 新增调度计划
     */
    @ApiOperation(value="新增调度计划")
    @PreAuthorize("@ss.hasPermi('system:schedule:add')")
    @Log(title = "调度计划", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcSchedule utcSchedule)
    {
        int result = utcScheduleService.insertUtcSchedule(utcSchedule);
        if (result == -1) {
            return error("调度计划未分配路口，或调度计划数量过多，不允许添加");
        }
        return toAjax(Math.toIntExact(utcSchedule.getScheduleId()));
    }

    /**
     * 修改调度计划
     */
    @ApiOperation(value="修改调度计划")
    @PreAuthorize("@ss.hasPermi('system:schedule:edit')")
    @Log(title = "调度计划", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcSchedule utcSchedule)
    {
        return toAjax(utcScheduleService.updateUtcSchedule(utcSchedule));
    }

    /**
     * 根据scheduleId删除调度计划
     */
    @ApiOperation(value="根据scheduleId删除调度计划")
    @PreAuthorize("@ss.hasPermi('system:schedule:remove')")
    @Log(title = "调度计划", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteByScheduleId(@RequestBody UtcSchedule utcSchedule){
        return toAjax(utcScheduleService.deleteUtcScheduleByScheduleId(utcSchedule.getScheduleId()));
    }

    /**
     * 删除调度计划
     */
    @ApiOperation(value="删除调度计划")
    @PreAuthorize("@ss.hasPermi('system:schedule:remove')")
    @Log(title = "调度计划", businessType = BusinessType.DELETE)
	@DeleteMapping("/{scheduleIds}")
    public AjaxResult remove(@PathVariable Long[] scheduleIds)
    {
        return toAjax(utcScheduleService.deleteUtcScheduleByScheduleIds(scheduleIds));
    }
}
