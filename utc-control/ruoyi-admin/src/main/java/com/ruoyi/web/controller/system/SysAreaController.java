package com.ruoyi.web.controller.system;

import java.util.List;
import org.apache.commons.lang3.ArrayUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysArea;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.service.ISysAreaService;

/**
 * 区域信息
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/system/area")
public class SysAreaController extends BaseController
{
    @Autowired
    private ISysAreaService areaService;

    /**
     * 获取区域列表
     */
    @PreAuthorize("@ss.hasPermi('system:area:list')")
    @GetMapping("/list")
    public AjaxResult list(SysArea area)
    {
        List<SysArea> areas = areaService.selectAreaList(area);
        return success(areas);
    }

    /**
     * 查询区域列表（排除节点）
     */
    @PreAuthorize("@ss.hasPermi('system:area:list')")
    @GetMapping("/list/exclude/{areaId}")
    public AjaxResult excludeChild(@PathVariable(value = "areaId", required = false) Long areaId)
    {
        List<SysArea> areas = areaService.selectAreaList(new SysArea());
        areas.removeIf(d -> d.getAreaId().intValue() == areaId || ArrayUtils.contains(StringUtils.split(d.getAncestors(), ","), areaId + ""));
        return success(areas);
    }

    /**
     * 根据区域编号获取详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:area:query')")
    @GetMapping(value = "/{deptId}")
    public AjaxResult getInfo(@PathVariable Long areaId)
    {
        areaService.checkAreaDataScope(areaId);
        return success(areaService.selectAreaById(areaId));
    }

    /**
     * 新增区域
     */
    @PreAuthorize("@ss.hasPermi('system:area:add')")
    @Log(title = "区域管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody SysArea area)
    {
        if (!areaService.checkAreaNameUnique(area))
        {
            return error("新增区域'" + area.getAreaName() + "'失败，区域名称已存在");
        }
        area.setCreateBy(getUsername());
        return toAjax(areaService.insertArea(area));
    }

    /**
     * 修改区域
     */
    @PreAuthorize("@ss.hasPermi('system:area:edit')")
    @Log(title = "区域管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody SysArea area)
    {
        Long deptId = area.getAreaId();
        areaService.checkAreaDataScope(deptId);
        if (!areaService.checkAreaNameUnique(area))
        {
            return error("修改区域'" + area.getAreaName() + "'失败，区域名称已存在");
        }
        else if (area.getParentId().equals(deptId))
        {
            return error("修改区域'" + area.getAreaName() + "'失败，上级区域不能是自己");
        }
        else if (StringUtils.equals(UserConstants.AREA_DISABLE, area.getStatus()) && areaService.selectNormalChildrenAreaById(deptId) > 0)
        {
            return error("该区域包含未停用的子区域！");
        }
        area.setUpdateBy(getUsername());
        return toAjax(areaService.updateArea(area));
    }

    /**
     * 删除区域
     */
    @PreAuthorize("@ss.hasPermi('system:area:remove')")
    @Log(title = "区域管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{areaId}")
    public AjaxResult remove(@PathVariable Long areaId)
    {
        if (areaService.hasChildByAreaId(areaId))
        {
            return warn("存在下级区域,不允许删除");
        }
        if (areaService.checkAreaExistUser(areaId))
        {
            return warn("区域存在用户,不允许删除");
        }
        areaService.checkAreaDataScope(areaId);
        return toAjax(areaService.deleteAreaById(areaId));
    }
}
