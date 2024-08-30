package com.ruoyi.service.impl;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.ruoyi.common.annotation.DataScope;
import com.ruoyi.common.core.domain.TreeSelect;
import com.ruoyi.domain.*;
import com.ruoyi.common.core.domain.TreeSelect;
import com.ruoyi.mapper.BaseBranchesMapper;
import com.ruoyi.mapper.BaseCrossesMapper;
import com.ruoyi.mapper.BaseLanesMapper;
import com.ruoyi.mapper.UtcLampgroupsMapper;
import com.ruoyi.service.IBaseCrossesService;
import com.ruoyi.system.mapper.SysAreaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * 路口信息Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-14
 */
@Service
public class BaseCrossesServiceImpl implements IBaseCrossesService
{
    @Autowired
    private BaseCrossesMapper baseCrossesMapper;

    @Autowired
    private SysAreaMapper sysAreaMapper;

    @Autowired
    private BaseLanesMapper baseLanesMapper;

    @Autowired
    private BaseBranchesMapper baseBranchesMapper;

    @Autowired
    private UtcLampgroupsMapper utcLampgroupsMapper;

    /**
     * 查询路口信息
     *
     * @param ID 路口信息主键
     * @return 路口信息
     */
    @Override
    public BaseCrosses selectBaseCrossesByID(Long ID)
    {
        return baseCrossesMapper.selectBaseCrossesByID(ID);
    }

    /**
     * 根据路口名查询路口信息
     */
    @Override
    public List<BaseCrosses> selectBaseCrossesByCrossName(String crossName) {
        return baseCrossesMapper.selectBaseCrossesByCrossName(crossName);
    }

    /**
     * 查询路口信息列表
     *
     * @param baseCrosses 路口信息
     * @return 路口信息
     */
    @Override
    @DataScope(areaAlias = "sys_area", userAlias = "sys_user")
    public List<BaseCrosses> selectBaseCrossesList(BaseCrosses baseCrosses)
    {
        return baseCrossesMapper.selectBaseCrossesList(baseCrosses);
    }

    /**
     * 查询路口表单列表
     */
    @Override
    @DataScope(areaAlias = "sys_area", userAlias = "sys_user")
    public List<BaseCrosses> selectBaseCrossesFormList(BaseCrosses baseCrosses){
        String areaName = baseCrosses.getAreaName();
        if (areaName != null){
            Long areaId = sysAreaMapper.selectAreaIdByAreaName(areaName);
            baseCrosses.setAreaId(String.valueOf(areaId));
            baseCrosses.setAreaName("");
        }
        return baseCrossesMapper.selectBaseCrossesFormList(baseCrosses);
    }

    /**
     * 查询路口-部门树结构信息
     *
     * @param baseCross 路口信息
     * @param deptsTree 部门树结构信息
     * @return 路口-部门树结构信息
     */
    @Override
    @DataScope(areaAlias = "sys_area", userAlias = "sys_user")
    public List<TreeSelect> selectBaseCrossTreeList(BaseCrosses baseCross, List<TreeSelect> deptsTree)
    {
        // 获取路口信息列表
        List<BaseCrosses> baseCrossesList = baseCrossesMapper.selectBaseCrossesList(baseCross);
        // 部门树结构数据转换为Map
        Map<Long, TreeSelect> nodeMap = deptsTree.stream().collect(Collectors.toMap(TreeSelect::getId, Function.identity()));

        for (TreeSelect root : deptsTree){
            for (BaseCrosses baseCrosses : baseCrossesList) {
                addBaseCrossToTree(baseCrosses, root, nodeMap);
            }

        }

        return deptsTree;
    }

