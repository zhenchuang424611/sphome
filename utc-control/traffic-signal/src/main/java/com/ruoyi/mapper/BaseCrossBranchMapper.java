package com.ruoyi.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.domain.BaseCrossBranch;
import io.lettuce.core.dynamic.annotation.Param;

/**
 * 路网信息Mapper接口
 *
 * @author ruoyi
 * @date 2024-07-02
 */
public interface BaseCrossBranchMapper
{
    /**
     * 查询路网信息
     *
     * @param crossId1 路网信息主键
     * @return 路网信息
     */
    public BaseCrossBranch selectBaseCrossBranchByCrossId1(String crossId1);

    /**
     * 查询路网信息列表
     *
     * @param baseCrossBranch 路网信息
     * @return 路网信息集合
     */
    public List<BaseCrossBranch> selectBaseCrossBranchList(BaseCrossBranch baseCrossBranch);

    /**
     * 查询crossId出现在cross_id1和cross_id2的所有BaseCrossBranch
     */
    public List<BaseCrossBranch> selectBaseCrossBranchByCrossId(String crossId);

    /**
     * 新增路网信息
     *
     * @param baseCrossBranch 路网信息
     * @return 结果
     */
    public int insertBaseCrossBranch(BaseCrossBranch baseCrossBranch);

    /**
     * 修改路网信息
     *
     * @param baseCrossBranch 路网信息
     * @return 结果
     */
    public int updateBaseCrossBranch(BaseCrossBranch baseCrossBranch);

    /**
     * 删除路网信息
     *
     * @param crossId1 路网信息主键
     * @return 结果
     */
    public int deleteBaseCrossBranchByCrossId1(String crossId1);

    /**
     * 批量删除路网信息
     *
     * @param crossId1s 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBaseCrossBranchByCrossId1s(String[] crossId1s);

    /**
     * 删除路网
     */
    public int deleteByTwoId(@Param("param") Map<String, String> params);
}
