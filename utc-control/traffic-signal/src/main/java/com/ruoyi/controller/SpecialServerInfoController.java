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
import com.ruoyi.domain.SpecialServerInfo;
import com.ruoyi.service.ISpecialServerInfoService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 特勤管理详细信息Controller
 *
 * @author ruoyi
 * @date 2024-07-23
 */
@Api("特勤管理详细信息")
@RestController
@RequestMapping("/system/serverInfo")
public class SpecialServerInfoController extends BaseController
{
    @Autowired
    private ISpecialServerInfoService specialServerInfoService;

    /**
     * 查询特勤管理详细信息列表
     */
    @ApiOperation(value="查询特勤管理详细信息列表")
    @PreAuthorize("@ss.hasPermi('system:info:list')")
    @GetMapping("/list")
    public TableDataInfo list(SpecialServerInfo specialServerInfo)
    {
        startPage();
        List<SpecialServerInfo> list = specialServerInfoService.selectSpecialServerInfoList(specialServerInfo);
        return getDataTable(list);
    }

    /**
     * 导出特勤管理详细信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:info:export')")
    @Log(title = "特勤管理详细信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SpecialServerInfo specialServerInfo)
    {
        List<SpecialServerInfo> list = specialServerInfoService.selectSpecialServerInfoList(specialServerInfo);
        ExcelUtil<SpecialServerInfo> util = new ExcelUtil<SpecialServerInfo>(SpecialServerInfo.class);
        util.exportExcel(response, list, "特勤管理详细信息数据");
    }

    /**
     * 获取特勤管理详细信息详细信息
     */
    @ApiOperation(value="获取特勤管理详细信息详细信息")
    @PreAuthorize("@ss.hasPermi('system:info:query')")
    @GetMapping(value = "/{serverId}")
    public AjaxResult getInfo(@PathVariable("serverId") Long serverId)
    {
        return success(specialServerInfoService.selectSpecialServerInfoByServerId(serverId));
    }

    /**
     * 新增特勤管理详细信息
     */
    @ApiOperation(value="新增特勤管理详细信息")
    @PreAuthorize("@ss.hasPermi('system:info:add')")
    @Log(title = "特勤管理详细信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SpecialServerInfo specialServerInfo)
    {
        if (specialServerInfoService.checkSpecialServerInfoExist(specialServerInfo)){
            return warn("添加的特勤管理已经存在，不允许重复添加");
        }
        specialServerInfo.setCreateBy(getUsername());
        specialServerInfoService.insertSpecialServerInfo(specialServerInfo);
        return toAjax(Math.toIntExact(specialServerInfo.getServerId()));
    }

    /**
     * 修改特勤管理详细信息
     */
    @ApiOperation(value="修改特勤管理详细信息")
    @PreAuthorize("@ss.hasPermi('system:info:edit')")
    @Log(title = "特勤管理详细信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SpecialServerInfo specialServerInfo)
    {
        specialServerInfo.setUpdateBy(getUsername());
        return toAjax(specialServerInfoService.updateSpecialServerInfo(specialServerInfo));
    }

    /**
     * 删除单个特勤管理详细信息
     */
    @ApiOperation(value="删除特勤管理详细信息")
    @PreAuthorize("@ss.hasPermi('system:info:remove')")
    @Log(title = "特勤管理详细信息", businessType = BusinessType.DELETE)
    @DeleteMapping()
    public AjaxResult deleteByServerIdAndCrossId(@RequestBody SpecialServerInfo specialServerInfo) {
        return toAjax(specialServerInfoService.deleteSpecialServerInfoByServerIdAndCrossId(specialServerInfo));
    }

    /**
     * 删除特勤管理详细信息
     */
    @ApiOperation(value="删除特勤管理详细信息")
    @PreAuthorize("@ss.hasPermi('system:info:remove')")
    @Log(title = "特勤管理详细信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{serverIds}")
    public AjaxResult remove(@PathVariable Long[] serverIds)
    {
        return toAjax(specialServerInfoService.deleteSpecialServerInfoByServerIds(serverIds));
    }
}
