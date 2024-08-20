package com.ruoyi.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.service.IItcStagePhaseService;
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
 * 相位参数Controller
 *
 * @author ruoyi
 * @date 2024-05-15
 */
@Api(tags = "相位参数接口")
@RestController
@RequestMapping("/system/phase")
public class UtcPhaseController extends BaseController
{
    @Autowired
    private IUtcPhaseService utcPhaseService;

    @Autowired
    private IItcStagePhaseService itcStagePhaseService;

    /**
     * 查询相位参数列表
     */
    @ApiOperation(value="查询相位参数列表")
    @PreAuthorize("@ss.hasPermi('system:phase:list')")
    @GetMapping("/list")
    public TableDataInfo list(UtcPhase utcPhase) {
        startPage();
        List<UtcPhase> list = utcPhaseService.selectUtcPhaseList(utcPhase);
        return getDataTable(list);
    }

    /**
     * 导出相位参数列表
     */
    @PreAuthorize("@ss.hasPermi('system:phase:export')")
    @Log(title = "相位参数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UtcPhase utcPhase) {
        List<UtcPhase> list = utcPhaseService.selectUtcPhaseList(utcPhase);
        ExcelUtil<UtcPhase> util = new ExcelUtil<UtcPhase>(UtcPhase.class);
        util.exportExcel(response, list, "相位参数数据");
    }

    /**
     * 获取相位参数详细信息
     */
    @ApiOperation(value="获取相位参数详细信息")
    @PreAuthorize("@ss.hasPermi('system:phase:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID) {
        return success(utcPhaseService.selectUtcPhaseByID(ID));
    }

    /**
     * 新增相位参数
     */
    @ApiOperation(value="新增相位参数")
    @PreAuthorize("@ss.hasPermi('system:phase:add')")
    @Log(title = "相位参数", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UtcPhase utcPhase) {
        utcPhase.setCreateBy(getUsername());
        int result = utcPhaseService.insertUtcPhase(utcPhase);
        if (result == -1) {
            return error("相位未设置路口或相位数量超出64，不允许添加");
        }
        return toAjax(Math.toIntExact(utcPhase.getId()));
    }

    /**
     * 修改相位参数
     */
    @ApiOperation(value="修改相位参数")
    @PreAuthorize("@ss.hasPermi('system:phase:edit')")
    @Log(title = "相位参数", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UtcPhase utcPhase) {
        Long phaseId = utcPhase.getId();
//        if (itcStagePhaseService.checkGreenConflict(phaseId, utcPhase)) {
//            return warn("当前相位分配到的阶段存在绿冲突，不允许修改!");
//        }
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
        Long phaseId = utcPhase.getId();
        if (itcStagePhaseService.checkStageExistPhase(phaseId)) {
            return warn("相位已被分配到阶段，不允许删除");
        }
        return toAjax(utcPhaseService.deleteUtcPhaseByID(utcPhase.getId()));
    }

    /**
     * 删除相位参数
     */
    @ApiOperation(value="删除相位参数")
    @PreAuthorize("@ss.hasPermi('system:phase:remove')")
    @Log(title = "相位参数", businessType = BusinessType.DELETE)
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
