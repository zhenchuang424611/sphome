package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BaseLanesMapper;
import com.ruoyi.system.domain.BaseLanes;
import com.ruoyi.system.service.IBaseLanesService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class BaseLanesServiceImpl implements IBaseLanesService 
{
    @Autowired
    private BaseLanesMapper baseLanesMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public BaseLanes selectBaseLanesByID(Long ID)
    {
        return baseLanesMapper.selectBaseLanesByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param baseLanes 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<BaseLanes> selectBaseLanesList(BaseLanes baseLanes)
    {
        return baseLanesMapper.selectBaseLanesList(baseLanes);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param baseLanes 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertBaseLanes(BaseLanes baseLanes)
    {
        return baseLanesMapper.insertBaseLanes(baseLanes);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param baseLanes 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateBaseLanes(BaseLanes baseLanes)
    {
        baseLanes.setUpdateTime(DateUtils.getNowDate());
        return baseLanesMapper.updateBaseLanes(baseLanes);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteBaseLanesByIDs(Long[] IDs)
    {
        return baseLanesMapper.deleteBaseLanesByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteBaseLanesByID(Long ID)
    {
        return baseLanesMapper.deleteBaseLanesByID(ID);
    }
}
