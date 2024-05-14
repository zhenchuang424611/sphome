package com.ruoyi.service.impl;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.ruoyi.common.core.domain.TreeSelect;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.domain.BaseCrosses;
import com.ruoyi.mapper.BaseCrossesMapper;
import com.ruoyi.service.IBaseCrossesService;
import com.ruoyi.system.mapper.SysDeptMapper;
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

    /**
     * 查询路口信息
     *
     * @param ID 路口信息主键
     * @return 路口信息
     */
    @Override
    public BaseCrosses selectBaseCrossesByID(String ID)
    {
        return baseCrossesMapper.selectBaseCrossesByID(ID);
    }

    /**
     * 查询路口信息列表
     *
     * @param baseCrosses 路口信息
     * @return 路口信息
     */
    @Override
    public List<BaseCrosses> selectBaseCrossesList(BaseCrosses baseCrosses)
    {
        return baseCrossesMapper.selectBaseCrossesList(baseCrosses);
    }

    /**
     * 查询路口-部门树结构信息
     *
     * @param baseCross 路口信息
     * @param deptsTree 部门树结构信息
     * @return 路口-部门树结构信息
     */
    @Override
    public List<TreeSelect> selectBaseCrossTreeList(BaseCrosses baseCross, List<TreeSelect> deptsTree)
    {
        List<BaseCrosses> baseCrossesList = baseCrossesMapper.selectBaseCrossesList(baseCross);
        Map<Long, TreeSelect> nodeMap = deptsTree.stream().collect(Collectors.toMap(TreeSelect::getId, Function.identity()));
        List<TreeSelect> baseCrossNodes = baseCrossesList.stream()
                .filter(bc -> nodeMap.containsKey(Long.parseLong(bc.getRegionId())))
                .map(bc -> {
                    TreeSelect baseCrossNode = new TreeSelect();
                    baseCrossNode.setId(Long.parseLong(bc.getID()));
                    baseCrossNode.setLabel(bc.getCrossName());
                    baseCrossNode.setChildren(new ArrayList<>());
                    TreeSelect matchedNode = nodeMap.get(Long.parseLong(bc.getRegionId()));
                    matchedNode.getChildren().add(baseCrossNode);
                    return baseCrossNode;
                })
                .collect(Collectors.toList());
        return baseCrossNodes;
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
     * 批量删除路口信息
     *
     * @param IDs 需要删除的路口信息主键
     * @return 结果
     */
    @Override
    public int deleteBaseCrossesByIDs(String[] IDs)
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
    public int deleteBaseCrossesByID(String ID)
    {
        return baseCrossesMapper.deleteBaseCrossesByID(ID);
    }
}
