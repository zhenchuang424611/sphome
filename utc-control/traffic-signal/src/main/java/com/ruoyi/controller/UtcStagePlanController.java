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
@Api(tags = "阶段配时方案接口")
@RestController
@RequestMapping("/utcplan/plan")
public class UtcStagePlanController extends BaseController
{
    @Autowired
    private IUtcStagePlanService utcStagePlanService;

    /**
     * 查询阶段方案配时列表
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
     * 导出阶段方案配时列表
     */
    @PreAuthorize("@ss.hasPermi('system:plan:export')")
    @Log(title = "阶段方案配时", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcStagePlan utcStagePlan) {
        List<UtcStagePlan> list = utcStagePlanService.selectUtcStagePlanList(utcStagePlan);
        ExcelUtil<UtcStagePlan> util = new ExcelUtil<UtcStagePlan>(UtcStagePlan.class);
        util.exportExcel(response, list, "阶段方案配时数据");
    }

    /**
     * 获取阶段方案配时详细信息
     */
    @ApiOperation(value="获取阶段配时间方案详细信息")
    @PreAuthorize("@ss.hasPermi('system:plan:query')")
    @GetMapping(value = "/{stageplanId}")
    public AjaxResult getInfo(@PathVariable("stageplanId") Long stageplanId) {
        return success(utcStagePlanService.selectUtcStagePlanByStageplanId(stageplanId));
    }

    /**
     * 根据阶段id获取阶段配时方案详细信息
     */
    @ApiOperation(value="根据阶段id获取阶段配时方案详细信息")
    @PreAuthorize("@ss.hasPermi('system:plan:query')")
    @GetMapping("stage")
    public AjaxResult getByStageId(@RequestParam Long stageId){
        return success(utcStagePlanService.selectUtcStagePlansByStageId(stageId));
    }

    /**
     * 根据路口id，在utcPlan表获取配时方案后，基于方案的id
     * 寻找utcStagePlan表中的stagePlanId，获取所有数据
     */
    @ApiOperation(value="根据路口id，在utcPlan表获取配时方案后，基于方案的id寻找utcStagePlan表中的stagePlanId，获取所有数据")
    @PreAuthorize("@ss.hasPermi('system:plan:query')")
    @GetMapping("cross")
    public AjaxResult getByCrossId(Long crossId){
        List<UtcStagePlan> stagePlans = utcStagePlanService.selectUtcStagePlansByCrossId(crossId);
        if (stagePlans != null){
            return success(stagePlans);
        } else {
            return warn("未找到该路口的配时方案");
        }
    }

    /**
     * 新增阶段方案配时
     */
    @ApiOperation(value="新增阶段配时间方案")
    @PreAuthorize("@ss.hasPermi('system:plan:add')")
    @Log(title = "阶段方案配时", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcStagePlan utcStagePlan) {
        utcStagePlan.setCreateBy(getUsername());
        return toAjax(utcStagePlanService.insertUtcStagePlan(utcStagePlan));
    }

    /**
     * 修改阶段方案配时
     */
    @ApiOperation(value="修改阶段方案配时")
    @PreAuthorize("@ss.hasPermi('system:plan:edit')")
    @Log(title = "阶段方案配时", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcStagePlan utcStagePlan) {
        utcStagePlan.setUpdateBy(getUsername());
        return toAjax(utcStagePlanService.updateUtcStagePlan(utcStagePlan));
    }

    /**
     * 根据阶段配时方案id和阶段id删除阶段方案配时数据
     */
    @ApiOperation(value="根据阶段配时方案id和阶段id删除阶段方案配时数据")
    @PreAuthorize("@ss.hasPermi('system:plan:remove')")
    @Log(title = "阶段方案配时", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody UtcStagePlan utcStagePlan){
        Long stageplanId = utcStagePlan.getStagePlanId();
        Long stageId = utcStagePlan.getStageId();
        return toAjax(utcStagePlanService.deleteUtcStagePlanByStageplanIdAndStageId(stageplanId,stageId));
    }

    /**
     * 删除阶段方案配时
     */
    @ApiOperation(value="删除阶段方案配时")
    @PreAuthorize("@ss.hasPermi('system:plan:remove')")
    @Log(title = "阶段方案配时", businessType = BusinessType.DELETE)
	@DeleteMapping("/{stageplanIds}")
    public AjaxResult remove(@PathVariable Long[] stageplanIds) {
        return toAjax(utcStagePlanService.deleteUtcStagePlanByStageplanIds(stageplanIds));
    }
}
