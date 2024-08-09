package com.ruoyi.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.ruoyi.common.annotation.DataScope;
import com.ruoyi.common.core.domain.TreeSelect;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.domain.BaseCrosses;
import com.ruoyi.mapper.BaseCrossesMapper;
import com.ruoyi.system.mapper.SysAreaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.EmsTsControlersMapper;
import com.ruoyi.domain.EmsTsControlers;
import com.ruoyi.service.IEmsTsControlersService;

/**
 * 信号机Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class EmsTsControlersServiceImpl implements IEmsTsControlersService
{
    @Autowired
    private EmsTsControlersMapper emsTsControlersMapper;

    @Autowired
    private SysAreaMapper sysAreaMapper;

    @Autowired
    private BaseCrossesMapper baseCrossesMapper;

    /**
     * 查询信号机
     *
     * @param ID 信号机主键
     * @return 信号机
     */
    @Override
    public EmsTsControlers selectEmsTsControlersByID(Long ID)
    {
        return emsTsControlersMapper.selectEmsTsControlersByID(ID);
    }

    /**
     * 查询信号机列表
     *
     * @param emsTsControlers 信号机
     * @return 信号机
     */
    @Override
    @DataScope(areaAlias = "sa", userAlias = "sys_user")
    public List<EmsTsControlers> selectEmsTsControlersList(EmsTsControlers emsTsControlers)
    {
        String areaName = emsTsControlers.getAreaName();
        if (areaName != null){
            Long areaId = sysAreaMapper.selectAreaIdByAreaName(areaName);
            emsTsControlers.setAreaId(areaId);
            emsTsControlers.setAreaName("");
        }
        return emsTsControlersMapper.selectEmsTsControlersList(emsTsControlers);
    }

    /** 单独获取录入人和施工单位信息 */
    @Override
    public List<EmsTsControlers> getEnterByAndConstructUnit(EmsTsControlers emsTsControlers){
        return emsTsControlersMapper.getEnterByAndConstructUnit(emsTsControlers);
    }

    /**
     * 根据IP查询信号机
     */
    @Override
    public EmsTsControlers selectEmsTsControlersByIp(String signalIp) {
        return emsTsControlersMapper.selectEmsTsControlersByIp(signalIp);
    }

    /**
     * 构建部门-信号机信息
     */
    @Override
    @DataScope(areaAlias = "sa", userAlias = "sys_user")
    public List<TreeSelect> selectEmsTsControllerTreeList(EmsTsControlers emsTsControlers, List<TreeSelect> areasTree){
        // 获取信号机信息列表
        List<EmsTsControlers> emsTsControlersList = emsTsControlersMapper.selectEmsTsControlersList(emsTsControlers);
        // 获取路口信息列表，因为信号机与区域表是通过路口表连通的
        List<BaseCrosses> baseCrossesList = baseCrossesMapper.selectBaseCrossesList(new BaseCrosses());
        // 部门树结构数据转换为Map
        Map<Long, TreeSelect> nodeMap = areasTree.stream().collect(Collectors.toMap(TreeSelect::getId, Function.identity()));

        for (TreeSelect root : areasTree) {
            for (BaseCrosses baseCrosses : baseCrossesList) {
                if (baseCrosses.getTsControlerId() != null) {
                    addEmsTsControllerToTree(baseCrosses, root, nodeMap);
                }
            }
        }

        return areasTree;
    }

    /**
     * 新增信号机
     *
     * @param emsTsControlers 信号机
     * @return 结果
     */
    @Override
    public int insertEmsTsControlers(EmsTsControlers emsTsControlers)
    {
        return emsTsControlersMapper.insertEmsTsControlers(emsTsControlers);
    }

    /**
     * 修改信号机
     *
     * @param emsTsControlers 信号机
     * @return 结果
     */
    @Override
    public int updateEmsTsControlers(EmsTsControlers emsTsControlers)
    {
        emsTsControlers.setUpdateTime(DateUtils.getNowDate());
        return emsTsControlersMapper.updateEmsTsControlers(emsTsControlers);
    }

    /**
     * 批量删除信号机
     *
     * @param IDs 需要删除的信号机主键
     * @return 结果
     */
    @Override
    public int deleteEmsTsControlersByIDs(Long[] IDs)
    {
        return emsTsControlersMapper.deleteEmsTsControlersByIDs(IDs);
    }

    /**
     * 删除信号机信息
     *
     * @param ID 信号机主键
     * @return 结果
     */
    @Override
    public int deleteEmsTsControlersByID(Long ID)
    {
        return emsTsControlersMapper.deleteEmsTsControlersByID(ID);
    }

    public static void addEmsTsControllerToTree(BaseCrosses baseCrosses, TreeSelect node, Map<Long, TreeSelect> nodeMap) {
        if (baseCrosses.getAreaId() == null) {
            return;
        }
        Long areaId = Long.parseLong(baseCrosses.getAreaId());
        if (node.getId().equals(areaId)) {
            // 创建TreeSelect对象
            TreeSelect baseTsNode = new TreeSelect();
            baseTsNode.setId(baseCrosses.getId());
            baseTsNode.setLabel(baseCrosses.getCrossName());
            baseTsNode.setType("signal");
            baseTsNode.setData(baseCrosses.getEmsTsControlers().getSignalIp());
            baseTsNode.setChildren(new ArrayList<>());
            node.getChildren().add(baseTsNode);
        } else if (!node.getChildren().isEmpty()) {
            for (TreeSelect child : node.getChildren()) {
                addEmsTsControllerToTree(baseCrosses, child, nodeMap);
            }
        }

    }

}
