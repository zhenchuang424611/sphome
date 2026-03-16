package com.ruoyi.userone.controller;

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
import com.ruoyi.userone.domain.SysUsersONe;
import com.ruoyi.userone.service.ISysUsersONeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 用户管理Controller
 * 
 * @author ruoyi
 * @date 2025-06-27
 */
@Api("用户管理")
@RestController
@RequestMapping("/userone/newusers")
public class SysUsersONeController extends BaseController
{
    @Autowired
    private ISysUsersONeService sysUsersONeService;

    /**
     * 查询用户管理列表
     */
    @ApiOperation(value="查询用户管理列表")
    @PreAuthorize("@ss.hasPermi('userone:newusers:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysUsersONe sysUsersONe)
    {
        startPage();
        List<SysUsersONe> list = sysUsersONeService.selectSysUsersONeList(sysUsersONe);
        return getDataTable(list);
    }

    /**
     * 导出用户管理列表
     */
    @PreAuthorize("@ss.hasPermi('userone:newusers:export')")
    @Log(title = "用户管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysUsersONe sysUsersONe)
    {
        List<SysUsersONe> list = sysUsersONeService.selectSysUsersONeList(sysUsersONe);
        ExcelUtil<SysUsersONe> util = new ExcelUtil<SysUsersONe>(SysUsersONe.class);
        util.exportExcel(response, list, "用户管理数据");
    }

    /**
     * 获取用户管理详细信息
     */
    @ApiOperation(value="获取用户管理详细信息")
    @PreAuthorize("@ss.hasPermi('userone:newusers:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(sysUsersONeService.selectSysUsersONeByID(ID));
    }

    /**
     * 新增用户管理
     */
    @ApiOperation(value="新增用户管理")
    @PreAuthorize("@ss.hasPermi('userone:newusers:add')")
    @Log(title = "用户管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysUsersONe sysUsersONe)
    {
        return toAjax(sysUsersONeService.insertSysUsersONe(sysUsersONe));
    }

    /**
     * 修改用户管理
     */
    @ApiOperation(value="修改用户管理")
    @PreAuthorize("@ss.hasPermi('userone:newusers:edit')")
    @Log(title = "用户管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysUsersONe sysUsersONe)
    {
        return toAjax(sysUsersONeService.updateSysUsersONe(sysUsersONe));
    }

    /**
     * 删除用户管理
     */
    @ApiOperation(value="删除用户管理")
    @PreAuthorize("@ss.hasPermi('userone:newusers:remove')")
    @Log(title = "用户管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(sysUsersONeService.deleteSysUsersONeByIDs(IDs));
    }
}
