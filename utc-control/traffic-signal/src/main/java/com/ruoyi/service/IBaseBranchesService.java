package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.BaseBranches;

/**
 * 分支信息Service接口
 *
 * @author ruoyi
 * @date 2024-06-24
 */
public interface IBaseBranchesService
{
    /**
     * 查询分支信息
     *
     * @param ID 分支信息主键
     * @return 分支信息
     */
    public BaseBranches selectBaseBranchesByID(Long ID);

    /**
     * 查询分支信息列表
     *
     * @param baseBranches 分支信息
     * @return 分支信息集合
     */
    public List<BaseBranches> selectBaseBranchesList(BaseBranches baseBranches);

    /**
     * 查询当前路口有多少分支
     */
    public List<BaseBranches> selectBaseBranchesByCrossId(String crossId);

    /**
     * 新增分支信息
     *
     * @param baseBranches 分支信息
     * @return 结果
     */
    public int insertBaseBranches(BaseBranches baseBranches);

    /**
     * 修改分支信息
     *
     * @param baseBranches 分支信息
     * @return 结果
     */
    public int updateBaseBranches(BaseBranches baseBranches);

    /**
     * 批量删除分支信息
     *
     * @param IDs 需要删除的分支信息主键集合
     * @return 结果
     */
    public int deleteBaseBranchesByIDs(Long[] IDs);

    /**
     * 删除分支信息信息
     *
     * @param ID 分支信息主键
     * @return 结果
     */
    public int deleteBaseBranchesByID(Long ID);

    /**
     * 根据路口id删除分支
     */
    public int deleteBranchByCrossId(String crossId);

    /**
     * 根据起点路口ID和终点路口ID删除分支信息
     */
    public int deleteBaseBranchByCrossIds(String crossId, String desCrossId);

}
