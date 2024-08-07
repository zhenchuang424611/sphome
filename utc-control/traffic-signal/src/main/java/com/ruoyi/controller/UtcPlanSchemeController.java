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
import com.ruoyi.domain.UtcPlanScheme;
import com.ruoyi.service.IUtcPlanSchemeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 日计划与方案关系Controller
 *
 * @author ruoyi
 * @date 2024-05-28
 */
@Api(tags = "日计划与方案关系")
@RestController
@RequestMapping("/system/planScheme")
public class UtcPlanSchemeController extends BaseController
{
    @Autowired
    private IUtcPlanSchemeService utcPlanSchemeService;

    /**
     * 查询日计划与方案关系列表
     */
    @ApiOperation(value="查询日计划与方案关系列表")
    @PreAuthorize("@ss.hasPermi('system:scheme:list')")
    @GetMapping("/list")
    public TableDataInfo list(UtcPlanScheme utcPlanScheme)
    {
        startPage();
        List<UtcPlanScheme> list = utcPlanSchemeService.selectUtcPlanSchemeList(utcPlanScheme);
        return getDataTable(list);
    }

    /**
     * 导出日计划与方案关系列表
     */
    @PreAuthorize("@ss.hasPermi('system:scheme:export')")
    @Log(title = "日计划与方案关系", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcPlanScheme utcPlanScheme)
    {
        List<UtcPlanScheme> list = utcPlanSchemeService.selectUtcPlanSchemeList(utcPlanScheme);
        ExcelUtil<UtcPlanScheme> util = new ExcelUtil<UtcPlanScheme>(UtcPlanScheme.class);
        util.exportExcel(response, list, "日计划与方案关系数据");
    }

    /**
     * 获取日计划与方案关系详细信息
     */
    @ApiOperation(value="获取日计划与方案关系详细信息")
    @PreAuthorize("@ss.hasPermi('system:scheme:query')")
    @GetMapping(value = "/{crossId}")
    public AjaxResult getInfo(@PathVariable("crossId") Long crossId)
    {
        return success(utcPlanSchemeService.selectUtcPlanSchemeByCrossId(crossId));
    }

    /**
     * 新增日计划与方案关系
     */
    @ApiOperation(value="新增日计划与方案关系")
    @PreAuthorize("@ss.hasPermi('system:scheme:add')")
    @Log(title = "日计划与方案关系", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcPlanScheme utcPlanScheme)
    {
        utcPlanScheme.setCreateBy(getUsername());
        utcPlanSchemeService.insertUtcPlanScheme(utcPlanScheme);
        return toAjax(Math.toIntExact(utcPlanScheme.getId()));
    }

    /**
     * 修改日计划与方案关系
     */
    @ApiOperation(value="修改日计划与方案关系")
    @PreAuthorize("@ss.hasPermi('system:scheme:edit')")
    @Log(title = "日计划与方案关系", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcPlanScheme utcPlanScheme)
    {
        utcPlanScheme.setUpdateBy(getUsername());
        return toAjax(utcPlanSchemeService.updateUtcPlanScheme(utcPlanScheme));
    }

    /**
     * 通过planId和schemeId删除数据
     */
    @ApiOperation(value="通过planId和schemeId删除数据")
    @PreAuthorize("@ss.hasPermi('system:scheme:remove')")
    @DeleteMapping
    public AjaxResult deleteByPlanIdAndSchemeId(@RequestBody UtcPlanScheme utcPlanScheme){
        // 根据schemeId和planId删除
//        Long planId = utcPlanScheme.getPlanId();
//        Long schemeId = utcPlanScheme.getSchemeId();
//        String startTime = utcPlanScheme.getStartTime();
//        return toAjax(utcPlanSchemeService.deleteByPlanIdAndSchemeIdAndTime(planId, schemeId, startTime));
        // 改为根据id删除
        return toAjax(utcPlanSchemeService.deleteUtcPlanSchemeById(utcPlanScheme.getId()));
    }

    /**
     * 删除日计划与方案关系
     */
    @ApiOperation(value="删除日计划与方案关系")
    @PreAuthorize("@ss.hasPermi('system:scheme:remove')")
    @Log(title = "日计划与方案关系", businessType = BusinessType.DELETE)
	@DeleteMapping("/{crossIds}")
    public AjaxResult remove(@PathVariable Long[] crossIds)
    {
        return toAjax(utcPlanSchemeService.deleteUtcPlanSchemeByCrossIds(crossIds));
    }
}
