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
import com.ruoyi.domain.BasePedestrians;
import com.ruoyi.service.IBasePedestriansService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 人行道信号灯Controller
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Api(tags = "人行道信号灯接口")
@RestController
@RequestMapping("/system/pedestrians")
public class BasePedestriansController extends BaseController
{
    @Autowired
    private IBasePedestriansService basePedestriansService;

    /**
     * 查询人行道信号灯列表
     */
    @ApiOperation(value="查询人行道信号灯列表")
    @PreAuthorize("@ss.hasPermi('system:pedestrians:list')")
    @GetMapping("/list")
    public TableDataInfo list(BasePedestrians basePedestrians)
    {
        startPage();
        List<BasePedestrians> list = basePedestriansService.selectBasePedestriansList(basePedestrians);
        return getDataTable(list);
    }

    /**
     * 导出人行道信号灯列表
     */
    @PreAuthorize("@ss.hasPermi('system:pedestrians:export')")
    @Log(title = "人行道信号灯", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BasePedestrians basePedestrians)
    {
        List<BasePedestrians> list = basePedestriansService.selectBasePedestriansList(basePedestrians);
        ExcelUtil<BasePedestrians> util = new ExcelUtil<BasePedestrians>(BasePedestrians.class);
        util.exportExcel(response, list, "人行道信号灯数据");
    }

    /**
     * 获取人行道信号灯详细信息
     */
    @ApiOperation(value="获取人行道信号灯详细信息")
    @PreAuthorize("@ss.hasPermi('system:pedestrians:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(basePedestriansService.selectBasePedestriansByID(ID));
    }

    /**
     * 新增人行道信号灯
     */
    @ApiOperation(value="新增人行道信号灯")
    @PreAuthorize("@ss.hasPermi('system:pedestrians:add')")
    @Log(title = "人行道信号灯", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BasePedestrians basePedestrians)
    {
        basePedestrians.setCreateBy(getUsername());
        return toAjax(basePedestriansService.insertBasePedestrians(basePedestrians));
    }

    /**
     * 修改人行道信号灯
     */
    @ApiOperation(value="修改人行道信号灯")
    @PreAuthorize("@ss.hasPermi('system:pedestrians:edit')")
    @Log(title = "人行道信号灯", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BasePedestrians basePedestrians)
    {
        basePedestrians.setUpdateBy(getUsername());
        return toAjax(basePedestriansService.updateBasePedestrians(basePedestrians));
    }

    /**
     * 根据id删除人行道信号灯
     */
    @ApiOperation(value = "根据id删除人行道信号灯")
    @PreAuthorize("@ss.hasPermi('system:pedestrians:remove')")
    @Log(title = "人行道信号灯", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody BasePedestrians basePedestrians){
        Long id = basePedestrians.getId();
        return toAjax(basePedestriansService.deleteBasePedestriansByID(id));
    }

    /**
     * 删除人行道信号灯
     */
    @ApiOperation(value="删除人行道信号灯")
    @PreAuthorize("@ss.hasPermi('system:pedestrians:remove')")
    @Log(title = "人行道信号灯", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")    //请求路径示例：/system/pedestrians/1,2,3
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(basePedestriansService.deleteBasePedestriansByIDs(IDs));
    }
}
