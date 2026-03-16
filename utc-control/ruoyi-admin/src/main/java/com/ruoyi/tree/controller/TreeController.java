package com.ruoyi.tree.controller;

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
import com.ruoyi.tree.domain.Tree;
import com.ruoyi.tree.service.ITreeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 树Controller
 * 
 * @author ruoyi
 * @date 2025-06-27
 */
@Api("树")
@RestController
@RequestMapping("/tree/tree")
public class TreeController extends BaseController
{
    @Autowired
    private ITreeService treeService;

    /**
     * 查询树列表
     */
    @ApiOperation(value="查询树列表")
    @PreAuthorize("@ss.hasPermi('tree:tree:list')")
    @GetMapping("/list")
    public TableDataInfo list(Tree tree)
    {
        startPage();
        List<Tree> list = treeService.selectTreeList(tree);
        return getDataTable(list);
    }

    /**
     * 导出树列表
     */
    @PreAuthorize("@ss.hasPermi('tree:tree:export')")
    @Log(title = "树", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Tree tree)
    {
        List<Tree> list = treeService.selectTreeList(tree);
        ExcelUtil<Tree> util = new ExcelUtil<Tree>(Tree.class);
        util.exportExcel(response, list, "树数据");
    }

    /**
     * 获取树详细信息
     */
    @ApiOperation(value="获取树详细信息")
    @PreAuthorize("@ss.hasPermi('tree:tree:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(treeService.selectTreeById(id));
    }

    /**
     * 新增树
     */
    @ApiOperation(value="新增树")
    @PreAuthorize("@ss.hasPermi('tree:tree:add')")
    @Log(title = "树", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Tree tree)
    {
        return toAjax(treeService.insertTree(tree));
    }

    /**
     * 修改树
     */
    @ApiOperation(value="修改树")
    @PreAuthorize("@ss.hasPermi('tree:tree:edit')")
    @Log(title = "树", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Tree tree)
    {
        return toAjax(treeService.updateTree(tree));
    }

    /**
     * 删除树
     */
    @ApiOperation(value="删除树")
    @PreAuthorize("@ss.hasPermi('tree:tree:remove')")
    @Log(title = "树", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(treeService.deleteTreeByIds(ids));
    }
}
