package com.ruoyi.service;

import com.ruoyi.common.core.domain.TreeSelect;
import com.ruoyi.domain.BaseCrosses;
import com.ruoyi.domain.BaseCrossesDto;
import sun.reflect.generics.tree.Tree;

import java.util.List;
import java.util.Map;


/**
 * 路口信息Service接口
 *
 * @author ruoyi
 * @date 2024-05-14
 */
public interface IBaseCrossesService
{
    /**
     * 查询路口信息
     *
     * @param ID 路口信息主键
     * @return 路口信息
     */
    public BaseCrosses selectBaseCrossesByID(Long ID);

    /**
     * 根据路口名查询路口信息
     */
    public List<BaseCrosses> selectBaseCrossesByCrossName(String crossName);

    /**
     * 查询路口信息列表
     *
     * @param baseCrosses 路口信息
     * @return 路口信息集合
     */
    public List<BaseCrosses> selectBaseCrossesList(BaseCrosses baseCrosses);

    /**
     * 查询路口表单列表
     */
    public List<BaseCrosses> selectBaseCrossesFormList(BaseCrosses baseCrosses);

    /**
     * 查询路口-部门树结构信息
     *
     * @param baseCross 路口信息
     * @param deptsTree 部门树结构信息
     * @return 路口-部门树结构信息
     */
    public List<TreeSelect> selectBaseCrossTreeList(BaseCrosses baseCross, List<TreeSelect> deptsTree);

    /**
     * 根据路口id获取所有关联的详细信息：路口、分支、车道、灯组
     */
    public BaseCrossesDto selectBaseCrossDtoById(Long crossId);

    /**
     * 根据信号机IP查询路口ID
     */
    public BaseCrosses selectCrossIdBySignalIp(String signalIp);

    /**
     * 新增路口信息
     *
     * @param baseCrosses 路口信息
     * @return 结果
     */
    public int insertBaseCrosses(BaseCrosses baseCrosses);

    /**
     * 修改路口信息
     *
     * @param baseCrosses 路口信息
     * @return 结果
     */
    public int updateBaseCrosses(BaseCrosses baseCrosses);

    /**
     * 修改路口的信号机ID为空
     */
    public int deleteTsControlerId(BaseCrosses baseCrosses);

    /**
     * 批量删除路口信息
     *
     * @param IDs 需要删除的路口信息主键集合
     * @return 结果
     */
    public int deleteBaseCrossesByIDs(Long[] IDs);

    /**
     * 删除路口信息信息
     *
     * @param ID 路口信息主键
     * @return 结果
     */
    public int deleteBaseCrossesByID(Long ID);
}
