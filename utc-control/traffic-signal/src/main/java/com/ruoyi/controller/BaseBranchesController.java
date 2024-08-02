package com.ruoyi.controller;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.domain.EmsTsControlers;
import com.ruoyi.service.IBaseLanesService;
import com.ruoyi.service.IUtcLampgroupsService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.domain.BaseBranches;
import com.ruoyi.service.IBaseBranchesService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 分支信息Controller
 *
 * @author ruoyi
 * @date 2024-06-24
 */
@Api(tags = "分支信息")
@RestController
@RequestMapping("/system/branches")
public class BaseBranchesController extends BaseController
{
    @Autowired
    private IBaseBranchesService baseBranchesService;

    @Autowired
    private IBaseLanesService baseLanesService;

    @Autowired
    private IUtcLampgroupsService utcLampgroupsService;

    /**
     * 查询分支信息列表
     */
    @ApiOperation(value="查询分支信息列表")
    @PreAuthorize("@ss.hasPermi('system:branches:list')")
    @GetMapping("/list")
    public TableDataInfo list(BaseBranches baseBranches)
    {
        startPage();
        List<BaseBranches> list = baseBranchesService.selectBaseBranchesList(baseBranches);
        return getDataTable(list);
    }

    /**
     * 导出分支信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:branches:export')")
    @Log(title = "分支信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BaseBranches baseBranches)
    {
        List<BaseBranches> list = baseBranchesService.selectBaseBranchesList(baseBranches);
        ExcelUtil<BaseBranches> util = new ExcelUtil<BaseBranches>(BaseBranches.class);
        util.exportExcel(response, list, "分支信息数据");
    }

    /**
     * 获取分支信息详细信息
     */
    @ApiOperation(value="获取分支信息详细信息")
    @PreAuthorize("@ss.hasPermi('system:branches:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(baseBranchesService.selectBaseBranchesByID(ID));
    }

    /**
     * 根据路口id获取分支信息
     */
    @ApiOperation(value = "根据路口id获取分支信息")
    @PreAuthorize("@ss.hasPermi('system:branches:query')")
    @GetMapping("/crossId/{crossId}")
    public AjaxResult getInfoByCrossId(@PathVariable String crossId){
        List<BaseBranches> list = baseBranchesService.selectBaseBranchesByCrossId(crossId);
        return success(list);
    }

    /**
     * 新增分支信息
     */
    @ApiOperation(value="新增分支信息")
    @PreAuthorize("@ss.hasPermi('system:branches:add')")
    @Log(title = "分支信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BaseBranches baseBranches)
    {
        baseBranches.setCreateBy(getUsername());
        System.out.println(baseBranches);
        baseBranchesService.insertBaseBranches(baseBranches);
        Long id = baseBranches.getID();
        return toAjax(Math.toIntExact(id));
    }

    /**
     * 修改分支信息
     */
    @ApiOperation(value="修改分支信息")
    @PreAuthorize("@ss.hasPermi('system:branches:edit')")
    @Log(title = "分支信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BaseBranches baseBranches)
    {
        baseBranches.setUpdateBy(getUsername());
        return toAjax(baseBranchesService.updateBaseBranches(baseBranches));
    }

    /**
     * 批量修改分支信息
     * 有则修改，无则增加，目前不考虑删除问题
     */
    @ApiOperation(value = "批量修改分支信息")
    @PreAuthorize("@ss.hasPermi('system:branches:edit')")
    @Log(title = "分支信息", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult batchEdit(@RequestBody List<BaseBranches> baseBranchesList){
        if (baseBranchesList.isEmpty()) {
            return error("分支列表不能为空");
        }
        BaseBranches firstBranch = baseBranchesList.get(0);
        String crossId = firstBranch.getCrossId();
        List<BaseBranches> originBranchList = baseBranchesService.selectBaseBranchesByCrossId(crossId);

        List<BaseBranches> branchesToAdd = new ArrayList<>();
        List<BaseBranches> branchesToUpdate = new ArrayList<>();

        for (BaseBranches branch : baseBranchesList) {
            Long branchId = branch.getID();
            if (branchId == null) {
                branchesToAdd.add(branch);
            } else {
                // 其他的则更新
                branchesToUpdate.add(branch);
            }
        }

        // 添加分支
        for (BaseBranches branch : branchesToAdd) {
            branch.setCreateBy(getUsername());
            baseBranchesService.insertBaseBranches(branch);
        }

        // 修改车道
        for (BaseBranches branch : branchesToUpdate) {
            branch.setUpdateBy(getUsername());
            baseBranchesService.updateBaseBranches(branch);
        }

//        String username = getUsername();
//        for(BaseBranches baseBranches : baseBranchesList){
//            baseBranches.setUpdateBy(username);
//            int rowsAffected = baseBranchesService.updateBaseBranches(baseBranches);
//        }

        return success("批量更新完成");
    }

    /**
     * 删除单个分支信息
     */
    @ApiOperation(value = "删除单个分支信息")
    @PreAuthorize("@ss.hasPermi('system:branches:remove')")
    @Log(title = "分支信息", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody BaseBranches baseBranches){
        return toAjax(baseBranchesService.deleteBaseBranchesByID(baseBranches.getID()));
    }

    /**
     * 删除分支信息
     */
    @ApiOperation(value="删除分支信息")
    @PreAuthorize("@ss.hasPermi('system:branches:remove')")
    @Log(title = "分支信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(baseBranchesService.deleteBaseBranchesByIDs(IDs));
    }

    /**
     * 根据路口id删除分支信息，还要同时删除车道、灯组等数据
     */
    @ApiOperation(value = "根据路口id删除分支信息")
    @PreAuthorize("@ss.hasPermi('system:branches:remove')")
    @Log(title = "分支信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/crossId/{crossId}")
    public AjaxResult deleteByCrossId(@PathVariable String crossId){
        if (crossId.equals("")) {
            return error("路口ID不能为空");
        } else {
            // 以此删除车道、灯组、分支数据
            List<BaseBranches> listBranch = baseBranchesService.selectBaseBranchesByCrossId(crossId);
            baseLanesService.deleteLanesByCrossId(crossId);
            for (BaseBranches branch : listBranch) {
                utcLampgroupsService.deleteLampgroupsByBranchId(branch.getID());
            }
            baseBranchesService.deleteBranchByCrossId(crossId);
            return success();
        }
    }

    /**
     * 根据起点路口ID和终点路口ID删除分支信息
     */
    @ApiOperation(value = "根据起点路口ID和终点路口ID删除分支信息")
    @PreAuthorize("@ss.hasPermi('system:branches:remove')")
    @Log(title = "分支信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/crossIds")
    public AjaxResult deleteByCrossIdAndDesCrossId(@RequestBody BaseBranches baseBranches){
        String crossId = baseBranches.getCrossId();
        String desCrossId = baseBranches.getDesCrossId();
        if (crossId.equals("") || desCrossId.equals("")) {
            return error("起点路口ID和终点路口ID不能为空");
        } else {
            return success(baseBranchesService.deleteBaseBranchByCrossIds(crossId, desCrossId));
        }
    }
}
