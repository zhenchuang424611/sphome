package com.ruoyi.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.EmsTsControlerTypesMapper;
import com.ruoyi.domain.EmsTsControlerTypes;
import com.ruoyi.service.IEmsTsControlerTypesService;

/**
 * 信号机类型编码Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class EmsTsControlerTypesServiceImpl implements IEmsTsControlerTypesService
{
    @Autowired
    private EmsTsControlerTypesMapper emsTsControlerTypesMapper;

    /**
     * 查询信号机类型编码
     *
     * @param ID 信号机类型编码主键
     * @return 信号机类型编码
     */
    @Override
    public EmsTsControlerTypes selectEmsTsControlerTypesByID(Long ID)
    {
        return emsTsControlerTypesMapper.selectEmsTsControlerTypesByID(ID);
    }

    /**
     * 查询信号机类型编码列表
     *
     * @param emsTsControlerTypes 信号机类型编码
     * @return 信号机类型编码
     */
    @Override
    public List<EmsTsControlerTypes> selectEmsTsControlerTypesList(EmsTsControlerTypes emsTsControlerTypes)
    {
        return emsTsControlerTypesMapper.selectEmsTsControlerTypesList(emsTsControlerTypes);
    }

    /**
     * 新增信号机类型编码
     *
     * @param emsTsControlerTypes 信号机类型编码
     * @return 结果
     */
    @Override
    public int insertEmsTsControlerTypes(EmsTsControlerTypes emsTsControlerTypes)
    {
        return emsTsControlerTypesMapper.insertEmsTsControlerTypes(emsTsControlerTypes);
    }

    /**
     * 修改信号机类型编码
     *
     * @param emsTsControlerTypes 信号机类型编码
     * @return 结果
     */
    @Override
    public int updateEmsTsControlerTypes(EmsTsControlerTypes emsTsControlerTypes)
    {
        return emsTsControlerTypesMapper.updateEmsTsControlerTypes(emsTsControlerTypes);
    }

    /**
     * 批量删除信号机类型编码
     *
     * @param IDs 需要删除的信号机类型编码主键
     * @return 结果
     */
    @Override
    public int deleteEmsTsControlerTypesByIDs(Long[] IDs)
    {
        return emsTsControlerTypesMapper.deleteEmsTsControlerTypesByIDs(IDs);
    }

    /**
     * 删除信号机类型编码信息
     *
     * @param ID 信号机类型编码主键
     * @return 结果
     */
    @Override
    public int deleteEmsTsControlerTypesByID(Long ID)
    {
        return emsTsControlerTypesMapper.deleteEmsTsControlerTypesByID(ID);
    }
}
