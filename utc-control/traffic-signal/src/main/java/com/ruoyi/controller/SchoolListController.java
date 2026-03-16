package com.ruoyi.controller;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.service.ISchoolStudentService;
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
import com.ruoyi.domain.SchoolList;
import com.ruoyi.service.ISchoolListService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 【请填写功能名称】Controller
 *
 *
 * @date 2024-10-31
 */
@Api("【请填写功能名称】")
@RestController
@RequestMapping("/system/list")
public class SchoolListController extends BaseController
{
    @Autowired
    private ISchoolListService schoolListService;

    @Autowired
    private ISchoolStudentService schoolStudentService;

    /**
     * 查询【请填写功能名称】列表
     */
    @ApiOperation(value="查询【请填写功能名称】列表")
    @PreAuthorize("@ss.hasPermi('system:list:list')")
    @GetMapping("/list")
    public TableDataInfo list(SchoolList schoolList)
    {
        startPage();
        List<SchoolList> list = schoolListService.selectSchoolListList(schoolList);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:list:export')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SchoolList schoolList)
    {
        List<SchoolList> list = schoolListService.selectSchoolListList(schoolList);
        ExcelUtil<SchoolList> util = new ExcelUtil<SchoolList>(SchoolList.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @ApiOperation(value="获取【请填写功能名称】详细信息")
    @PreAuthorize("@ss.hasPermi('system:list:query')")
    @GetMapping(value = "/{schoolId}")
    public AjaxResult getInfo(@PathVariable("schoolId") Long schoolId)
    {
        SchoolList schoolList = new SchoolList();
        schoolList = schoolListService.selectSchoolListBySchoolId(schoolId);
        schoolList.setSchoolStudentList(schoolStudentService.selectSchoolStudentBySchoolId(schoolId));
        return success(schoolList);
    }

    /**
     * 获取所有学校数据
     */
    @ApiOperation(value="获取所有学校数据")
    @PreAuthorize("@ss.hasPermi('system:list:query')")
    @GetMapping("/getAll")
    public AjaxResult getAll() {
        List<SchoolList> list = new ArrayList<>();
        list = schoolListService.selectSchoolListList(new SchoolList());
        for (int i = 0; i < list.size(); i++) {
            list.get(i).setSchoolStudentList(schoolStudentService.selectSchoolStudentBySchoolId(list.get(i).getSchoolId()));
        }
        return success(list);
    }

    /**
     * 新增【请填写功能名称】
     */
    @ApiOperation(value="新增【请填写功能名称】")
    @PreAuthorize("@ss.hasPermi('system:list:add')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SchoolList schoolList)
    {
        schoolListService.insertSchoolList(schoolList);
        return toAjax(Math.toIntExact(schoolList.getSchoolId()));
    }

    /**
     * 修改【请填写功能名称】
     */
    @ApiOperation(value="修改【请填写功能名称】")
    @PreAuthorize("@ss.hasPermi('system:list:edit')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SchoolList schoolList)
    {
        return toAjax(schoolListService.updateSchoolList(schoolList));
    }

    /**
     * 根据id删除学校以及相关的学生数据
     */
    @ApiOperation(value="根据id删除学校以及相关的学生数据")
    @PreAuthorize("@ss.hasPermi('system:list:remove')")
    @Log(title = "删除学校", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody SchoolList schoolList) {
        int deleteSchool = schoolListService.deleteSchoolListBySchoolId(schoolList.getSchoolId());
        int deleteStudent = schoolStudentService.deleteSchoolStudentBySchoolId(schoolList.getSchoolId());
        return toAjax(deleteSchool + deleteStudent);
    }

    /**
     * 删除【请填写功能名称】
     */
    @ApiOperation(value="删除【请填写功能名称】")
    @PreAuthorize("@ss.hasPermi('system:list:remove')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
	@DeleteMapping("/{schoolIds}")
    public AjaxResult remove(@PathVariable Long[] schoolIds)
    {
        return toAjax(schoolListService.deleteSchoolListBySchoolIds(schoolIds));
    }
}
