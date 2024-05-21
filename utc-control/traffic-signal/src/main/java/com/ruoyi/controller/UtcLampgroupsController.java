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
import com.ruoyi.domain.UtcLampgroups;
import com.ruoyi.service.IUtcLampgroupsService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 信号灯组Controller
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Api(tags = "信号灯组参数接口")
@RestController
@RequestMapping("/system/lampgroups")
public class UtcLampgroupsController extends BaseController
{
    @Autowired
    private IUtcLampgroupsService utcLampgroupsService;

    /**
     * 查询信号灯组列表
     */
    @ApiOperation(value="查询信号灯组参数列表")
    @PreAuthorize("@ss.hasPermi('system:lampgroups:list')")
    @GetMapping("/list")
    public TableDataInfo list(UtcLampgroups utcLampgroups)
    {
        startPage();
        List<UtcLampgroups> list = utcLampgroupsService.selectUtcLampgroupsList(utcLampgroups);
        return getDataTable(list);
    }

    /**
     * 导出信号灯组列表
     */
    @PreAuthorize("@ss.hasPermi('system:lampgroups:export')")
    @Log(title = "信号灯组参数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcLampgroups utcLampgroups)
    {
        List<UtcLampgroups> list = utcLampgroupsService.selectUtcLampgroupsList(utcLampgroups);
        ExcelUtil<UtcLampgroups> util = new ExcelUtil<UtcLampgroups>(UtcLampgroups.class);
        util.exportExcel(response, list, "信号灯组参数数据");
    }

    /**
     * 获取信号灯组详细信息
     */
    @ApiOperation(value="获取信号灯组参数详细信息")
    @PreAuthorize("@ss.hasPermi('system:lampgroups:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(utcLampgroupsService.selectUtcLampgroupsByID(ID));
    }

    /**
     * 新增信号灯组
     */
    @ApiOperation(value="新增信号灯组参数")
    @PreAuthorize("@ss.hasPermi('system:lampgroups:add')")
    @Log(title = "信号灯组参数", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcLampgroups utcLampgroups)
    {
        utcLampgroups.setCreateBy(getUsername());
        return toAjax(utcLampgroupsService.insertUtcLampgroups(utcLampgroups));
    }

    /**
     * 修改信号灯组
     */
    @ApiOperation(value="修改信号灯组参数")
    @PreAuthorize("@ss.hasPermi('system:lampgroups:edit')")
    @Log(title = "信号灯组参数", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcLampgroups utcLampgroups)
    {
        utcLampgroups.setUpdateBy(getUsername());
        return toAjax(utcLampgroupsService.updateUtcLampgroups(utcLampgroups));
    }

    /**
     * 根据id删除信号灯组参数
     */
    @ApiOperation(value="根据id删除信号灯组参数")
    @PreAuthorize("@ss.hasPermi('system:lampgroups:remove')")
    @Log(title = "信号灯组参数", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody UtcLampgroups utcLampgroups){
        Long id = utcLampgroups.getId();
        return toAjax(utcLampgroupsService.deleteUtcLampgroupsByID(id));
    }

    /**
     * 删除信号灯组
     */
    @ApiOperation(value="删除信号灯组参数")
    @PreAuthorize("@ss.hasPermi('system:lampgroups:remove')")
    @Log(title = "信号灯组参数", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(utcLampgroupsService.deleteUtcLampgroupsByIDs(IDs));
    }
}
