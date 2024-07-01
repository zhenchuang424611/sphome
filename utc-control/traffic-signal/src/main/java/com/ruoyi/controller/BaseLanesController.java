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
import com.ruoyi.domain.BaseLanes;
import com.ruoyi.service.IBaseLanesService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 车道Controller
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Api(tags = "车道接口")
@RestController
@RequestMapping("/system/lanes")
public class BaseLanesController extends BaseController
{
    @Autowired
    private IBaseLanesService baseLanesService;

    /**
     * 查询车道列表
     */
    @ApiOperation(value="查询车道列表")
    @PreAuthorize("@ss.hasPermi('system:lanes:list')")
    @GetMapping("/list")
    public TableDataInfo list(BaseLanes baseLanes)
    {
        startPage();
        List<BaseLanes> list = baseLanesService.selectBaseLanesList(baseLanes);
        return getDataTable(list);
    }

    /**
     * 导出车道列表
     */
    @PreAuthorize("@ss.hasPermi('system:lanes:export')")
    @Log(title = "车道", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BaseLanes baseLanes)
    {
        List<BaseLanes> list = baseLanesService.selectBaseLanesList(baseLanes);
        ExcelUtil<BaseLanes> util = new ExcelUtil<BaseLanes>(BaseLanes.class);
        util.exportExcel(response, list, "车道数据");
    }

    /**
     * 获取车道详细信息
     */
    @ApiOperation(value="获取车道详细信息")
    @PreAuthorize("@ss.hasPermi('system:lanes:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(baseLanesService.selectBaseLanesByID(ID));
    }

    /**
     * 新增车道
     */
    @ApiOperation(value="新增车道")
    @PreAuthorize("@ss.hasPermi('system:lanes:add')")
    @Log(title = "车道", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BaseLanes baseLanes)
    {
        baseLanes.setCreateBy(getUsername());
        return toAjax(baseLanesService.insertBaseLanes(baseLanes));
    }

    /**
     * 修改车道
     */
    @ApiOperation(value="修改车道")
    @PreAuthorize("@ss.hasPermi('system:lanes:edit')")
    @Log(title = "车道", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BaseLanes baseLanes)
    {
        baseLanes.setUpdateBy(getUsername());
        return toAjax(baseLanesService.updateBaseLanes(baseLanes));
    }

    /**
     * 根据车道id删除车道
     */
    @ApiOperation(value = "根据车道id删除车道")
    @PreAuthorize("@ss.hasPermi('system:lanes:remove')")
    @Log(title = "车道", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody BaseLanes baseLanes){
        Long id = baseLanes.getId();
        return toAjax(baseLanesService.deleteBaseLanesByID(id));
    }

    /**
     * 删除车道
     */
    @ApiOperation(value="删除车道")
    @PreAuthorize("@ss.hasPermi('system:lanes:remove')")
    @Log(title = "车道", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(baseLanesService.deleteBaseLanesByIDs(IDs));
    }

    /**
     * 根据分支id获取车道数据
     */
    @ApiOperation(value="根据分支id获取车道数据")
    @PreAuthorize("@ss.hasPermi('system:lanes:list')")
    @GetMapping("/branch/{branchId}")
    public AjaxResult getLanesByBranchId(@PathVariable Long branchId){
        List<BaseLanes> list = baseLanesService.getLanesByBranchId(branchId);
        return success(list);
    }
}
