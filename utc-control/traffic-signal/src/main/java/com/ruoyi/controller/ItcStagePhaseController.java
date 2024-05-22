package com.ruoyi.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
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
 * 阶段相位Controller
 *
 * @author ruoyi
 * @date 2024-05-15
 */
@Api(tags = "相位阶段接口")
@RestController
@RequestMapping("/system/stagePhase")
public class ItcStagePhaseController extends BaseController
{
    @Autowired
    private IItcStagePhaseService itcStagePhaseService;

    /**
     * 查询阶段相位列表
     */
    @ApiOperation(value="获取阶段相位列表")
    @PreAuthorize("@ss.hasPermi('system:phase:list')")
    @GetMapping("/list")
    public TableDataInfo list(ItcStagePhase itcStagePhase) {
        startPage();
        List<ItcStagePhase> list = itcStagePhaseService.selectItcStagePhaseList(itcStagePhase);
        return getDataTable(list);
    }

    /**
     * 导出阶段相位列表
     */
    @PreAuthorize("@ss.hasPermi('system:phase:export')")
    @Log(title = "阶段相位导出", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ItcStagePhase itcStagePhase) {
        List<ItcStagePhase> list = itcStagePhaseService.selectItcStagePhaseList(itcStagePhase);
        ExcelUtil<ItcStagePhase> util = new ExcelUtil<ItcStagePhase>(ItcStagePhase.class);
        util.exportExcel(response, list, "阶段相位数据");
    }

    /**
     * 获取阶段相位详细信息
     */
    @ApiOperation(value="根据阶段Id获取阶段相位数据")
    @PreAuthorize("@ss.hasPermi('system:phase:query')")
    @GetMapping(value = "/{stageId}")
    public AjaxResult getInfo(@PathVariable("stageId") Long stageId) {
        return success(itcStagePhaseService.selectItcStagePhaseByStageId(stageId));
    }

    /**
     * 新增阶段相位
     */
    @ApiOperation(value="新增阶段相位")
    @PreAuthorize("@ss.hasPermi('system:phase:add')")
    @Log(title = "阶段相位", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ItcStagePhase itcStagePhase) {
        itcStagePhase.setCreateBy(getUsername());
        return toAjax(itcStagePhaseService.insertItcStagePhase(itcStagePhase));
    }

    /**
     * 修改阶段相位
     */
    @ApiOperation(value="修改阶段相位")
    @PreAuthorize("@ss.hasPermi('system:phase:edit')")
    @Log(title = "阶段相位", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ItcStagePhase itcStagePhase) {
        itcStagePhase.setUpdateBy(getUsername());
        return toAjax(itcStagePhaseService.updateItcStagePhase(itcStagePhase));
    }

    /**
     * 删除阶段相位
     */
    @ApiOperation(value="删除阶段相位")
    @PreAuthorize("@ss.hasPermi('system:phase:remove')")
    @Log(title = "阶段相位", businessType = BusinessType.DELETE)
	@DeleteMapping("/{stageIds}")
    public AjaxResult remove(@PathVariable Long[] stageIds) {
        return toAjax(itcStagePhaseService.deleteItcStagePhaseByStageIds(stageIds));
    }

    @ApiOperation(value = "根据stageId和phaseId删除数据")
    @PreAuthorize("@ss.hasPermi('system:phase:remove')")
    @DeleteMapping
    public AjaxResult removeByStageIdAndPhaseId(@RequestBody ItcStagePhase itcStagePhase){
        Long stageId = itcStagePhase.getStageId();
        Long phaseId = itcStagePhase.getPhaseId();
        return success(itcStagePhaseService.deleteItcStagePhaseByStageIdAndPhaseId(stageId,phaseId));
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
