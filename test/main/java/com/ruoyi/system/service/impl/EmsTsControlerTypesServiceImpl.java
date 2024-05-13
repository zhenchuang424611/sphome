package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.EmsTsControlerTypesMapper;
import com.ruoyi.system.domain.EmsTsControlerTypes;
import com.ruoyi.system.service.IEmsTsControlerTypesService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class EmsTsControlerTypesServiceImpl implements IEmsTsControlerTypesService 
{
    @Autowired
    private EmsTsControlerTypesMapper emsTsControlerTypesMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public EmsTsControlerTypes selectEmsTsControlerTypesByID(Long ID)
    {
        return emsTsControlerTypesMapper.selectEmsTsControlerTypesByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param emsTsControlerTypes 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<EmsTsControlerTypes> selectEmsTsControlerTypesList(EmsTsControlerTypes emsTsControlerTypes)
    {
        return emsTsControlerTypesMapper.selectEmsTsControlerTypesList(emsTsControlerTypes);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param emsTsControlerTypes 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertEmsTsControlerTypes(EmsTsControlerTypes emsTsControlerTypes)
    {
        return emsTsControlerTypesMapper.insertEmsTsControlerTypes(emsTsControlerTypes);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param emsTsControlerTypes 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateEmsTsControlerTypes(EmsTsControlerTypes emsTsControlerTypes)
    {
        return emsTsControlerTypesMapper.updateEmsTsControlerTypes(emsTsControlerTypes);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteEmsTsControlerTypesByIDs(Long[] IDs)
    {
        return emsTsControlerTypesMapper.deleteEmsTsControlerTypesByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteEmsTsControlerTypesByID(Long ID)
    {
        return emsTsControlerTypesMapper.deleteEmsTsControlerTypesByID(ID);
    }
}
