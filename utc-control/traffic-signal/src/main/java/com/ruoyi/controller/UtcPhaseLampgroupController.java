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
import com.ruoyi.domain.UtcPhaseLampgroup;
import com.ruoyi.service.IUtcPhaseLampgroupService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 相位灯组关系Controller
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Api(tags = "相位灯组关系接口")
@RestController
@RequestMapping("/system/phaseLampgroup")
public class UtcPhaseLampgroupController extends BaseController
{
    @Autowired
    private IUtcPhaseLampgroupService utcPhaseLampgroupService;

    /**
     * 查询相位灯组关系列表
     */
    @ApiOperation(value="查询相位灯组关系列表")
    @PreAuthorize("@ss.hasPermi('system:lampgroup:list')")
    @GetMapping("/list")
    public TableDataInfo list(UtcPhaseLampgroup utcPhaseLampgroup)
    {
        startPage();
        List<UtcPhaseLampgroup> list = utcPhaseLampgroupService.selectUtcPhaseLampgroupList(utcPhaseLampgroup);
        return getDataTable(list);
    }

    /**
     * 导出相位灯组关系列表
     */
    @PreAuthorize("@ss.hasPermi('system:lampgroup:export')")
    @Log(title = "相位灯组关系", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcPhaseLampgroup utcPhaseLampgroup)
    {
        List<UtcPhaseLampgroup> list = utcPhaseLampgroupService.selectUtcPhaseLampgroupList(utcPhaseLampgroup);
        ExcelUtil<UtcPhaseLampgroup> util = new ExcelUtil<UtcPhaseLampgroup>(UtcPhaseLampgroup.class);
        util.exportExcel(response, list, "相位灯组关系数据");
    }

    /**
     * 获取相位灯组关系详细信息
     */
    @ApiOperation(value="获取相位灯组关系详细信息")
    @PreAuthorize("@ss.hasPermi('system:lampgroup:query')")
    @GetMapping(value = "/{lampgroupId}")
    public AjaxResult getInfo(@PathVariable("lampgroupId") Long lampgroupId)
    {
        return success(utcPhaseLampgroupService.selectUtcPhaseLampgroupByLampgroupId(lampgroupId));
    }

    /**
     * 新增相位灯组关系
     */
    @ApiOperation(value="新增相位灯组关系")
    @PreAuthorize("@ss.hasPermi('system:lampgroup:add')")
    @Log(title = "相位灯组关系", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcPhaseLampgroup utcPhaseLampgroup)
    {
        utcPhaseLampgroup.setCreateBy(getUsername());
        return toAjax(utcPhaseLampgroupService.insertUtcPhaseLampgroup(utcPhaseLampgroup));
    }

    /**
     * 修改相位灯组关系
     */
    @ApiOperation(value="修改相位灯组关系")
    @PreAuthorize("@ss.hasPermi('system:lampgroup:edit')")
    @Log(title = "相位灯组关系", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcPhaseLampgroup utcPhaseLampgroup)
    {
        utcPhaseLampgroup.setUpdateBy(getUsername());
        return toAjax(utcPhaseLampgroupService.updateUtcPhaseLampgroup(utcPhaseLampgroup));
    }

    /**
     * 根据灯组id和相位id删除相位灯组关系数据
     */
    @ApiOperation(value="根据灯组id和相位id删除相位灯组关系数据")
    @PreAuthorize("@ss.hasPermi('system:lampgroup:remove')")
    @Log(title = "相位灯组关系", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody UtcPhaseLampgroup utcPhaseLampgroup){
        Long lampgroupId = utcPhaseLampgroup.getLampgroupId();
        Long phaseId = utcPhaseLampgroup.getPhaseId();
        return toAjax(utcPhaseLampgroupService.deleteUtcPhaseLampgroupByLampgroupIdAndPhaseId(lampgroupId,phaseId));
    }

    /**
     * 删除相位灯组关系
     */
    @ApiOperation(value="删除相位灯组关系")
    @PreAuthorize("@ss.hasPermi('system:lampgroup:remove')")
    @Log(title = "相位灯组关系", businessType = BusinessType.DELETE)
	@DeleteMapping("/{lampgroupIds}")
    public AjaxResult remove(@PathVariable Long[] lampgroupIds)
    {
        return toAjax(utcPhaseLampgroupService.deleteUtcPhaseLampgroupByLampgroupIds(lampgroupIds));
    }
}
