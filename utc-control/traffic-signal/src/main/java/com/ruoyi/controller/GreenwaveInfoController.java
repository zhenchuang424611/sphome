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
import com.ruoyi.domain.GreenwaveInfo;
import com.ruoyi.service.IGreenwaveInfoService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 绿波线路Controller
 *
 * @author ruoyi
 * @date 2024-08-21
 */
@Api("绿波线路")
@RestController
@RequestMapping("/system/greenInfo")
public class GreenwaveInfoController extends BaseController
{
    @Autowired
    private IGreenwaveInfoService greenwaveInfoService;

    /**
     * 查询绿波线路列表
     */
    @ApiOperation(value="查询绿波线路列表")
    @PreAuthorize("@ss.hasPermi('system:greeninfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(GreenwaveInfo greenwaveInfo)
    {
        startPage();
        List<GreenwaveInfo> list = greenwaveInfoService.selectGreenwaveInfoList(greenwaveInfo);
        return getDataTable(list);
    }

    /**
     * 导出绿波线路列表
     */
    @PreAuthorize("@ss.hasPermi('system:greeninfo:export')")
    @Log(title = "绿波线路", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GreenwaveInfo greenwaveInfo)
    {
        List<GreenwaveInfo> list = greenwaveInfoService.selectGreenwaveInfoList(greenwaveInfo);
        ExcelUtil<GreenwaveInfo> util = new ExcelUtil<GreenwaveInfo>(GreenwaveInfo.class);
        util.exportExcel(response, list, "绿波线路数据");
    }

    /**
     * 获取绿波线路详细信息
     */
    @ApiOperation(value="获取绿波线路详细信息")
    @PreAuthorize("@ss.hasPermi('system:greeninfo:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(greenwaveInfoService.selectGreenwaveInfoByID(ID));
    }

    /**
     * 获取绿波所有信息
     */
    @ApiOperation(value="获取绿波所有信息")
    @PreAuthorize("@ss.hasPermi('system:greeninfo:query')")
    @GetMapping("/getAll")
    public AjaxResult getAllGreenWaveInfo() {
        List<GreenwaveInfo> list = greenwaveInfoService.selectAllGreenWave(new GreenwaveInfo());
        return success(list);
    }

    /**
     * 新增绿波线路
     */
    @ApiOperation(value="新增绿波线路")
    @PreAuthorize("@ss.hasPermi('system:greeninfo:add')")
    @Log(title = "绿波线路", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GreenwaveInfo greenwaveInfo)
    {
        greenwaveInfoService.insertGreenwaveInfo(greenwaveInfo);
        return toAjax(Math.toIntExact(greenwaveInfo.getID()));
    }

    /**
     * 修改绿波线路
     */
    @ApiOperation(value="修改绿波线路")
    @PreAuthorize("@ss.hasPermi('system:greeninfo:edit')")
    @Log(title = "绿波线路", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GreenwaveInfo greenwaveInfo)
    {
        return toAjax(greenwaveInfoService.updateGreenwaveInfo(greenwaveInfo));
    }

    /**
     * 删除绿波线路
     */
    @ApiOperation(value="删除绿波线路")
    @PreAuthorize("@ss.hasPermi('system:greeninfo:remove')")
    @Log(title = "绿波线路", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult remove(@RequestBody GreenwaveInfo greenwaveInfo){
        return toAjax(greenwaveInfoService.deleteGreenwaveInfoByID(greenwaveInfo.getID()));
    }

    /**
     * 删除绿波线路
     */
    @ApiOperation(value="删除绿波线路")
    @PreAuthorize("@ss.hasPermi('system:greeninfo:remove')")
    @Log(title = "绿波线路", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(greenwaveInfoService.deleteGreenwaveInfoByIDs(IDs));
    }
}
