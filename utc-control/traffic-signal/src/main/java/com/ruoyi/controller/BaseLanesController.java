package com.ruoyi.controller;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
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
import com.ruoyi.domain.BaseLanes;
import com.ruoyi.service.IBaseLanesService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 车道Controller
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Api(tags = "车道接口")
@RestController
@RequestMapping("/system/lanes")
public class BaseLanesController extends BaseController
{
    @Autowired
    private IBaseLanesService baseLanesService;

    /**
     * 查询车道列表
     */
    @ApiOperation(value="查询车道列表")
    @PreAuthorize("@ss.hasPermi('system:lanes:list')")
    @GetMapping("/list")
    public TableDataInfo list(BaseLanes baseLanes)
    {
        startPage();
        List<BaseLanes> list = baseLanesService.selectBaseLanesList(baseLanes);
        return getDataTable(list);
    }

    /**
     * 导出车道列表
     */
    @PreAuthorize("@ss.hasPermi('system:lanes:export')")
    @Log(title = "车道", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BaseLanes baseLanes)
    {
        List<BaseLanes> list = baseLanesService.selectBaseLanesList(baseLanes);
        ExcelUtil<BaseLanes> util = new ExcelUtil<BaseLanes>(BaseLanes.class);
        util.exportExcel(response, list, "车道数据");
    }

    /**
     * 获取车道详细信息
     */
    @ApiOperation(value="获取车道详细信息")
    @PreAuthorize("@ss.hasPermi('system:lanes:query')")
    @GetMapping(value = "/{ID}")
    public AjaxResult getInfo(@PathVariable("ID") Long ID)
    {
        return success(baseLanesService.selectBaseLanesByID(ID));
    }

    /**
     * 根据分支id获取车道数据
     */
    @ApiOperation(value="根据分支id获取车道数据")
    @PreAuthorize("@ss.hasPermi('system:lanes:list')")
    @GetMapping("/branch/{branchId}")
    public AjaxResult getLanesByBranchId(@PathVariable Long branchId){
        List<BaseLanes> list = baseLanesService.getLanesByBranchId(branchId);
        return success(list);
    }

    /**
     * 新增车道
     */
    @ApiOperation(value="新增车道")
    @PreAuthorize("@ss.hasPermi('system:lanes:add')")
    @Log(title = "车道", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BaseLanes baseLanes)
    {
        baseLanes.setCreateBy(getUsername());
        return toAjax(baseLanesService.insertBaseLanes(baseLanes));
    }

    /**
     * 修改车道
     */
    @ApiOperation(value="修改车道")
    @PreAuthorize("@ss.hasPermi('system:lanes:edit')")
    @Log(title = "车道", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BaseLanes baseLanes)
    {
        baseLanes.setUpdateBy(getUsername());
        return toAjax(baseLanesService.updateBaseLanes(baseLanes));
    }

    /**
     * 批量修改车道
     * 需要对传回的车道列表做检查，向车道表添加回传车道列表中未在车道表出现过的，
     * 删除在车道表中存在而回传车道列表中未出现的
     * 每次传回的List都属于同一个分支
     */
    @ApiOperation(value = "批量修改车道")
    @PreAuthorize("@ss.hasPermi('system:lanes:edit')")
    @Log(title = "车道", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BaseLanes> baseLanesList){
        if (baseLanesList.isEmpty()) {
            return AjaxResult.error("车道列表不能为空");
        }
        BaseLanes firstLane = baseLanesList.get(0);
        Long branchId = firstLane.getBranchId();
        List<BaseLanes> originBranchLanes = baseLanesService.getLanesByBranchId(branchId);

        List<BaseLanes> lanesToAdd = new ArrayList<>();
        List<BaseLanes> lanesToUpdate = new ArrayList<>();
        Set<Long> lanesToDelete = new HashSet<>();

        Set<Long> existingLaneIds = originBranchLanes.stream().map(BaseLanes::getId).collect(Collectors.toSet());

        // 遍历传入的车道列表
        for (BaseLanes lane : baseLanesList) {
            Long laneId = lane.getId();
            if (laneId == null) {
                lanesToAdd.add(lane);
            } else {
                // 如果车道ID在现有车道ID集合中，则从集合中移除这个id
                existingLaneIds.remove(laneId);
                // 如果车道ID在现有车道ID集合中，将车道添加到更新集合中
                lanesToUpdate.add(lane);
            }
        }

        // 剩余的ID集合即为需要删除的车道ID
        lanesToDelete.addAll(existingLaneIds);

        // 添加车道
        for (BaseLanes lane : lanesToAdd) {
            lane.setCreateBy(getUsername());
            baseLanesService.insertBaseLanes(lane);
        }
        // 修改车道
        for (BaseLanes lane : lanesToUpdate) {
            lane.setUpdateBy(getUsername());
            baseLanesService.updateBaseLanes(lane);
        }
        // 删除车道
        for (Long id : lanesToDelete) {
            baseLanesService.deleteBaseLanesByID(id);
        }

        return toAjax(1);
    }

    /**
     * 根据车道id删除车道
     */
    @ApiOperation(value = "根据车道id删除车道")
    @PreAuthorize("@ss.hasPermi('system:lanes:remove')")
    @Log(title = "车道", businessType = BusinessType.DELETE)
    @DeleteMapping
    public AjaxResult deleteById(@RequestBody BaseLanes baseLanes){
        Long id = baseLanes.getId();
        return toAjax(baseLanesService.deleteBaseLanesByID(id));
    }

    /**
     * 删除车道
     */
    @ApiOperation(value="删除车道")
    @PreAuthorize("@ss.hasPermi('system:lanes:remove')")
    @Log(title = "车道", businessType = BusinessType.DELETE)
	@DeleteMapping("/{IDs}")
    public AjaxResult remove(@PathVariable Long[] IDs)
    {
        return toAjax(baseLanesService.deleteBaseLanesByIDs(IDs));
    }

    // 此功能已在BaseBranchController中实现
//    /**
//     * 根据路口id删除车道
//     */
//    @ApiOperation(value = "根据路口id删除车道")
//    @PreAuthorize("@ss.hasPermi('system:lanes:remove')")
//    @Log(title = "车道", businessType = BusinessType.DELETE)
//    @DeleteMapping("/crossId/{crossId}")
//    public AjaxResult deleteByCrossId(@PathVariable("crossId") String crossId) {
//        return toAjax(baseLanesService.deleteLanesByCrossId(crossId));
//    }

}
