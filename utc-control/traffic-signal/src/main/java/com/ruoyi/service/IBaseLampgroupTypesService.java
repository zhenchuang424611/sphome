package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.BaseLampgroupTypes;

/**
 * 灯组类型编码Service接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface IBaseLampgroupTypesService
{
    /**
     * 查询灯组类型编码
     *
     * @param ID 灯组类型编码主键
     * @return 灯组类型编码
     */
    public BaseLampgroupTypes selectBaseLampgroupTypesByID(Long ID);

    /**
     * 查询灯组类型编码列表
     *
     * @param baseLampgroupTypes 灯组类型编码
     * @return 灯组类型编码集合
     */
    public List<BaseLampgroupTypes> selectBaseLampgroupTypesList(BaseLampgroupTypes baseLampgroupTypes);

    /**
     * 新增灯组类型编码
     *
     * @param baseLampgroupTypes 灯组类型编码
     * @return 结果
     */
    public int insertBaseLampgroupTypes(BaseLampgroupTypes baseLampgroupTypes);

    /**
     * 修改灯组类型编码
     *
     * @param baseLampgroupTypes 灯组类型编码
     * @return 结果
     */
    public int updateBaseLampgroupTypes(BaseLampgroupTypes baseLampgroupTypes);

    /**
     * 批量删除灯组类型编码
     *
     * @param IDs 需要删除的灯组类型编码主键集合
     * @return 结果
     */
    public int deleteBaseLampgroupTypesByIDs(Long[] IDs);

    /**
     * 删除灯组类型编码信息
     *
     * @param ID 灯组类型编码主键
     * @return 结果
     */
    public int deleteBaseLampgroupTypesByID(Long ID);
}
