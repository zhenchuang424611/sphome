package com.ruoyi.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.domain.BaseBranches;
import io.lettuce.core.dynamic.annotation.Param;

/**
 * 分支信息Mapper接口
 *
 * @author ruoyi
 * @date 2024-06-24
 */
public interface BaseBranchesMapper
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
     * 查询当前路口分支序号最大值
     */
    public Long selectMaxBranchOrderByCrossId(String crossId);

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
     * 删除分支信息
     *
     * @param ID 分支信息主键
     * @return 结果
     */
    public int deleteBaseBranchesByID(Long ID);

    /**
     * 批量删除分支信息
     *
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBaseBranchesByIDs(Long[] IDs);

    /**
     * 根据路口id删除分支
     */
    public int deleteBranchByCrossId(String crossId);

    public int deleteBaseBranchByCrossIds(@Param("params")Map<String, String> params);
}
