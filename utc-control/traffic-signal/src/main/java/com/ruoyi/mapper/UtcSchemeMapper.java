package com.ruoyi.mapper;

import java.util.List;
import com.ruoyi.domain.UtcScheme;

/**
 * 配时方案Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface UtcSchemeMapper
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
     * 根据路口id获取配时方案信息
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
     * 删除配时方案
     *
     * @param ID 配时方案主键
     * @return 结果
     */
    public int deleteUtcSchemeByID(Long ID);

    /**
     * 批量删除配时方案
     *
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUtcSchemeByIDs(Long[] IDs);
}
