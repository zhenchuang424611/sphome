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
import com.ruoyi.domain.EmsTsControlerTypes;
import com.ruoyi.service.IEmsTsControlerTypesService;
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
@Api("信号机类型编码接口")
@RestController
@RequestMapping("/system/emsTypes")
public class EmsTsControlerTypesController extends BaseController
{
    @Autowired
    private IEmsTsControlerTypesService emsTsControlerTypesService;

    /**
     * 查询【请填写功能名称】列表
     */
    @ApiOperation(value="查询信号机类型编码列表")
    @PreAuthorize("@ss.hasPermi('system:types:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsTsControlerTypes emsTsControlerTypes)
    {
        startPage();
        List<EmsTsControlerTypes> list = emsTsControlerTypesService.selectEmsTsControlerTypesList(emsTsControlerTypes);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:types:export')")
    @Log(title = "信号机类型编码", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsTsControlerTypes emsTsControlerTypes)
    {
        List<EmsTsControlerTypes> list = emsTsControlerTypesService.selectEmsTsControlerTypesList(emsTsControlerTypes);
        ExcelUtil<EmsTsControlerTypes> util = new ExcelUtil<EmsTsControlerTypes>(EmsTsControlerTypes.class);
        util.exportExcel(response, list, "信号机类型编码数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @ApiOperation(value="获取信号机类型编码详细信息")
    @PreAuthorize("@ss.hasPermi('system:types:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(emsTsControlerTypesService.selectEmsTsControlerTypesByID(ID));
    }

    /**
     * 新增【请填写功能名称】
     */
    @ApiOperation(value="新增信号机类型编码")
    @PreAuthorize("@ss.hasPermi('system:types:add')")
    @Log(title = "信号机类型编码", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsTsControlerTypes emsTsControlerTypes)
    {
        emsTsControlerTypes.setCreateBy(getUsername());
        return toAjax(emsTsControlerTypesService.insertEmsTsControlerTypes(emsTsControlerTypes));
    }

    /**
     * 修改【请填写功能名称】
     */
    @ApiOperation(value="修改信号机类型编码")
    @PreAuthorize("@ss.hasPermi('system:types:edit')")
    @Log(title = "信号机类型编码", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsTsControlerTypes emsTsControlerTypes)
    {
        emsTsControlerTypes.setUpdateBy(getUsername());
        return toAjax(emsTsControlerTypesService.updateEmsTsControlerTypes(emsTsControlerTypes));
    }

    /**
     * 根据id删除信号机类型编码
     */
    @ApiOperation(value = "根据id删除信号机类型编码信息")
    @PreAuthorize("@ss.hasPermi('system:types:remove')")
    @Log(title = "信号机类型编码", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody EmsTsControlerTypes emsTsControlerTypes){
        Long id = emsTsControlerTypes.getId();
        return toAjax(emsTsControlerTypesService.deleteEmsTsControlerTypesByID(id));
    }

    /**
     * 删除【请填写功能名称】
     */
    @ApiOperation(value="删除信号机类型编码")
    @PreAuthorize("@ss.hasPermi('system:types:remove')")
    @Log(title = "信号机类型编码", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(emsTsControlerTypesService.deleteEmsTsControlerTypesByIDs(IDs));
    }
}
