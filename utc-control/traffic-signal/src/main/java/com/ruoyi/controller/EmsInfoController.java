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
import com.ruoyi.domain.EmsInfo;
import com.ruoyi.service.IEmsInfoService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 【请填写功能名称】Controller
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Api("信号机制造商接口")
@RestController
@RequestMapping("/system/info")
public class EmsInfoController extends BaseController
{
    @Autowired
    private IEmsInfoService emsInfoService;

    /**
     * 查询【请填写功能名称】列表
     */
    @ApiOperation(value="查询信号机制造商列表")
    @PreAuthorize("@ss.hasPermi('system:info:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsInfo emsInfo)
    {
        startPage();
        List<EmsInfo> list = emsInfoService.selectEmsInfoList(emsInfo);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:info:export')")
    @Log(title = "信号机制造商", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsInfo emsInfo)
    {
        List<EmsInfo> list = emsInfoService.selectEmsInfoList(emsInfo);
        ExcelUtil<EmsInfo> util = new ExcelUtil<EmsInfo>(EmsInfo.class);
        util.exportExcel(response, list, "信号机制造商数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @ApiOperation(value="获取信号机制造商详细信息")
    @PreAuthorize("@ss.hasPermi('system:info:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(emsInfoService.selectEmsInfoByID(ID));
    }

    /**
     * 新增【请填写功能名称】
     */
    @ApiOperation(value="新增信号机制造商")
    @PreAuthorize("@ss.hasPermi('system:info:add')")
    @Log(title = "信号机制造商", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsInfo emsInfo)
    {
        emsInfo.setCreateBy(getUsername());
        return toAjax(emsInfoService.insertEmsInfo(emsInfo));
    }

    /**
     * 修改【请填写功能名称】
     */
    @ApiOperation(value="修改信号机制造商")
    @PreAuthorize("@ss.hasPermi('system:info:edit')")
    @Log(title = "信号机制造商", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsInfo emsInfo)
    {
        emsInfo.setUpdateBy(getUsername());
        return toAjax(emsInfoService.updateEmsInfo(emsInfo));
    }

    /**
     * 根据id删除信号机制造商信息
     */
    @ApiOperation(value = "根据id删除信号机制造商信息")
    @PreAuthorize("@ss.hasPermi('system:info:remove')")
    @Log(title = "信号机制造商", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody EmsInfo emsInfo){
        Long id = emsInfo.getId();
        return toAjax(emsInfoService.deleteEmsInfoByID(id));
    }

    /**
     * 删除【请填写功能名称】
     */
    @ApiOperation(value="删除信号机制造商")
    @PreAuthorize("@ss.hasPermi('system:info:remove')")
    @Log(title = "信号机制造商", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(emsInfoService.deleteEmsInfoByIDs(IDs));
    }
}
