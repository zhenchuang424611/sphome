package com.ruoyi.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.domain.GreenwaveDetail;
import io.lettuce.core.dynamic.annotation.Param;

/**
 * 【请填写功能名称】Mapper接口
 *
 * @author ruoyi
 * @date 2024-08-21
 */
public interface GreenwaveDetailMapper
{
    /**
     * 查询【请填写功能名称】
     *
     * @param greenwaveId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public List<GreenwaveDetail> selectGreenwaveDetailByGreenwaveId(Long greenwaveId);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param greenwaveDetail 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<GreenwaveDetail> selectGreenwaveDetailList(GreenwaveDetail greenwaveDetail);

    /**
     * 新增【请填写功能名称】
     *
     * @param greenwaveDetail 【请填写功能名称】
     * @return 结果
     */
    public int insertGreenwaveDetail(GreenwaveDetail greenwaveDetail);

    /**
     * 修改【请填写功能名称】
     *
     * @param greenwaveDetail 【请填写功能名称】
     * @return 结果
     */
    public int updateGreenwaveDetail(GreenwaveDetail greenwaveDetail);

    /**
     * 删除【请填写功能名称】
     *
     * @param greenwaveId 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteGreenwaveDetailByGreenwaveId(Long greenwaveId);

    /**
     * 根据greenwaveId和crossId删除detail
     */
    public int deleteGreenwaveDetailByGreenwaveIdAndCrossId(@Param("params")Map<String, Long> params);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param greenwaveIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGreenwaveDetailByGreenwaveIds(Long[] greenwaveIds);
}
