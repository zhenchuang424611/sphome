package com.ruoyi.mapper;

import java.util.List;
import com.ruoyi.domain.BaseLanes;

/**
 * 车道Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface BaseLanesMapper
{
    /**
     * 查询车道
     *
     * @param ID 车道主键
     * @return 车道
     */
    public BaseLanes selectBaseLanesByID(Long ID);

    /**
     * 查询车道列表
     *
     * @param baseLanes 车道
     * @return 车道集合
     */
    public List<BaseLanes> selectBaseLanesList(BaseLanes baseLanes);

    /**
     * 根据分支id获取车道信息
     */
    public List<BaseLanes> getLanesByBranchId(Long branchId);

    /**
     * 新增车道
     *
     * @param baseLanes 车道
     * @return 结果
     */
    public int insertBaseLanes(BaseLanes baseLanes);

    /**
     * 修改车道
     *
     * @param baseLanes 车道
     * @return 结果
     */
    public int updateBaseLanes(BaseLanes baseLanes);

    /**
     * 删除车道
     *
     * @param ID 车道主键
     * @return 结果
     */
    public int deleteBaseLanesByID(Long ID);

    /**
     * 批量删除车道
     *
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBaseLanesByIDs(Long[] IDs);

    /**
     * 根据路口id删除车道数据
     */
    public int deleteLanesByCrossId(String crossId);


}
