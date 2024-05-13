package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.EmsTsControlers;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface EmsTsControlersMapper 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public EmsTsControlers selectEmsTsControlersByID(String ID);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param emsTsControlers 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<EmsTsControlers> selectEmsTsControlersList(EmsTsControlers emsTsControlers);

    /**
     * 新增【请填写功能名称】
     * 
     * @param emsTsControlers 【请填写功能名称】
     * @return 结果
     */
    public int insertEmsTsControlers(EmsTsControlers emsTsControlers);

    /**
     * 修改【请填写功能名称】
     * 
     * @param emsTsControlers 【请填写功能名称】
     * @return 结果
     */
    public int updateEmsTsControlers(EmsTsControlers emsTsControlers);

    /**
     * 删除【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteEmsTsControlersByID(String ID);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEmsTsControlersByIDs(String[] IDs);
}
