package com.ruoyi.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.service.IItcStagePhaseService;
import com.ruoyi.service.IUtcStageSchemeService;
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
import com.ruoyi.domain.UtcStage;
import com.ruoyi.service.IUtcStageService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 阶段信息Controller
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Api(tags = "阶段参数接口")
@RestController
@RequestMapping("/system/stage")
public class UtcStageController extends BaseController
{
    @Autowired
    private IUtcStageService utcStageService;

    @Autowired
    private IUtcStageSchemeService utcStageSchemeService;

    @Autowired
    private IItcStagePhaseService itcStagePhaseService;

    /**
     * 查询阶段信息列表
     */
    @ApiOperation(value="查询阶段参数接口列表")
    @PreAuthorize("@ss.hasPermi('system:stage:list')")
    @GetMapping("/list")
    public TableDataInfo list(UtcStage utcStage)
    {
        startPage();
        List<UtcStage> list = utcStageService.selectUtcStageList(utcStage);
        return getDataTable(list);
    }

    /**
     * 导出阶段信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:stage:export')")
    @Log(title = "阶段参数接口", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcStage utcStage)
    {
        List<UtcStage> list = utcStageService.selectUtcStageList(utcStage);
        ExcelUtil<UtcStage> util = new ExcelUtil<UtcStage>(UtcStage.class);
        util.exportExcel(response, list, "阶段参数接口数据");
    }

    /**
     * 获取阶段信息详细信息
     */
    @ApiOperation(value="获取阶段参数接口详细信息")
    @PreAuthorize("@ss.hasPermi('system:stage:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(utcStageService.selectUtcStageByID(ID));
    }

    /**
     * 根据路口id获取所有的阶段信息
     */
    @ApiOperation(value="根据路口id获取所有的阶段信息")
    @PreAuthorize("@ss.hasPermi('system:stage:query')")
    @GetMapping("/cross")
    public AjaxResult getByCrossId(Long crossId){
        return success(utcStageService.selectUtcStagesByCrossId(crossId));
    }

    /**
     * 新增阶段信息
     */
    @ApiOperation(value="新增阶段参数接口")
    @PreAuthorize("@ss.hasPermi('system:stage:add')")
    @Log(title = "阶段信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcStage utcStage)
    {
        utcStage.setCreateBy(getUsername());
        int result = utcStageService.insertUtcStage(utcStage);
        if (result == -1) {
            return error("阶段未配置路口，或阶段数量过多，不允许添加");
        }
        return toAjax(Math.toIntExact(utcStage.getId()));
    }

    /**
     * 修改阶段信息
     */
    @ApiOperation(value="修改阶段参数接口")
    @PreAuthorize("@ss.hasPermi('system:stage:edit')")
    @Log(title = "阶段信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcStage utcStage)
    {
        utcStage.setUpdateBy(getUsername());
        return toAjax(utcStageService.updateUtcStage(utcStage));
    }

    /**
     * 根据指定的阶段id删除阶段信息
     */
    @ApiOperation(value = "根据指定的阶段id删除阶段信息")
    @PreAuthorize("@ss.hasPermi('system:stage:remove')")
    @Log(title = "根据指定的阶段id删除阶段信息", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody UtcStage utcStage){
        Long id = utcStage.getId();
        if (utcStageSchemeService.checkSchemeExistStage(id)) {
            return AjaxResult.warn("该阶段已被方案使用，无法删除");
        }
        itcStagePhaseService.deleteItcStagePhaseByStageId(id);
        return toAjax(utcStageService.deleteUtcStageByID(id));
    }

    /**
     * 删除阶段信息
     */
    @ApiOperation(value="删除阶段参数接口")
    @PreAuthorize("@ss.hasPermi('system:stage:remove')")
    @Log(title = "阶段信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(utcStageService.deleteUtcStageByIDs(IDs));
    }
}
