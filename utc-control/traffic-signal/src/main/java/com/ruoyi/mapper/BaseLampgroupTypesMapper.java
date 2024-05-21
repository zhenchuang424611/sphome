package com.ruoyi.mapper;

import java.util.List;
import com.ruoyi.domain.BaseLampgroupTypes;

/**
 * 灯组类型Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface BaseLampgroupTypesMapper
{
    /**
     * 查询灯组类型
     *
     * @param ID 灯组类型主键
     * @return 灯组类型
     */
    public BaseLampgroupTypes selectBaseLampgroupTypesByID(Long ID);

    /**
     * 查询灯组类型列表
     *
     * @param baseLampgroupTypes 灯组类型
     * @return 灯组类型集合
     */
    public List<BaseLampgroupTypes> selectBaseLampgroupTypesList(BaseLampgroupTypes baseLampgroupTypes);

    /**
     * 新增灯组类型
     *
     * @param baseLampgroupTypes 灯组类型
     * @return 结果
     */
    public int insertBaseLampgroupTypes(BaseLampgroupTypes baseLampgroupTypes);

    /**
     * 修改灯组类型
     *
     * @param baseLampgroupTypes 灯组类型
     * @return 结果
     */
    public int updateBaseLampgroupTypes(BaseLampgroupTypes baseLampgroupTypes);

    /**
     * 删除灯组类型
     *
     * @param ID 灯组类型主键
     * @return 结果
     */
    public int deleteBaseLampgroupTypesByID(Long ID);

    /**
     * 批量删除灯组类型
     *
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBaseLampgroupTypesByIDs(Long[] IDs);
}
