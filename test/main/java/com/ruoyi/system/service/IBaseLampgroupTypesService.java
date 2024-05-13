package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.BaseLampgroupTypes;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface IBaseLampgroupTypesService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public BaseLampgroupTypes selectBaseLampgroupTypesByID(Long ID);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param baseLampgroupTypes 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<BaseLampgroupTypes> selectBaseLampgroupTypesList(BaseLampgroupTypes baseLampgroupTypes);

    /**
     * 新增【请填写功能名称】
     * 
     * @param baseLampgroupTypes 【请填写功能名称】
     * @return 结果
     */
    public int insertBaseLampgroupTypes(BaseLampgroupTypes baseLampgroupTypes);

    /**
     * 修改【请填写功能名称】
     * 
     * @param baseLampgroupTypes 【请填写功能名称】
     * @return 结果
     */
    public int updateBaseLampgroupTypes(BaseLampgroupTypes baseLampgroupTypes);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteBaseLampgroupTypesByIDs(Long[] IDs);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteBaseLampgroupTypesByID(Long ID);
}
