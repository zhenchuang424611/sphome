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
import com.ruoyi.domain.EmsDets;
import com.ruoyi.service.IEmsDetsService;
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
@Api("检测器接口")
@RestController
@RequestMapping("/system/dets")
public class EmsDetsController extends BaseController
{
    @Autowired
    private IEmsDetsService emsDetsService;

    /**
     * 查询【请填写功能名称】列表
     */
    @ApiOperation(value="查询检测器列表")
    @PreAuthorize("@ss.hasPermi('system:dets:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsDets emsDets)
    {
        startPage();
        List<EmsDets> list = emsDetsService.selectEmsDetsList(emsDets);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:dets:export')")
    @Log(title = "检测器", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsDets emsDets)
    {
        List<EmsDets> list = emsDetsService.selectEmsDetsList(emsDets);
        ExcelUtil<EmsDets> util = new ExcelUtil<EmsDets>(EmsDets.class);
        util.exportExcel(response, list, "检测器数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @ApiOperation(value="获取检测器详细信息")
    @PreAuthorize("@ss.hasPermi('system:dets:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(emsDetsService.selectEmsDetsByID(ID));
    }

    /**
     * 新增【请填写功能名称】
     */
    @ApiOperation(value="新增检测器")
    @PreAuthorize("@ss.hasPermi('system:dets:add')")
    @Log(title = "检测器", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsDets emsDets)
    {
        emsDets.setCreateBy(getUsername());
        return toAjax(emsDetsService.insertEmsDets(emsDets));
    }

    /**
     * 修改【请填写功能名称】
     */
    @ApiOperation(value="修改检测器")
    @PreAuthorize("@ss.hasPermi('system:dets:edit')")
    @Log(title = "检测器", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsDets emsDets)
    {
        emsDets.setUpdateBy(getUsername());
        return toAjax(emsDetsService.updateEmsDets(emsDets));
    }

    /**
     * 根据id删除检测器
     */
    @ApiOperation(value = "根据id删除检测器")
    @PreAuthorize("@ss.hasPermi('system:dets:remove')")
    @Log(title = "检测器", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody EmsDets emsDets){
        Long id = emsDets.getId();
        return toAjax(emsDetsService.deleteEmsDetsByID(id));
    }

    /**
     * 删除【请填写功能名称】
     */
    @ApiOperation(value="删除检测器")
    @PreAuthorize("@ss.hasPermi('system:dets:remove')")
    @Log(title = "检测器", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(emsDetsService.deleteEmsDetsByIDs(IDs));
    }
}
