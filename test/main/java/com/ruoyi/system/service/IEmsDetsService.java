package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.EmsDets;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface IEmsDetsService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public EmsDets selectEmsDetsByID(String ID);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param emsDets 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<EmsDets> selectEmsDetsList(EmsDets emsDets);

    /**
     * 新增【请填写功能名称】
     * 
     * @param emsDets 【请填写功能名称】
     * @return 结果
     */
    public int insertEmsDets(EmsDets emsDets);

    /**
     * 修改【请填写功能名称】
     * 
     * @param emsDets 【请填写功能名称】
     * @return 结果
     */
    public int updateEmsDets(EmsDets emsDets);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteEmsDetsByIDs(String[] IDs);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteEmsDetsByID(String ID);
}
