package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.EmsTsControlerTypes;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface IEmsTsControlerTypesService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public EmsTsControlerTypes selectEmsTsControlerTypesByID(Long ID);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param emsTsControlerTypes 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<EmsTsControlerTypes> selectEmsTsControlerTypesList(EmsTsControlerTypes emsTsControlerTypes);

    /**
     * 新增【请填写功能名称】
     * 
     * @param emsTsControlerTypes 【请填写功能名称】
     * @return 结果
     */
    public int insertEmsTsControlerTypes(EmsTsControlerTypes emsTsControlerTypes);

    /**
     * 修改【请填写功能名称】
     * 
     * @param emsTsControlerTypes 【请填写功能名称】
     * @return 结果
     */
    public int updateEmsTsControlerTypes(EmsTsControlerTypes emsTsControlerTypes);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteEmsTsControlerTypesByIDs(Long[] IDs);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteEmsTsControlerTypesByID(Long ID);
}
