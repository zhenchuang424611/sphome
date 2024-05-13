package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.EmsTsControlersMapper;
import com.ruoyi.system.domain.EmsTsControlers;
import com.ruoyi.system.service.IEmsTsControlersService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class EmsTsControlersServiceImpl implements IEmsTsControlersService 
{
    @Autowired
    private EmsTsControlersMapper emsTsControlersMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public EmsTsControlers selectEmsTsControlersByID(String ID)
    {
        return emsTsControlersMapper.selectEmsTsControlersByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param emsTsControlers 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<EmsTsControlers> selectEmsTsControlersList(EmsTsControlers emsTsControlers)
    {
        return emsTsControlersMapper.selectEmsTsControlersList(emsTsControlers);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param emsTsControlers 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertEmsTsControlers(EmsTsControlers emsTsControlers)
    {
        return emsTsControlersMapper.insertEmsTsControlers(emsTsControlers);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param emsTsControlers 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateEmsTsControlers(EmsTsControlers emsTsControlers)
    {
        emsTsControlers.setUpdateTime(DateUtils.getNowDate());
        return emsTsControlersMapper.updateEmsTsControlers(emsTsControlers);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteEmsTsControlersByIDs(String[] IDs)
    {
        return emsTsControlersMapper.deleteEmsTsControlersByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteEmsTsControlersByID(String ID)
    {
        return emsTsControlersMapper.deleteEmsTsControlersByID(ID);
    }
}
