package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.BaseCrossBranch;

/**
 * 路网信息Service接口
 *
 * @author ruoyi
 * @date 2024-07-02
 */
public interface IBaseCrossBranchService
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
     * 批量删除路网信息
     *
     * @param crossId1s 需要删除的路网信息主键集合
     * @return 结果
     */
    public int deleteBaseCrossBranchByCrossId1s(String[] crossId1s);

    /**
     * 删除路网信息信息
     *
     * @param crossId1 路网信息主键
     * @return 结果
     */
    public int deleteBaseCrossBranchByCrossId1(String crossId1);

    /**
     * 删除路网信息
     */
    public int deleteByTwoId(String crossId1, String crossId2);
}
