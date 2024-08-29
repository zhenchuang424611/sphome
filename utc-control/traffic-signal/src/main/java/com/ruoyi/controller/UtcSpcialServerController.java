package com.ruoyi.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.domain.SpecialServerInfo;
import com.ruoyi.domain.SpecialServerInfoDto;
import com.ruoyi.service.ISpecialServerInfoService;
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
import com.ruoyi.domain.UtcSpcialServer;
import com.ruoyi.service.IUtcSpcialServerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 特勤管理Controller
 *
 * @author ruoyi
 * @date 2024-07-23
 */
@Api(tags = "特勤管理")
@RestController
@RequestMapping("/system/server")
public class UtcSpcialServerController extends BaseController
{
    @Autowired
    private IUtcSpcialServerService utcSpcialServerService;

    @Autowired
    private ISpecialServerInfoService specialServerInfoService;

    /**
     * 查询特勤管理列表
     */
    @ApiOperation(value="查询特勤管理列表")
    @PreAuthorize("@ss.hasPermi('system:server:list')")
    @GetMapping("/list")
    public TableDataInfo list(UtcSpcialServer utcSpcialServer)
    {
        startPage();
        List<UtcSpcialServer> list = utcSpcialServerService.selectUtcSpcialServerList(utcSpcialServer);
        return getDataTable(list);
    }

    /**
     * 导出特勤管理列表
     */
    @PreAuthorize("@ss.hasPermi('system:server:export')")
    @Log(title = "特勤管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcSpcialServer utcSpcialServer)
    {
        List<UtcSpcialServer> list = utcSpcialServerService.selectUtcSpcialServerList(utcSpcialServer);
        ExcelUtil<UtcSpcialServer> util = new ExcelUtil<UtcSpcialServer>(UtcSpcialServer.class);
        util.exportExcel(response, list, "特勤管理数据");
    }

    /**
     * 获取特勤管理详细信息
     */
    @ApiOperation(value="获取特勤管理详细信息")
    @PreAuthorize("@ss.hasPermi('system:server:query')")
    @GetMapping(value = "/{serverId}")
    public AjaxResult getInfo(@PathVariable("serverId") Long serverId)
    {
        return success(utcSpcialServerService.selectUtcSpcialServerByServerId(serverId));
    }

    /**
     * 获取所有特勤管理数据
     */
    @ApiOperation(value="获取所有特勤管理数据")
    @PreAuthorize("@ss.hasPermi('system:server:list')")
    @GetMapping
    public AjaxResult getAll(UtcSpcialServer utcSpcialServer){
        List<UtcSpcialServer> specialServerList = utcSpcialServerService.selectUtcSpcialServerList(utcSpcialServer);
        List<SpecialServerInfoDto> result = new ArrayList<>();

        for (UtcSpcialServer utcSpcialServer1 : specialServerList) {
            List<SpecialServerInfo> infoList = specialServerInfoService.selectSpecialServerInfoByServerId(utcSpcialServer1.getServerId());
            SpecialServerInfoDto dto = new SpecialServerInfoDto();
            dto.setServerId(utcSpcialServer1.getServerId());
            dto.setServerName(utcSpcialServer1.getServerName());
            dto.setCreateBy(utcSpcialServer1.getCreateBy());
            dto.setCreateTime(utcSpcialServer1.getCreateTime());
            dto.setUpdateBy(utcSpcialServer1.getUpdateBy());
            dto.setUpdateTime(utcSpcialServer1.getUpdateTime());
            dto.setList(infoList);
            result.add(dto);
        }
        return success(result);
    }

    /**
     * 新增特勤管理
     */
    @ApiOperation(value="新增特勤管理")
    @PreAuthorize("@ss.hasPermi('system:server:add')")
    @Log(title = "特勤管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcSpcialServer utcSpcialServer)
    {
        utcSpcialServer.setCreateBy(getUsername());
        utcSpcialServerService.insertUtcSpcialServer(utcSpcialServer);
        return toAjax(Math.toIntExact(utcSpcialServer.getServerId()));
    }

    /**
     * 修改特勤管理
     */
    @ApiOperation(value="修改特勤管理")
    @PreAuthorize("@ss.hasPermi('system:server:edit')")
    @Log(title = "特勤管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcSpcialServer utcSpcialServer)
    {
        utcSpcialServer.setUpdateBy(getUsername());
        return toAjax(utcSpcialServerService.updateUtcSpcialServer(utcSpcialServer));
    }

    /**
     * 删除特勤管理
     */
    @ApiOperation(value="删除特勤管理")
    @PreAuthorize("@ss.hasPermi('system:server:remove')")
    @Log(title = "特勤管理", businessType = BusinessType.DELETE)
    @DeleteMapping()
    public AjaxResult deleteByServerId(@RequestBody UtcSpcialServer utcSpcialServer){
        Long serverId = utcSpcialServer.getServerId();
        utcSpcialServerService.deleteUtcSpcialServerByServerId(serverId);
        specialServerInfoService.deleteSpecialServerInfoByServerId(serverId);
        return toAjax(1);
    }

    /**
     * 删除特勤管理
     */
    @ApiOperation(value="删除特勤管理")
    @PreAuthorize("@ss.hasPermi('system:server:remove')")
    @Log(title = "特勤管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{serverIds}")
    public AjaxResult remove(@PathVariable Long[] serverIds)
    {
        return toAjax(utcSpcialServerService.deleteUtcSpcialServerByServerIds(serverIds));
    }
}
