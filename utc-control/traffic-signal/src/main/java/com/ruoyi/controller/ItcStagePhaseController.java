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
import com.ruoyi.domain.ItcStagePhase;
import com.ruoyi.service.IItcStagePhaseService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 【请填写功能名称】Controller
 *
 * @author ruoyi
 * @date 2024-05-15
 */
@Api("【请填写功能名称】")
@RestController
@RequestMapping("/system/stagePhase")
public class ItcStagePhaseController extends BaseController
{
    @Autowired
    private IItcStagePhaseService itcStagePhaseService;

    /**
     * 查询【请填写功能名称】列表
     */
    @ApiOperation(value="查询【请填写功能名称】列表")
    @PreAuthorize("@ss.hasPermi('system:phase:list')")
    @GetMapping("/list")
    public TableDataInfo list(ItcStagePhase itcStagePhase)
    {
        startPage();
        List<ItcStagePhase> list = itcStagePhaseService.selectItcStagePhaseList(itcStagePhase);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:phase:export')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ItcStagePhase itcStagePhase)
    {
        List<ItcStagePhase> list = itcStagePhaseService.selectItcStagePhaseList(itcStagePhase);
        ExcelUtil<ItcStagePhase> util = new ExcelUtil<ItcStagePhase>(ItcStagePhase.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @ApiOperation(value="获取【请填写功能名称】详细信息")
    @PreAuthorize("@ss.hasPermi('system:phase:query')")
    @GetMapping(value = "/{stageId}")
    public AjaxResult getInfo(@PathVariable("stageId") Long stageId)
    {
        return success(itcStagePhaseService.selectItcStagePhaseByStageId(stageId));
    }

    /**
     * 新增【请填写功能名称】
     */
    @ApiOperation(value="新增【请填写功能名称】")
    @PreAuthorize("@ss.hasPermi('system:phase:add')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ItcStagePhase itcStagePhase)
    {
        return toAjax(itcStagePhaseService.insertItcStagePhase(itcStagePhase));
    }

    /**
     * 修改【请填写功能名称】
     */
    @ApiOperation(value="修改【请填写功能名称】")
    @PreAuthorize("@ss.hasPermi('system:phase:edit')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ItcStagePhase itcStagePhase)
    {
        return toAjax(itcStagePhaseService.updateItcStagePhase(itcStagePhase));
    }

    /**
     * 删除【请填写功能名称】
     */
    @ApiOperation(value="删除【请填写功能名称】")
    @PreAuthorize("@ss.hasPermi('system:phase:remove')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
	@DeleteMapping("/{stageIds}")
    public AjaxResult remove(@PathVariable Long[] stageIds)
    {
        return toAjax(itcStagePhaseService.deleteItcStagePhaseByStageIds(stageIds));
    }

    /**
     * 根据路口id获取相位阶段信息
     *
     * @param crossId 路口id
     */
    @ApiOperation(value = "根据路口id获取相位阶段信息")
    @PreAuthorize("@ss.hasPermi('system:phase:list')")
    @GetMapping("/cross")
    public AjaxResult getStagePhaseByCrossId(String crossId){
        return success(itcStagePhaseService.selectItcStagePhaseListByCrossId(crossId));
    }
}
