package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.BaseLanes;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface BaseLanesMapper 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public BaseLanes selectBaseLanesByID(Long ID);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param baseLanes 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<BaseLanes> selectBaseLanesList(BaseLanes baseLanes);

    /**
     * 新增【请填写功能名称】
     * 
     * @param baseLanes 【请填写功能名称】
     * @return 结果
     */
    public int insertBaseLanes(BaseLanes baseLanes);

    /**
     * 修改【请填写功能名称】
     * 
     * @param baseLanes 【请填写功能名称】
     * @return 结果
     */
    public int updateBaseLanes(BaseLanes baseLanes);

    /**
     * 删除【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteBaseLanesByID(Long ID);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBaseLanesByIDs(Long[] IDs);
}
