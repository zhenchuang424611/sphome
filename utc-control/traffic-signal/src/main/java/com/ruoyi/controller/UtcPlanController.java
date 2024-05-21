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
import com.ruoyi.domain.UtcPlan;
import com.ruoyi.service.IUtcPlanService;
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
@RequestMapping("/system/plan")
public class UtcPlanController extends BaseController
{
    @Autowired
    private IUtcPlanService utcPlanService;

    /**
     * 查询配时方案列表
     */
    @ApiOperation(value="查询配时方案列表")
    @PreAuthorize("@ss.hasPermi('system:plan:list')")
    @GetMapping("/list")
    public TableDataInfo list(UtcPlan utcPlan)
    {
        startPage();
        List<UtcPlan> list = utcPlanService.selectUtcPlanList(utcPlan);
        return getDataTable(list);
    }

    /**
     * 导出配时方案列表
     */
    @PreAuthorize("@ss.hasPermi('system:plan:export')")
    @Log(title = "配时方案", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcPlan utcPlan)
    {
        List<UtcPlan> list = utcPlanService.selectUtcPlanList(utcPlan);
        ExcelUtil<UtcPlan> util = new ExcelUtil<UtcPlan>(UtcPlan.class);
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
        return success(utcPlanService.selectUtcPlanByID(ID));
    }

    /**
     * 新增配时方案
     */
    @ApiOperation(value="新增配时方案")
    @PreAuthorize("@ss.hasPermi('system:plan:add')")
    @Log(title = "配时方案", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcPlan utcPlan)
    {
        utcPlan.setCreateBy(getUsername());
        return toAjax(utcPlanService.insertUtcPlan(utcPlan));
    }

    /**
     * 修改配时方案
     */
    @ApiOperation(value="修改配时方案")
    @PreAuthorize("@ss.hasPermi('system:plan:edit')")
    @Log(title = "配时方案", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcPlan utcPlan)
    {
        utcPlan.setUpdateBy(getUsername());
        return toAjax(utcPlanService.updateUtcPlan(utcPlan));
    }

    /**
     * 根据id删除配时方案
     */
    @ApiOperation(value="根据id删除配时方案")
    @PreAuthorize("@ss.hasPermi('system:plan:remove')")
    @Log(title = "配时方案", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody UtcPlan utcPlan){
        Long id = utcPlan.getId();
        return toAjax(utcPlanService.deleteUtcPlanByID(id));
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
        return toAjax(utcPlanService.deleteUtcPlanByIDs(IDs));
    }
}
