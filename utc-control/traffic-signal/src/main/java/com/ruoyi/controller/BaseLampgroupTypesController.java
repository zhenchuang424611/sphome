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
import com.ruoyi.domain.BaseLampgroupTypes;
import com.ruoyi.service.IBaseLampgroupTypesService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 【请填写功能名称】Controller
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Api("灯组类型接口")
@RestController
@RequestMapping("/system/lampgroupTypes")
public class BaseLampgroupTypesController extends BaseController
{
    @Autowired
    private IBaseLampgroupTypesService baseLampgroupTypesService;

    /**
     * 查询【请填写功能名称】列表
     */
    @ApiOperation(value="查询灯组类型列表")
    @PreAuthorize("@ss.hasPermi('system:types:list')")
    @GetMapping("/list")
    public TableDataInfo list(BaseLampgroupTypes baseLampgroupTypes)
    {
        startPage();
        List<BaseLampgroupTypes> list = baseLampgroupTypesService.selectBaseLampgroupTypesList(baseLampgroupTypes);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:types:export')")
    @Log(title = "灯组类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BaseLampgroupTypes baseLampgroupTypes)
    {
        List<BaseLampgroupTypes> list = baseLampgroupTypesService.selectBaseLampgroupTypesList(baseLampgroupTypes);
        ExcelUtil<BaseLampgroupTypes> util = new ExcelUtil<BaseLampgroupTypes>(BaseLampgroupTypes.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @ApiOperation(value="获取灯组类型详细信息")
    @PreAuthorize("@ss.hasPermi('system:types:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(baseLampgroupTypesService.selectBaseLampgroupTypesByID(ID));
    }

    /**
     * 新增【请填写功能名称】
     */
    @ApiOperation(value="新增灯组类型")
    @PreAuthorize("@ss.hasPermi('system:types:add')")
    @Log(title = "灯组类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BaseLampgroupTypes baseLampgroupTypes)
    {
        baseLampgroupTypes.setCreateBy(getUsername());
        return toAjax(baseLampgroupTypesService.insertBaseLampgroupTypes(baseLampgroupTypes));
    }

    /**
     * 修改【请填写功能名称】
     */
    @ApiOperation(value="修改灯组类型")
    @PreAuthorize("@ss.hasPermi('system:types:edit')")
    @Log(title = "灯组类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BaseLampgroupTypes baseLampgroupTypes)
    {
        baseLampgroupTypes.setUpdateBy(getUsername());
        return toAjax(baseLampgroupTypesService.updateBaseLampgroupTypes(baseLampgroupTypes));
    }

    /**
     * 根据灯组类型id删除灯组类型
     */
    @ApiOperation(value = "根据id删除灯组类型")
    @PreAuthorize("@ss.hasPermi('system:types:remove')")
    @Log(title = "根据id删除灯组类型", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody BaseLampgroupTypes baseLampgroupTypes){
        Long id = baseLampgroupTypes.getId();
        return toAjax(baseLampgroupTypesService.deleteBaseLampgroupTypesByID(id));
    }

    /**
     * 删除【请填写功能名称】
     */
    @ApiOperation(value="删除灯组类型")
    @PreAuthorize("@ss.hasPermi('system:types:remove')")
    @Log(title = "灯组类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(baseLampgroupTypesService.deleteBaseLampgroupTypesByIDs(IDs));
    }
}
