package com.ruoyi.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.BaseLampgroupTypesMapper;
import com.ruoyi.domain.BaseLampgroupTypes;
import com.ruoyi.service.IBaseLampgroupTypesService;

/**
 * 相位灯组类型编码Service业务层处理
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
     * 查询相位灯组类型编码
     *
     * @param ID 相位灯组类型编码主键
     * @return 相位灯组类型编码
     */
    @Override
    public BaseLampgroupTypes selectBaseLampgroupTypesByID(Long ID)
    {
        return baseLampgroupTypesMapper.selectBaseLampgroupTypesByID(ID);
    }

    /**
     * 查询相位灯组类型编码列表
     *
     * @param baseLampgroupTypes 相位灯组类型编码
     * @return 相位灯组类型编码
     */
    @Override
    public List<BaseLampgroupTypes> selectBaseLampgroupTypesList(BaseLampgroupTypes baseLampgroupTypes)
    {
        return baseLampgroupTypesMapper.selectBaseLampgroupTypesList(baseLampgroupTypes);
    }

    /**
     * 新增相位灯组类型编码
     *
     * @param baseLampgroupTypes 相位灯组类型编码
     * @return 结果
     */
    @Override
    public int insertBaseLampgroupTypes(BaseLampgroupTypes baseLampgroupTypes)
    {
        System.out.println(baseLampgroupTypes);
        return baseLampgroupTypesMapper.insertBaseLampgroupTypes(baseLampgroupTypes);
    }

    /**
     * 修改相位灯组类型编码
     *
     * @param baseLampgroupTypes 相位灯组类型编码
     * @return 结果
     */
    @Override
    public int updateBaseLampgroupTypes(BaseLampgroupTypes baseLampgroupTypes)
    {
        return baseLampgroupTypesMapper.updateBaseLampgroupTypes(baseLampgroupTypes);
    }

    /**
     * 批量删除相位灯组类型编码
     *
     * @param IDs 需要删除的相位灯组类型编码主键
     * @return 结果
     */
    @Override
    public int deleteBaseLampgroupTypesByIDs(Long[] IDs)
    {
        return baseLampgroupTypesMapper.deleteBaseLampgroupTypesByIDs(IDs);
    }

    /**
     * 删除相位灯组类型编码信息
     *
     * @param ID 相位灯组类型编码主键
     * @return 结果
     */
    @Override
    public int deleteBaseLampgroupTypesByID(Long ID)
    {
        return baseLampgroupTypesMapper.deleteBaseLampgroupTypesByID(ID);
    }
}
