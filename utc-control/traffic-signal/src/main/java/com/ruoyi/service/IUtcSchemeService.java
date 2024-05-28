package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.UtcScheme;

/**
 * 配时方案Service接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface IUtcSchemeService
{
    /**
     * 查询配时方案
     *
     * @param ID 配时方案主键
     * @return 配时方案
     */
    public UtcScheme selectUtcSchemeByID(Long ID);

    /**
     * 查询配时方案列表
     *
     * @param utcScheme 配时方案
     * @return 配时方案集合
     */
    public List<UtcScheme> selectUtcSchemeList(UtcScheme utcScheme);

    /**
     * 根据路口id获取配时方案
     */
    public List<UtcScheme> selectUtcSchemesByCrossId(Long crossId);

    /**
     * 新增配时方案
     *
     * @param utcScheme 配时方案
     * @return 结果
     */
    public int insertUtcScheme(UtcScheme utcScheme);

    /**
     * 修改配时方案
     *
     * @param utcScheme 配时方案
     * @return 结果
     */
    public int updateUtcScheme(UtcScheme utcScheme);

    /**
     * 批量删除配时方案
     *
     * @param IDs 需要删除的配时方案主键集合
     * @return 结果
     */
    public int deleteUtcSchemeByIDs(Long[] IDs);

    /**
     * 删除配时方案信息
     *
     * @param ID 配时方案主键
     * @return 结果
     */
    public int deleteUtcSchemeByID(Long ID);
}
