package com.ruoyi.system.controller;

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
import com.ruoyi.system.domain.BizEmil;
import com.ruoyi.system.service.IBizEmilService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 测试2Controller
 * 
 * @author ruoyi
 * @date 2025-06-27
 */
@Api("测试2")
@RestController
@RequestMapping("/system/emil")
public class BizEmilController extends BaseController
{
    @Autowired
    private IBizEmilService bizEmilService;

    /**
     * 查询测试2列表
     */
    @ApiOperation(value="查询测试2列表")
    @PreAuthorize("@ss.hasPermi('system:emil:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizEmil bizEmil)
    {
        startPage();
        List<BizEmil> list = bizEmilService.selectBizEmilList(bizEmil);
        return getDataTable(list);
    }

    /**
     * 导出测试2列表
     */
    @PreAuthorize("@ss.hasPermi('system:emil:export')")
    @Log(title = "测试2", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizEmil bizEmil)
    {
        List<BizEmil> list = bizEmilService.selectBizEmilList(bizEmil);
        ExcelUtil<BizEmil> util = new ExcelUtil<BizEmil>(BizEmil.class);
        util.exportExcel(response, list, "测试2数据");
    }

    /**
     * 获取测试2详细信息
     */
    @ApiOperation(value="获取测试2详细信息")
    @PreAuthorize("@ss.hasPermi('system:emil:query')")
    @GetMapping(value = "/{bookId}")
    public AjaxResult getInfo(@PathVariable("bookId") Long bookId)
    {
        return success(bizEmilService.selectBizEmilByBookId(bookId));
    }

    /**
     * 新增测试2
     */
    @ApiOperation(value="新增测试2")
    @PreAuthorize("@ss.hasPermi('system:emil:add')")
    @Log(title = "测试2", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizEmil bizEmil)
    {
        return toAjax(bizEmilService.insertBizEmil(bizEmil));
    }

    /**
     * 修改测试2
     */
    @ApiOperation(value="修改测试2")
    @PreAuthorize("@ss.hasPermi('system:emil:edit')")
    @Log(title = "测试2", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizEmil bizEmil)
    {
        return toAjax(bizEmilService.updateBizEmil(bizEmil));
    }

    /**
     * 删除测试2
     */
    @ApiOperation(value="删除测试2")
    @PreAuthorize("@ss.hasPermi('system:emil:remove')")
    @Log(title = "测试2", businessType = BusinessType.DELETE)
	@DeleteMapping("/{bookIds}")
    public AjaxResult remove(@PathVariable Long[] bookIds)
    {
        return toAjax(bizEmilService.deleteBizEmilByBookIds(bookIds));
    }
}
