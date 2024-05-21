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
import com.ruoyi.domain.UtcPhase;
import com.ruoyi.service.IUtcPhaseService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 【请填写功能名称】Controller
 *
 * @author ruoyi
 * @date 2024-05-15
 */
@Api("【请填写功能名称】")
@RestController
@RequestMapping("/system/phase")
public class UtcPhaseController extends BaseController
{
    @Autowired
    private IUtcPhaseService utcPhaseService;

    /**
     * 查询【请填写功能名称】列表
     */
    @ApiOperation(value="查询【请填写功能名称】列表")
    @PreAuthorize("@ss.hasPermi('system:phase:list')")
    @GetMapping("/list")
    public TableDataInfo list(UtcPhase utcPhase) {
        startPage();
        List<UtcPhase> list = utcPhaseService.selectUtcPhaseList(utcPhase);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:phase:export')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcPhase utcPhase) {
        List<UtcPhase> list = utcPhaseService.selectUtcPhaseList(utcPhase);
        ExcelUtil<UtcPhase> util = new ExcelUtil<UtcPhase>(UtcPhase.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @ApiOperation(value="获取【请填写功能名称】详细信息")
    @PreAuthorize("@ss.hasPermi('system:phase:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID) {
        return success(utcPhaseService.selectUtcPhaseByID(ID));
    }

    /**
     * 新增【请填写功能名称】
     */
    @ApiOperation(value="新增【请填写功能名称】")
    @PreAuthorize("@ss.hasPermi('system:phase:add')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public AjaxResult add(@RequestBody UtcPhase utcPhase) {
        utcPhase.setCreateBy(getUsername());
        return toAjax(utcPhaseService.insertUtcPhase(utcPhase));
    }

    /**
     * 修改【请填写功能名称】
     */
    @ApiOperation(value="修改【请填写功能名称】")
    @PreAuthorize("@ss.hasPermi('system:phase:edit')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcPhase utcPhase) {
        utcPhase.setUpdateBy(getUsername());
        return toAjax(utcPhaseService.updateUtcPhase(utcPhase));
    }

    /**
     * 根据指定的id删除相位
     */
    @ApiOperation(value = "根据指定相位id删除相位")
    @PreAuthorize("@ss.hasPermi('system:phase:remove')")
    @Log(title = "根据指定相位id删除相位", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult removeById(@RequestBody UtcPhase utcPhase){
        return toAjax(utcPhaseService.deleteUtcPhaseByID(utcPhase.getId()));
    }

    /**
     * 删除【请填写功能名称】
     */
    @ApiOperation(value="删除【请填写功能名称】")
    @PreAuthorize("@ss.hasPermi('system:phase:remove')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs) {
        return toAjax(utcPhaseService.deleteUtcPhaseByIDs(IDs));
    }

    /**
     * 根据路口id获取相位信息以及相应的阶段相位信息
     */
    @ApiOperation(value = "根据路口id获取相位信息以及相应的阶段相位信息")
    @PreAuthorize("@ss.hasPermi('system:phase:list')")
    @GetMapping("/crossPhase")
    public AjaxResult getPhaseByCrossId(String crossId){
        return success(utcPhaseService.selectUtcPhaseByCrossId(crossId));
    }

}
