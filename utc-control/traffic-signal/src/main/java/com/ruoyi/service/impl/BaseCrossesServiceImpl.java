package com.ruoyi.service.impl;

import java.util.List;

import com.ruoyi.domain.BaseCrosses;
import com.ruoyi.mapper.BaseCrossesMapper;
import com.ruoyi.service.IBaseCrossesService;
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
