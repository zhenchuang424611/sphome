package com.ruoyi.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.BaseLanesMapper;
import com.ruoyi.domain.BaseLanes;
import com.ruoyi.service.IBaseLanesService;

/**
 * 车道Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class BaseLanesServiceImpl implements IBaseLanesService
{
    @Autowired
    private BaseLanesMapper baseLanesMapper;

    /**
     * 查询车道
     *
     * @param ID 车道主键
     * @return 车道
     */
    @Override
    public BaseLanes selectBaseLanesByID(Long ID)
    {
        return baseLanesMapper.selectBaseLanesByID(ID);
    }

    /**
     * 查询车道列表
     *
     * @param baseLanes 车道
     * @return 车道
     */
    @Override
    public List<BaseLanes> selectBaseLanesList(BaseLanes baseLanes)
    {
        return baseLanesMapper.selectBaseLanesList(baseLanes);
    }

    /**
     * 新增车道
     *
     * @param baseLanes 车道
     * @return 结果
     */
    @Override
    public int insertBaseLanes(BaseLanes baseLanes)
    {
        return baseLanesMapper.insertBaseLanes(baseLanes);
    }

    /**
     * 修改车道
     *
     * @param baseLanes 车道
     * @return 结果
     */
    @Override
    public int updateBaseLanes(BaseLanes baseLanes)
    {
        baseLanes.setUpdateTime(DateUtils.getNowDate());
        return baseLanesMapper.updateBaseLanes(baseLanes);
    }

    /**
     * 批量删除车道
     *
     * @param IDs 需要删除的车道主键
     * @return 结果
     */
    @Override
    public int deleteBaseLanesByIDs(Long[] IDs)
    {
        return baseLanesMapper.deleteBaseLanesByIDs(IDs);
    }

    /**
     * 删除车道信息
     *
     * @param ID 车道主键
     * @return 结果
     */
    @Override
    public int deleteBaseLanesByID(Long ID)
    {
        return baseLanesMapper.deleteBaseLanesByID(ID);
    }

    /**
     * 根据路口id删除车道数据
     */
    @Override
    public int deleteLanesByCrossId(String crossId) {
        return baseLanesMapper.deleteLanesByCrossId(crossId);
    }


    /**
     * 根据分支id获取车道信息
     */
    @Override
    public List<BaseLanes> getLanesByBranchId(Long branchId){
        return baseLanesMapper.getLanesByBranchId(branchId);
    }
}
