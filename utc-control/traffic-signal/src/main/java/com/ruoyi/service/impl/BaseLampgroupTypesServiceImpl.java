package com.ruoyi.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.BaseLampgroupTypesMapper;
import com.ruoyi.domain.BaseLampgroupTypes;
import com.ruoyi.service.IBaseLampgroupTypesService;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class BaseLampgroupTypesServiceImpl implements IBaseLampgroupTypesService
{
    @Autowired
    private BaseLampgroupTypesMapper baseLampgroupTypesMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public BaseLampgroupTypes selectBaseLampgroupTypesByID(Long ID)
    {
        return baseLampgroupTypesMapper.selectBaseLampgroupTypesByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param baseLampgroupTypes 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<BaseLampgroupTypes> selectBaseLampgroupTypesList(BaseLampgroupTypes baseLampgroupTypes)
    {
        return baseLampgroupTypesMapper.selectBaseLampgroupTypesList(baseLampgroupTypes);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param baseLampgroupTypes 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertBaseLampgroupTypes(BaseLampgroupTypes baseLampgroupTypes)
    {
        System.out.println(baseLampgroupTypes);
        return baseLampgroupTypesMapper.insertBaseLampgroupTypes(baseLampgroupTypes);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param baseLampgroupTypes 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateBaseLampgroupTypes(BaseLampgroupTypes baseLampgroupTypes)
    {
        return baseLampgroupTypesMapper.updateBaseLampgroupTypes(baseLampgroupTypes);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteBaseLampgroupTypesByIDs(Long[] IDs)
    {
        return baseLampgroupTypesMapper.deleteBaseLampgroupTypesByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteBaseLampgroupTypesByID(Long ID)
    {
        return baseLampgroupTypesMapper.deleteBaseLampgroupTypesByID(ID);
    }
}
