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
import com.ruoyi.domain.BaseCrossBranch;
import com.ruoyi.service.IBaseCrossBranchService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 路网信息Controller
 *
 * @author ruoyi
 * @date 2024-07-02
 */
@Api(tags = "路网信息")
@RestController
@RequestMapping("/system/branch")
public class BaseCrossBranchController extends BaseController
{
    @Autowired
    private IBaseCrossBranchService baseCrossBranchService;

    /**
     * 查询路网信息列表
     */
    @ApiOperation(value="查询路网信息列表")
    @PreAuthorize("@ss.hasPermi('system:branch:list')")
    @GetMapping("/list")
    public AjaxResult list(BaseCrossBranch baseCrossBranch)
    {
        List<BaseCrossBranch> list = baseCrossBranchService.selectBaseCrossBranchList(baseCrossBranch);
        return success(list);
    }

    /**
     * 导出路网信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:branch:export')")
    @Log(title = "路网信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BaseCrossBranch baseCrossBranch)
    {
        List<BaseCrossBranch> list = baseCrossBranchService.selectBaseCrossBranchList(baseCrossBranch);
        ExcelUtil<BaseCrossBranch> util = new ExcelUtil<BaseCrossBranch>(BaseCrossBranch.class);
        util.exportExcel(response, list, "路网信息数据");
    }

    /**
     * 获取路网信息详细信息
     */
    @ApiOperation(value="获取路网信息详细信息")
    @PreAuthorize("@ss.hasPermi('system:branch:query')")
    @GetMapping(value = "/{crossId1}")
    public AjaxResult getInfo(@PathVariable("crossId1") String crossId1)
    {
        return success(baseCrossBranchService.selectBaseCrossBranchByCrossId1(crossId1));
    }

    /**
     * 返回crossId在cross_id1和cross_id2都出现过的路网信息
     */
    @ApiOperation(value = "返回crossId在cross_id1和cross_id2都出现过的路网信息")
    @PreAuthorize("@ss.hasPermi('system:branch:query')")
    @GetMapping("/crossId/{crossId}")
    public AjaxResult getByCrossId(@PathVariable String crossId){
        return success(baseCrossBranchService.selectBaseCrossBranchByCrossId(crossId));
    }

    /**
     * 新增路网信息
     */
    @ApiOperation(value="新增路网信息")
    @PreAuthorize("@ss.hasPermi('system:branch:add')")
    @Log(title = "路网信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BaseCrossBranch baseCrossBranch)
    {
        return toAjax(baseCrossBranchService.insertBaseCrossBranch(baseCrossBranch));
    }

    /**
     * 修改路网信息
     */
    @ApiOperation(value="修改路网信息")
    @PreAuthorize("@ss.hasPermi('system:branch:edit')")
    @Log(title = "路网信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BaseCrossBranch baseCrossBranch)
    {
        return toAjax(baseCrossBranchService.updateBaseCrossBranch(baseCrossBranch));
    }

    /**
     * 删除路网信息
     */
    @ApiOperation(value="删除路网信息")
    @PreAuthorize("@ss.hasPermi('system:branch:remove')")
    @Log(title = "路网信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{crossId1s}")
    public AjaxResult remove(@PathVariable String[] crossId1s)
    {
        return toAjax(baseCrossBranchService.deleteBaseCrossBranchByCrossId1s(crossId1s));
    }

    /**
     * 删除路网信息
     */
    @ApiOperation(value = "删除路网信息")
    @PreAuthorize("@ss.hasPermi('system:branch:remove')")
    @Log(title = "路网信息", businessType = BusinessType.DELETE)
    @DeleteMapping()
    public AjaxResult deleteByTwoId(@RequestBody BaseCrossBranch baseCrossBranch){
        String crossId1 = baseCrossBranch.getCrossId1();
        String crossId2 = baseCrossBranch.getCrossId2();
        if(crossId1 == null || crossId2 == null){
            return error("参数错误");
        }
        return toAjax(baseCrossBranchService.deleteByTwoId(crossId1, crossId2));
    }

}
