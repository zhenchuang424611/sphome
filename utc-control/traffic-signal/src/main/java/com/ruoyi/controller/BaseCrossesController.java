package com.ruoyi.controller;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.core.domain.TreeSelect;
import com.ruoyi.common.core.domain.entity.SysArea;
import com.ruoyi.domain.BaseCrosses;
import com.ruoyi.domain.BaseCrossesDto;
import com.ruoyi.service.IBaseCrossesService;
import com.ruoyi.system.service.ISysAreaService;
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
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 路口信息Controller
 *
 * @author ruoyi
 * @date 2024-05-14
 */
@Api(tags ="路口信息")
@RestController
@RequestMapping("/system/crosses")
public class BaseCrossesController extends BaseController
{
    @Autowired
    private IBaseCrossesService baseCrossesService;

    @Autowired
    private ISysAreaService sysDeptService;

    /**
     * 查询路口信息列表
     */
    @ApiOperation(value="查询路口信息列表")
    @PreAuthorize("@ss.hasPermi('system:crosses:list')")
    @GetMapping("/list")
    public AjaxResult list(BaseCrosses baseCrosses)
    {
        List<BaseCrosses> list = baseCrossesService.selectBaseCrossesList(baseCrosses);
        return success(list);
    }

    /**
     * 按照表单格式获取路口信息
     */
    @ApiOperation(value="按照表单格式获取路口信息")
    @PreAuthorize("@ss.hasPermi('system:crosses:list')")
    @GetMapping("/listForm")
    public TableDataInfo listForm(BaseCrosses baseCrosses){
        startPage();
        List<BaseCrosses> list = baseCrossesService.selectBaseCrossesFormList(baseCrosses);
        return getDataTable(list);
    }

    /**
     * 导出路口信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:crosses:export')")
    @Log(title = "路口信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BaseCrosses baseCrosses)
    {
        List<BaseCrosses> list = baseCrossesService.selectBaseCrossesList(baseCrosses);
        ExcelUtil<BaseCrosses> util = new ExcelUtil<BaseCrosses>(BaseCrosses.class);
        util.exportExcel(response, list, "路口信息数据");
    }

    /**
     * 获取路口信息详细信息
     */
    @ApiOperation(value="获取路口信息详细信息")
    @PreAuthorize("@ss.hasPermi('system:crosses:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(baseCrossesService.selectBaseCrossesByID(ID));
    }

    /** 根据路口名获取路口信息 */
    @ApiOperation(value = "根据路口名获取路口信息")
    @PreAuthorize("@ss.hasPermi('system:crosses:query')")
    @GetMapping("/crossName/{crossName}")
    public AjaxResult getInfoByCrossName(@PathVariable("crossName") String crossName){
        if (crossName != null) {
            return success(baseCrossesService.selectBaseCrossesByCrossName(crossName));
        }
        return error("illegal crossName");
    }

    /**
     * 根据路口id获取所有关联的详细信息：路口、分支、车道、灯组
     */
    @ApiOperation(value = "根据路口id获取所有关联的详细信息：路口、分支、车道、灯组")
    @PreAuthorize("@ss.hasPermi('system:crosses:query')")
    @GetMapping("/crossDetail/{crossId}")
    public AjaxResult getCrossDetailByCrossId(@PathVariable("crossId") Long crossId){
        BaseCrossesDto crossDto = baseCrossesService.selectBaseCrossDtoById(crossId);
        if (crossDto == null) {
            return error("请求失败");
        }
        return success(crossDto);
    }

    /**
     * 根据信号机IP查询路口ID
     */
    @ApiOperation(value="根据信号机IP查询路口ID")
    @PreAuthorize("@ss.hasPermi('system:crosses:query')")
    @GetMapping("/signalIp/{signalIp}")
    public AjaxResult getCrossIdBySignalIp(@PathVariable("signalIp") String signalIp) {
        BaseCrosses cross = baseCrossesService.selectCrossIdBySignalIp(signalIp);
        return success(cross.getId());
    }

    /**
     * 新增路口信息
     */
    @ApiOperation(value="新增路口信息")
    @PreAuthorize("@ss.hasPermi('system:crosses:add')")
    @Log(title = "路口信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BaseCrosses baseCrosses)
    {
        baseCrosses.setCreateBy(getUsername());
        baseCrossesService.insertBaseCrosses(baseCrosses);
        return toAjax(Math.toIntExact(baseCrosses.getId()));
    }

    /**
     * 修改路口信息
     */
    @ApiOperation(value="修改路口信息")
    @PreAuthorize("@ss.hasPermi('system:crosses:edit')")
    @Log(title = "路口信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BaseCrosses baseCrosses)
    {
        baseCrosses.setUpdateBy(getUsername());
        return toAjax(baseCrossesService.updateBaseCrosses(baseCrosses));
    }

    /**
     * 根据路口id删除路口信息
     */
    @ApiOperation(value = "根据路口id删除路口信息")
    @PreAuthorize("@ss.hasPermi('system:crosses:remove')")
    @Log(title = "根据路口id删除路口信息", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody BaseCrosses baseCrosses){
        Long id = baseCrosses.getId();
        return toAjax(baseCrossesService.deleteBaseCrossesByID(id));
    }

    /**
     * 删除路口信息
     */
    @ApiOperation(value="删除路口信息")
    @PreAuthorize("@ss.hasPermi('system:crosses:remove')")
    @Log(title = "路口信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(baseCrossesService.deleteBaseCrossesByIDs(IDs));
    }

    /**
     * 获取路口树信息
     */
    @ApiOperation(value = "获取路口-部门信息，构建前端所需树结构")
    @PreAuthorize("@ss.hasPermi('system:crosses:list')")
    @GetMapping("/crossTree")
    public AjaxResult crossTree(BaseCrosses baseCrosses, SysArea sysArea){
        List<TreeSelect> deptsTree = sysDeptService.selectAreaTreeList(sysArea);
        return success(baseCrossesService.selectBaseCrossTreeList(baseCrosses, deptsTree));
    }


}
