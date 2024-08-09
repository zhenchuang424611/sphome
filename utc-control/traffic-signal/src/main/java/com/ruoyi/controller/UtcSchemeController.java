package com.ruoyi.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.service.IUtcPlanSchemeService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.domain.UtcScheme;
import com.ruoyi.service.IUtcSchemeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 配时方案Controller
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Api(tags = "配时方案接口")
@RestController
@RequestMapping("/system/scheme")
public class UtcSchemeController extends BaseController
{
    @Autowired
    private IUtcSchemeService utcSchemeService;

    @Autowired
    private IUtcPlanSchemeService utcPlanSchemeService;

    /**
     * 查询配时方案列表
     */
    @ApiOperation(value="查询配时方案列表")
    @PreAuthorize("@ss.hasPermi('system:plan:list')")
    @GetMapping("/list")
    public TableDataInfo list(UtcScheme utcScheme)
    {
        startPage();
        List<UtcScheme> list = utcSchemeService.selectUtcSchemeList(utcScheme);
        return getDataTable(list);
    }

    /**
     * 导出配时方案列表
     */
    @PreAuthorize("@ss.hasPermi('system:plan:export')")
    @Log(title = "配时方案", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcScheme utcScheme)
    {
        List<UtcScheme> list = utcSchemeService.selectUtcSchemeList(utcScheme);
        ExcelUtil<UtcScheme> util = new ExcelUtil<UtcScheme>(UtcScheme.class);
        util.exportExcel(response, list, "配时方案数据");
    }

    /**
     * 获取配时方案详细信息
     */
    @ApiOperation(value="获取配时方案详细信息")
    @PreAuthorize("@ss.hasPermi('system:plan:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(utcSchemeService.selectUtcSchemeByID(ID));
    }

    /**
     * 根据路口id获取配时方案
     */
    @ApiOperation(value = "根据路口id获取配时方案")
    @PreAuthorize("@ss.hasPermi('system:plan:list')")
    @GetMapping("/cross")
    public AjaxResult getByCrossId(@RequestParam Long crossId){
        return success(utcSchemeService.selectUtcSchemesByCrossId(crossId));
    }

    /**
     * 新增配时方案
     */
    @ApiOperation(value="新增配时方案")
    @PreAuthorize("@ss.hasPermi('system:plan:add')")
    @Log(title = "配时方案", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcScheme utcScheme)
    {
        utcScheme.setCreateBy(getUsername());
        int result = utcSchemeService.insertUtcScheme(utcScheme);
        if (result == -1) {
            return error("方案未配置路口，或阶段数量过多，不允许添加");
        }
        return toAjax(Math.toIntExact(utcScheme.getId()));
    }

    /**
     * 修改配时方案
     */
    @ApiOperation(value="修改配时方案")
    @PreAuthorize("@ss.hasPermi('system:plan:edit')")
    @Log(title = "配时方案", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcScheme utcScheme)
    {
        utcScheme.setUpdateBy(getUsername());
        return toAjax(utcSchemeService.updateUtcScheme(utcScheme));
    }

    /**
     * 根据id删除配时方案
     */
    @ApiOperation(value="根据id删除配时方案")
    @PreAuthorize("@ss.hasPermi('system:plan:remove')")
    @Log(title = "配时方案", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody UtcScheme utcScheme){
        Long id = utcScheme.getId();
        if (utcPlanSchemeService.checkPlanExistScheme(id)) {
            return warn("方案已被分配至日计划中，不允许删除");
        }
        return toAjax(utcSchemeService.deleteUtcSchemeByID(id));
    }

    /**
     * 删除配时方案
     */
    @ApiOperation(value="删除配时方案")
    @PreAuthorize("@ss.hasPermi('system:plan:remove')")
    @Log(title = "配时方案", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(utcSchemeService.deleteUtcSchemeByIDs(IDs));
    }
}
