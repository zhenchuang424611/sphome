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
import com.ruoyi.domain.UtcSignalAlarm;
import com.ruoyi.service.IUtcSignalAlarmService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 信号机报警记录Controller
 *
 * @author ruoyi
 * @date 2024-07-19
 */
@Api("信号机报警记录")
@RestController
@RequestMapping("/system/alarm")
public class UtcSignalAlarmController extends BaseController
{
    @Autowired
    private IUtcSignalAlarmService utcSignalAlarmService;

    /**
     * 查询信号机报警记录列表
     */
    @ApiOperation(value="查询信号机报警记录列表")
    @PreAuthorize("@ss.hasPermi('system:alarm:list')")
    @GetMapping("/listForm")
    public TableDataInfo list(UtcSignalAlarm utcSignalAlarm)
    {
        startPage();
        List<UtcSignalAlarm> list = utcSignalAlarmService.selectUtcSignalAlarmList(utcSignalAlarm);
        return getDataTable(list);
    }

    /**
     * 查询信号机报警记录
     */
    @ApiOperation(value="查询信号机报警记录列表")
    @PreAuthorize("@ss.hasPermi('system:alarm:list')")
    @GetMapping("/list")
    public AjaxResult getList(UtcSignalAlarm utcSignalAlarm) {
        List<UtcSignalAlarm> list = utcSignalAlarmService.selectUtcSignalAlarmList(utcSignalAlarm);
        return success(list);
    }


    /**
     * 导出信号机报警记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:alarm:export')")
    @Log(title = "信号机报警记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcSignalAlarm utcSignalAlarm)
    {
        List<UtcSignalAlarm> list = utcSignalAlarmService.selectUtcSignalAlarmList(utcSignalAlarm);
        ExcelUtil<UtcSignalAlarm> util = new ExcelUtil<UtcSignalAlarm>(UtcSignalAlarm.class);
        util.exportExcel(response, list, "信号机报警记录数据");
    }

    /**
     * 获取信号机报警记录详细信息
     */
    @ApiOperation(value="获取信号机报警记录详细信息")
    @PreAuthorize("@ss.hasPermi('system:alarm:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(utcSignalAlarmService.selectUtcSignalAlarmById(ID));
    }

    /**
     * 新增信号机报警记录
     */
    @ApiOperation(value="新增信号机报警记录")
    @PreAuthorize("@ss.hasPermi('system:alarm:add')")
    @Log(title = "信号机报警记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcSignalAlarm utcSignalAlarm)
    {
        return toAjax(utcSignalAlarmService.insertUtcSignalAlarm(utcSignalAlarm));
    }

    /**
     * 修改信号机报警记录
     */
    @ApiOperation(value="修改信号机报警记录")
    @PreAuthorize("@ss.hasPermi('system:alarm:edit')")
    @Log(title = "信号机报警记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcSignalAlarm utcSignalAlarm)
    {
        return toAjax(utcSignalAlarmService.updateUtcSignalAlarm(utcSignalAlarm));
    }

    /**
     * 删除信号机报警记录
     */
    @ApiOperation(value="删除信号机报警记录")
    @PreAuthorize("@ss.hasPermi('system:alarm:remove')")
    @Log(title = "信号机报警记录", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody UtcSignalAlarm utcSignalAlarm) {
        System.out.println(utcSignalAlarm);
        Long id = utcSignalAlarm.getId();
        return toAjax(utcSignalAlarmService.deleteUtcSignalAlarmById(id));
    }

    /**
     * 删除信号机报警记录
     */
    @ApiOperation(value="删除信号机报警记录")
    @PreAuthorize("@ss.hasPermi('system:alarm:remove')")
    @Log(title = "信号机报警记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(utcSignalAlarmService.deleteUtcSignalAlarmByIDs(IDs));
    }
}
