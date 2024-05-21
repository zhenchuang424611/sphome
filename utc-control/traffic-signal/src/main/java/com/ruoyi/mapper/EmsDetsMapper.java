package com.ruoyi.mapper;

import java.util.List;
import com.ruoyi.domain.EmsDets;

/**
 * 检测器Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface EmsDetsMapper
{
    /**
     * 查询检测器
     *
     * @param ID 检测器主键
     * @return 检测器
     */
    public EmsDets selectEmsDetsByID(Long ID);

    /**
     * 查询检测器列表
     *
     * @param emsDets 检测器
     * @return 检测器集合
     */
    public List<EmsDets> selectEmsDetsList(EmsDets emsDets);

    /**
     * 新增检测器
     *
     * @param emsDets 检测器
     * @return 结果
     */
    public int insertEmsDets(EmsDets emsDets);

    /**
     * 修改检测器
     *
     * @param emsDets 检测器
     * @return 结果
     */
    public int updateEmsDets(EmsDets emsDets);

    /**
     * 删除检测器
     *
     * @param ID 检测器主键
     * @return 结果
     */
    public int deleteEmsDetsByID(Long ID);

    /**
     * 批量删除检测器
     *
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEmsDetsByIDs(Long[] IDs);
}