    /**
     * 根据路口id获取所有关联的详细信息：路口、分支、车道、灯组
     */
    @Override
    @DataScope(areaAlias = "sys_area", userAlias = "sys_user")
    public BaseCrossesDto selectBaseCrossDtoById(Long crossId) {
        BaseCrosses crossInfo = baseCrossesMapper.selectBaseCrossesByID(crossId);
        if (crossInfo == null) {
            return null;
        }
        BaseCrossesDto crossDto = new BaseCrossesDto();
        crossDto.setCrossName(crossInfo.getCrossName());
        crossDto.setId(crossInfo.getId());
        crossDto.setListBaseBranchDto(new ArrayList<>());
        List<BaseBranches> listBranch = baseBranchesMapper.selectBaseBranchesByCrossId(String.valueOf(crossId));
        Map<Long, BaseBranches> branchMap = new TreeMap<>();
        for (BaseBranches branch : listBranch) {
            Long branchAngle = (branch.getLocation() - 1) * 45 + branch.getDeflectionAngle() - 360;
            if (branchAngle < 0) {
                branchAngle += 360;
            }
            branchMap.put(branchAngle, branch);
        }
        for (Map.Entry<Long, BaseBranches> entry : branchMap.entrySet()) {
            Long branchAngle = entry.getKey();
            BaseBranches branch = entry.getValue();
            BaseBranchesDto branchDto = new BaseBranchesDto();
            branchDto.setId(branch.getID());
            branchDto.setBranchName(branch.getBranchName());
            branchDto.setDeflectionAngle(branchAngle);
            branchDto.setEntranceNum(branch.getEntranceNum());
            branchDto.setExitNum(branch.getExitNum());
            branchDto.setIsPedestrian(branch.getIsPedestrian());
            branchDto.setMedianStrip(branch.getMedianStrip());
            branchDto.setTwiceCrossing(branch.getTwiceCrossing());
            branchDto.setListPedestrian(new ArrayList<>());
            branchDto.setListUtcLampgroups(new ArrayList<>());
            List<UtcLampgroups> listUtcLampGroups = utcLampgroupsMapper.selectUtcLampgroupsListByBranchId(branch.getID());
            for (UtcLampgroups utcLampGroup : listUtcLampGroups) {
                if (utcLampGroup.getDirection().equals("pedestrian")
                || utcLampGroup.getDirection().equals("twiceCrossing")) {
                    branchDto.getListPedestrian().add(utcLampGroup);
                } else {
                    branchDto.getListUtcLampgroups().add(utcLampGroup);
                }
            }
            // 反转车道的顺序
            List<BaseLanes> listLane = baseLanesMapper.getLanesByBranchId(branch.getID());
            Collections.reverse(listLane);
            // 由于前端是从左往右画，这里需要对灯组信息重新反转
            List<UtcLampgroups> unreversedLampGroups = branchDto.getListUtcLampgroups();
            Collections.reverse(unreversedLampGroups);
            branchDto.setListUtcLampgroups(unreversedLampGroups);
            branchDto.setListBaseLanes(listLane);
            crossDto.getListBaseBranchDto().add(branchDto);
        }

        return crossDto;
    }


    /**
     * 根据信号机IP查询路口ID
     */
    @Override
    public BaseCrosses selectCrossIdBySignalIp(String signalIp){
        return baseCrossesMapper.selectCrossIdBySignalIp(signalIp);
    }

    /**
     * 新增路口信息
     *
     * @param baseCrosses 路口信息
     * @return 结果
     */
    @Override
    public int insertBaseCrosses(BaseCrosses baseCrosses)
    {
        return baseCrossesMapper.insertBaseCrosses(baseCrosses);
    }

    /**
     * 修改路口信息
     *
     * @param baseCrosses 路口信息
     * @return 结果
     */
    @Override
    public int updateBaseCrosses(BaseCrosses baseCrosses)
    {
        return baseCrossesMapper.updateBaseCrosses(baseCrosses);
    }

    /**
     * 修改路口的信号机ID为空
     */
    @Override
    public int deleteTsControlerId(BaseCrosses baseCrosses) {
        return baseCrossesMapper.deleteTsControlerId(baseCrosses);
    }

    /**
     * 批量删除路口信息
     *
     * @param IDs 需要删除的路口信息主键
     * @return 结果
     */
    @Override
    public int deleteBaseCrossesByIDs(Long[] IDs)
    {
        return baseCrossesMapper.deleteBaseCrossesByIDs(IDs);
    }

    /**
     * 删除路口信息信息
     *
     * @param ID 路口信息主键
     * @return 结果
     */
    @Override
    public int deleteBaseCrossesByID(Long ID)
    {
        return baseCrossesMapper.deleteBaseCrossesByID(ID);
    }

    private static void addBaseCrossToTree(BaseCrosses baseCross, TreeSelect node, Map<Long, TreeSelect> nodeMap) {
        // 之前的错误：把整个baseCrossesList都作为参数传进去，使得在不同层级对baseCrossesList进行循环时产生了冗余
        // 对非法数据进行判断
        if (baseCross.getAreaId() == null){
            return;
        }
        Long areaId = Long.parseLong(baseCross.getAreaId());
        if (node.getId().equals(areaId)){
            // 创建TreeSelect对象并添加到当前节点的children
            TreeSelect baseCrossNode = new TreeSelect();
            baseCrossNode.setId(baseCross.getId());
            baseCrossNode.setLabel(baseCross.getCrossName());
            baseCrossNode.setType("cross");
            baseCrossNode.setData("");
            baseCrossNode.setChildren(new ArrayList<>());
            node.getChildren().add(baseCrossNode);
        } else if (!node.getChildren().isEmpty()){
            for (TreeSelect child : node.getChildren()) {
                addBaseCrossToTree(baseCross, child, nodeMap);
            }
        }
    }
}
