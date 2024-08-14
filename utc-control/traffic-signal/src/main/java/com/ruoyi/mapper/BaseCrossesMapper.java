package com.ruoyi.mapper;

import com.ruoyi.domain.BaseCrosses;

import java.util.List;

/**
 * 路口信息Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-14
 */
public interface BaseCrossesMapper
{
    /**
     * 查询路口信息
     *
     * @param ID 路口信息主键
     * @return 路口信息
     */
    public BaseCrosses selectBaseCrossesByID(Long ID);

    /**
     * 根据区域id获取管辖的路口
     */
    public List<BaseCrosses> selectBaseCrossesByAreaId(Long areaId);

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
     * 根据信号机IP查找路口id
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
     * 删除路口信息
     *
     * @param ID 路口信息主键
     * @return 结果
     */
    public int deleteBaseCrossesByID(Long ID);

    /**
     * 批量删除路口信息
     *
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBaseCrossesByIDs(Long[] IDs);
}
