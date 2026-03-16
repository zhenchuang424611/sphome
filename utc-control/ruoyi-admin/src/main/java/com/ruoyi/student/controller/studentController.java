package com.ruoyi.student.controller;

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
import com.ruoyi.student.domain.student;
import com.ruoyi.student.service.IstudentService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 信息管理Controller
 * 
 * @author ruoyi
 * @date 2025-06-30
 */
@Api("信息管理")
@RestController
@RequestMapping("/student/student")
public class studentController extends BaseController
{
    @Autowired
    private IstudentService studentService;

    /**
     * 查询信息管理列表
     */
    @ApiOperation(value="查询信息管理列表")
    @PreAuthorize("@ss.hasPermi('student:student:list')")
    @GetMapping("/list")
    public TableDataInfo list(student student)
    {
        startPage();
        List<student> list = studentService.selectstudentList(student);
        return getDataTable(list);
    }

    /**
     * 导出信息管理列表
     */
    @PreAuthorize("@ss.hasPermi('student:student:export')")
    @Log(title = "信息管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, student student)
    {
        List<student> list = studentService.selectstudentList(student);
        ExcelUtil<student> util = new ExcelUtil<student>(student.class);
        util.exportExcel(response, list, "信息管理数据");
    }

    /**
     * 获取信息管理详细信息
     */
    @ApiOperation(value="获取信息管理详细信息")
    @PreAuthorize("@ss.hasPermi('student:student:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(studentService.selectstudentById(id));
    }

    /**
     * 新增信息管理
     */
    @ApiOperation(value="新增信息管理")
    @PreAuthorize("@ss.hasPermi('student:student:add')")
    @Log(title = "信息管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody student student)
    {
        return toAjax(studentService.insertstudent(student));
    }

    /**
     * 修改信息管理
     */
    @ApiOperation(value="修改信息管理")
    @PreAuthorize("@ss.hasPermi('student:student:edit')")
    @Log(title = "信息管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody student student)
    {
        return toAjax(studentService.updatestudent(student));
    }

    /**
     * 删除信息管理
     */
    @ApiOperation(value="删除信息管理")
    @PreAuthorize("@ss.hasPermi('student:student:remove')")
    @Log(title = "信息管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(studentService.deletestudentByIds(ids));
    }
}
