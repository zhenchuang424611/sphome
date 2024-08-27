package com.ruoyi.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.domain.UtcStageScheme;
import com.ruoyi.service.IUtcStageSchemeService;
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
@RequestMapping("/utcscheme/scheme")
public class UtcStageSchemeController extends BaseController
{
    @Autowired
    private IUtcStageSchemeService utcStageSchemeService;

    /**
     * 查询阶段方案配时列表
     */
    @ApiOperation(value="查询阶段配时间方案列表")
    @PreAuthorize("@ss.hasPermi('system:plan:list')")
    @GetMapping("/list")
    public TableDataInfo list(UtcStageScheme utcStageScheme) {
        startPage();
        List<UtcStageScheme> list = utcStageSchemeService.selectUtcStageSchemeList(utcStageScheme);
        return getDataTable(list);
    }

    /**
     * 导出阶段方案配时列表
     */
    @PreAuthorize("@ss.hasPermi('system:plan:export')")
    @Log(title = "阶段方案配时", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcStageScheme utcStageScheme) {
        List<UtcStageScheme> list = utcStageSchemeService.selectUtcStageSchemeList(utcStageScheme);
        ExcelUtil<UtcStageScheme> util = new ExcelUtil<UtcStageScheme>(UtcStageScheme.class);
        util.exportExcel(response, list, "阶段方案配时数据");
    }

    /**
     * 获取阶段方案配时详细信息
     */
    @ApiOperation(value="获取阶段配时间方案详细信息")
    @PreAuthorize("@ss.hasPermi('system:plan:query')")
    @GetMapping()
    public AjaxResult getInfo(@PathVariable("StageSchemeId") Long stageSchemeId) {
        return success(utcStageSchemeService.selectUtcStageSchemeByStageSchemeId(stageSchemeId));
    }

    /**
     * 根据阶段id获取阶段配时方案详细信息
     */
    @ApiOperation(value="根据阶段id获取阶段配时方案详细信息")
    @PreAuthorize("@ss.hasPermi('system:plan:query')")
    @GetMapping("stage")
    public AjaxResult getByStageId(@RequestParam Long stageId){
        return success(utcStageSchemeService.selectUtcStageSchemesByStageId(stageId));
    }

    /**
     * 根据路口id，在utcPlan表获取配时方案后，基于方案的id
     * 寻找utcStageScheme表中的StageSchemeId，获取所有数据
     */
    @ApiOperation(value="根据路口id，在utcPlan表获取配时方案后，基于方案的id寻找utcStageScheme表中的StageSchemeId，获取所有数据")
    @PreAuthorize("@ss.hasPermi('system:plan:query')")
    @GetMapping("cross")
    public AjaxResult getByCrossId(Long crossId){
        List<UtcStageScheme> stageSchemes = utcStageSchemeService.selectUtcStageSchemesByCrossId(crossId);
//        if (stageSchemes != null){
//            return success(stageSchemes);
//        } else {
//            return warn("未找到该路口的配时方案");
//        }
        return success(stageSchemes);
    }

    /**
     * 新增阶段方案配时
     */
    @ApiOperation(value="新增阶段配时间方案")
    @PreAuthorize("@ss.hasPermi('system:plan:add')")
    @Log(title = "阶段方案配时", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcStageScheme utcStageScheme) {
        utcStageScheme.setCreateBy(getUsername());
        return toAjax(utcStageSchemeService.insertUtcStageScheme(utcStageScheme));
    }

    /**
     * 修改阶段方案配时
     */
    @ApiOperation(value="修改阶段方案配时")
    @PreAuthorize("@ss.hasPermi('system:plan:edit')")
    @Log(title = "阶段方案配时", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcStageScheme utcStageScheme) {
        utcStageScheme.setUpdateBy(getUsername());
        return toAjax(utcStageSchemeService.updateUtcStageScheme(utcStageScheme));
    }

    /**
     * 根据阶段配时方案id和阶段id删除阶段方案配时数据
     */
    @ApiOperation(value="根据阶段配时方案id和阶段id删除阶段方案配时数据")
    @PreAuthorize("@ss.hasPermi('system:plan:remove')")
    @Log(title = "阶段方案配时", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody UtcStageScheme utcStageScheme){
        Long stageSchemeId = utcStageScheme.getStageSchemeId();
        Long stageId = utcStageScheme.getStageId();
        return toAjax(utcStageSchemeService.deleteUtcStageSchemeByStageSchemeIdAndStageId(stageSchemeId,stageId));
    }

    /**
     * 删除阶段方案配时
     */
    @ApiOperation(value="删除阶段方案配时")
    @PreAuthorize("@ss.hasPermi('system:plan:remove')")
    @Log(title = "阶段方案配时", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] stageSchemeIds) {
        return toAjax(utcStageSchemeService.deleteUtcStageSchemeByStageSchemeIds(stageSchemeIds));
    }
}
