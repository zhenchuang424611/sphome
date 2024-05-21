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
import com.ruoyi.domain.UtcLaneLampgroup;
import com.ruoyi.service.IUtcLaneLampgroupService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 车道灯组Controller
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Api(tags = "车道灯组关系接口")
@RestController
@RequestMapping("/system/laneLampgroup")
public class UtcLaneLampgroupController extends BaseController
{
    @Autowired
    private IUtcLaneLampgroupService utcLaneLampgroupService;

    /**
     * 查询车道灯组列表
     */
    @ApiOperation(value="查询车道灯组关系列表")
    @PreAuthorize("@ss.hasPermi('system:lampgroup:list')")
    @GetMapping("/list")
    public TableDataInfo list(UtcLaneLampgroup utcLaneLampgroup)
    {
        startPage();
        List<UtcLaneLampgroup> list = utcLaneLampgroupService.selectUtcLaneLampgroupList(utcLaneLampgroup);
        return getDataTable(list);
    }

    /**
     * 导出车道灯组列表
     */
    @PreAuthorize("@ss.hasPermi('system:lampgroup:export')")
    @Log(title = "车道灯组关系", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcLaneLampgroup utcLaneLampgroup)
    {
        List<UtcLaneLampgroup> list = utcLaneLampgroupService.selectUtcLaneLampgroupList(utcLaneLampgroup);
        ExcelUtil<UtcLaneLampgroup> util = new ExcelUtil<UtcLaneLampgroup>(UtcLaneLampgroup.class);
        util.exportExcel(response, list, "车道灯组关系数据");
    }

    /**
     * 获取车道灯组详细信息
     */
    @ApiOperation(value="获取车道灯组关系详细信息")
    @PreAuthorize("@ss.hasPermi('system:lampgroup:query')")
    @GetMapping(value = "/{lampId}")
    public AjaxResult getInfo(@PathVariable("lampId") Long lampId)
    {
        return success(utcLaneLampgroupService.selectUtcLaneLampgroupByLampId(lampId));
    }

    /**
     * 新增车道灯组
     */
    @ApiOperation(value="新增车道灯组关系")
    @PreAuthorize("@ss.hasPermi('system:lampgroup:add')")
    @Log(title = "车道灯组关系", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcLaneLampgroup utcLaneLampgroup)
    {
        utcLaneLampgroup.setCreateBy(getUsername());
        return toAjax(utcLaneLampgroupService.insertUtcLaneLampgroup(utcLaneLampgroup));
    }

    /**
     * 修改车道灯组
     */
    @ApiOperation(value="修改车道灯组关系")
    @PreAuthorize("@ss.hasPermi('system:lampgroup:edit')")
    @Log(title = "车道灯组关系", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcLaneLampgroup utcLaneLampgroup)
    {
        utcLaneLampgroup.setUpdateBy(getUsername());
        return toAjax(utcLaneLampgroupService.updateUtcLaneLampgroup(utcLaneLampgroup));
    }

    /**
     * 根据车道id和灯组id删除车道灯组信息
     */
    @ApiOperation(value = "根据车道id和灯组id删除车道灯组信息")
    @PreAuthorize("@ss.hasPermi('system:lampgroup:remove')")
    @Log(title = "车道灯组关系", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody UtcLaneLampgroup utcLaneLampgroup){
        Long lampId = utcLaneLampgroup.getLampId();
        Long laneId = utcLaneLampgroup.getLaneId();
        return toAjax(utcLaneLampgroupService.deleteUtcLaneLampgroupByLampIdAndLaneId(lampId,laneId));
    }

    /**
     * 删除车道灯组
     */
    @ApiOperation(value="删除车道灯组关系")
    @PreAuthorize("@ss.hasPermi('system:lampgroup:remove')")
    @Log(title = "车道灯组关系", businessType = BusinessType.DELETE)
	@DeleteMapping("/{lampIds}")
    public AjaxResult remove(@PathVariable Long[] lampIds)
    {
        return toAjax(utcLaneLampgroupService.deleteUtcLaneLampgroupByLampIds(lampIds));
    }
}
