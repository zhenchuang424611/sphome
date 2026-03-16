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
import com.ruoyi.domain.PersonInformation;
import com.ruoyi.service.IPersonInformationService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 【请填写功能名称】Controller
 * 
 * 
 * @date 2024-10-27
 */
@Api("【请填写功能名称】")
@RestController
@RequestMapping("/system/information")
public class PersonInformationController extends BaseController
{
    @Autowired
    private IPersonInformationService personInformationService;

    /**
     * 查询【请填写功能名称】列表
     */
    @ApiOperation(value="查询【请填写功能名称】列表")
    @PreAuthorize("@ss.hasPermi('system:information:list')")
    @GetMapping("/list")
    public TableDataInfo list(PersonInformation personInformation)
    {
        startPage();
        List<PersonInformation> list = personInformationService.selectPersonInformationList(personInformation);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:information:export')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PersonInformation personInformation)
    {
        List<PersonInformation> list = personInformationService.selectPersonInformationList(personInformation);
        ExcelUtil<PersonInformation> util = new ExcelUtil<PersonInformation>(PersonInformation.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @ApiOperation(value="获取【请填写功能名称】详细信息")
    @PreAuthorize("@ss.hasPermi('system:information:query')")
    @GetMapping(value = "/getByName/{name}")
    public AjaxResult getInfo(@PathVariable String name)
    {
        return success(personInformationService.selectPersonInformationByName(name));
    }

    /**
     *
     */
    @ApiOperation(value="获取【请填写功能名称】详细信息")
    @PreAuthorize("@ss.hasPermi('system:information:query')")
    @GetMapping(value = "/getByExamId/{examId}")
    public AjaxResult getInfoByExamId(@PathVariable Long examId)
    {
        return success(personInformationService.selectPersonInformationByExamId(examId));
    }

    /**
     * 新增【请填写功能名称】
     */
    @ApiOperation(value="新增【请填写功能名称】")
    @PreAuthorize("@ss.hasPermi('system:information:add')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PersonInformation personInformation)
    {
        return toAjax(personInformationService.insertPersonInformation(personInformation));
    }

    @ApiOperation(value="批量添加")
    @PreAuthorize("@ss.hasPermi('system:information:add')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping("/batchAdd")
    public AjaxResult batchAdd(@RequestBody List<PersonInformation> personInformationList) {
        for (PersonInformation personInformation : personInformationList) {
            personInformationService.insertPersonInformation(personInformation);
        }
        return success();
    }

    /**
     * 修改【请填写功能名称】
     */
    @ApiOperation(value="修改【请填写功能名称】")
    @PreAuthorize("@ss.hasPermi('system:information:edit')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PersonInformation personInformation)
    {
        return toAjax(personInformationService.updatePersonInformation(personInformation));
    }

    /**
     * 删除【请填写功能名称】
     */
    @ApiOperation(value="删除【请填写功能名称】")
    @PreAuthorize("@ss.hasPermi('system:information:remove')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
	@DeleteMapping("/{names}")
    public AjaxResult remove(@PathVariable String[] names)
    {
        return toAjax(personInformationService.deletePersonInformationByNames(names));
    }
}
