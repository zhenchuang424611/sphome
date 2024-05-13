package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BaseCrossesMapper;
import com.ruoyi.system.domain.BaseCrosses;
import com.ruoyi.system.service.IBaseCrossesService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class BaseCrossesServiceImpl implements IBaseCrossesService 
{
    @Autowired
    private BaseCrossesMapper baseCrossesMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public BaseCrosses selectBaseCrossesByID(String ID)
    {
        return baseCrossesMapper.selectBaseCrossesByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param baseCrosses 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<BaseCrosses> selectBaseCrossesList(BaseCrosses baseCrosses)
    {
        return baseCrossesMapper.selectBaseCrossesList(baseCrosses);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param baseCrosses 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertBaseCrosses(BaseCrosses baseCrosses)
    {
        return baseCrossesMapper.insertBaseCrosses(baseCrosses);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param baseCrosses 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateBaseCrosses(BaseCrosses baseCrosses)
    {
        return baseCrossesMapper.updateBaseCrosses(baseCrosses);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteBaseCrossesByIDs(String[] IDs)
    {
        return baseCrossesMapper.deleteBaseCrossesByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteBaseCrossesByID(String ID)
    {
        return baseCrossesMapper.deleteBaseCrossesByID(ID);
    }
}
