package com.ruoyi.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.core.domain.TreeSelect;
import com.ruoyi.common.core.domain.entity.SysArea;
import com.ruoyi.domain.BaseCrosses;
import com.ruoyi.domain.EmsInfo;
import com.ruoyi.domain.EmsTsControlerTypes;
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
import com.ruoyi.domain.EmsTsControlers;
import com.ruoyi.service.IEmsTsControlersService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 信号机信息Controller
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Api(tags = "信号机信息接口")
@RestController
@RequestMapping("/system/controlers")
public class EmsTsControlersController extends BaseController
{
    @Autowired
    private IEmsTsControlersService emsTsControlersService;

    @Autowired
    private IBaseCrossesService baseCrossesService;

    @Autowired
    private ISysAreaService sysAreaService;

    /**
     * 查询信号机信息列表
     */
    @ApiOperation(value="查询信号机信息列表")
    @PreAuthorize("@ss.hasPermi('system:controlers:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsTsControlers emsTsControlers)
    {
        startPage();
        // 获取本部门信号机思路：获取当前用户部门id，获取本部门管辖路口，获取相应路口下的信号机
        System.out.println(emsTsControlers);
        Long deptId = getAreaId();
        List<EmsTsControlers> list = emsTsControlersService.selectEmsTsControlersList(emsTsControlers);
        return getDataTable(list);
    }

    /**
     * 获取部门-信号机树信息
     */
    @ApiOperation(value="构建部门-信号机树结构")
    @PreAuthorize("@ss.hasPermi('system:controlers:list')")
    @GetMapping("/treeData")
    public AjaxResult tsTree(EmsTsControlers emsTsControlers, SysArea sysArea) {
        List<TreeSelect> areaTree = sysAreaService.selectAreaTreeList(sysArea);
        return success(emsTsControlersService.selectEmsTsControllerTreeList(emsTsControlers, areaTree));
    }

    /**
     * 导出信号机信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:controlers:export')")
    @Log(title = "信号机信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsTsControlers emsTsControlers)
    {
        List<EmsTsControlers> list = emsTsControlersService.selectEmsTsControlersList(emsTsControlers);
        ExcelUtil<EmsTsControlers> util = new ExcelUtil<EmsTsControlers>(EmsTsControlers.class);
        util.exportExcel(response, list, "信号机信息数据");
    }

    /**
     * 获取信号机信息详细信息
     */
    @ApiOperation(value="获取信号机信息详细信息")
    @PreAuthorize("@ss.hasPermi('system:controlers:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(emsTsControlersService.selectEmsTsControlersByID(ID));
    }

    /** 单独获取录入人和施工单位信息 */
    @ApiOperation(value = "单独获取录入人和施工单位信息")
    @PreAuthorize("@ss.hasPermi('system:controlers:query')")
    @GetMapping("/enterByAndConstructUnit")
    public AjaxResult getEnterByAndConstructUnit(EmsTsControlers emsTsControlers)
    {
        return success(emsTsControlersService.getEnterByAndConstructUnit(emsTsControlers));
    }

    /**
     * 新增信号机信息
     */
    @ApiOperation(value="新增信号机信息")
    @PreAuthorize("@ss.hasPermi('system:controlers:add')")
    @Log(title = "信号机信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsTsControlers emsTsControlers)
    {
        String ip = emsTsControlers.getSignalIp();
        if (!ip.matches("^([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])$")) {
            // ip地址不符合ipv4格式
            return AjaxResult.error("IP地址不符合IPv4格式！");
        }
        emsTsControlers.setCreateBy(getUsername());
        emsTsControlersService.insertEmsTsControlers(emsTsControlers);
        Long id = emsTsControlers.getId();
        return toAjax(Math.toIntExact(id));
    }

    /**
     * 修改信号机信息
     */
    @ApiOperation(value="修改信号机信息")
    @PreAuthorize("@ss.hasPermi('system:controlers:edit')")
    @Log(title = "信号机信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsTsControlers emsTsControlers)
    {
        String ip = emsTsControlers.getSignalIp();
        if (!ip.matches("^([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])$")) {
            // ip地址不符合ipv4格式
            return AjaxResult.error("IP地址不符合IPv4格式！");
        }
        emsTsControlers.setUpdateBy(getUsername());
        return toAjax(emsTsControlersService.updateEmsTsControlers(emsTsControlers));
    }

    /**
     * 根据信号机ip获取信号机，再修改信号机状态
     */
    @ApiOperation(value="根据信号机ip获取信号机，再修改信号机状态")
    @PreAuthorize("@ss.hasPermi('system:controlers:edit')")
    @Log(title = "信号机信息", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatusByIp")
    public AjaxResult updateStatusBySignalIp(@RequestBody EmsTsControlers emsTsControlers) {
        String ip = emsTsControlers.getSignalIp();
        if (!ip.matches("^([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])$")) {
            // ip地址不符合ipv4格式
            return AjaxResult.error("IP地址不符合IPv4格式！");
        }
        EmsTsControlers controlers = emsTsControlersService.selectEmsTsControlersByIp(ip);
        if (emsTsControlers.getEmsStatus() == null) {
            return AjaxResult.error("传入状态值无效！");
        }
        controlers.setEmsStatus(emsTsControlers.getEmsStatus());
        return success(emsTsControlersService.updateEmsTsControlers(controlers));
    }

    /**
     * 根据id删除信号机信息
     */
    @ApiOperation(value="根据id删除信号机信息")
    @PreAuthorize("@ss.hasPermi('system:controlers:remove')")
    @Log(title = "信号机信息", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody EmsTsControlers emsTsControlers){
        Long id = emsTsControlers.getId();
        BaseCrosses cross = baseCrossesService.selectCrossIdBySignalIp(emsTsControlers.getSignalIp());
        baseCrossesService.deleteTsControlerId(cross);
        return toAjax(emsTsControlersService.deleteEmsTsControlersByID(id));
    }

    /**
     * 删除信号机信息
     */
    @ApiOperation(value="删除信号机信息")
    @PreAuthorize("@ss.hasPermi('system:controlers:remove')")
    @Log(title = "信号机信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(emsTsControlersService.deleteEmsTsControlersByIDs(IDs));
    }
}
