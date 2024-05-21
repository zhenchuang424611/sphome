package com.ruoyi.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.domain.UtcPhaseLampgroup;
import io.lettuce.core.dynamic.annotation.Param;

/**
 * 相位灯组关系Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface UtcPhaseLampgroupMapper
{
    /**
     * 查询相位灯组关系
     *
     * @param lampgroupId 相位灯组关系主键
     * @return 相位灯组关系
     */
    public UtcPhaseLampgroup selectUtcPhaseLampgroupByLampgroupId(Long lampgroupId);

    /**
     * 查询相位灯组关系列表
     *
     * @param utcPhaseLampgroup 相位灯组关系
     * @return 相位灯组关系集合
     */
    public List<UtcPhaseLampgroup> selectUtcPhaseLampgroupList(UtcPhaseLampgroup utcPhaseLampgroup);

    /**
     * 新增相位灯组关系
     *
     * @param utcPhaseLampgroup 相位灯组关系
     * @return 结果
     */
    public int insertUtcPhaseLampgroup(UtcPhaseLampgroup utcPhaseLampgroup);

    /**
     * 修改相位灯组关系
     *
     * @param utcPhaseLampgroup 相位灯组关系
     * @return 结果
     */
    public int updateUtcPhaseLampgroup(UtcPhaseLampgroup utcPhaseLampgroup);

    /**
     * 删除相位灯组关系
     *
     * @param lampgroupId 相位灯组关系主键
     * @return 结果
     */
    public int deleteUtcPhaseLampgroupByLampgroupId(Long lampgroupId);

    /**
     * 批量删除相位灯组关系
     *
     * @param lampgroupIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUtcPhaseLampgroupByLampgroupIds(Long[] lampgroupIds);

    /**
     * 根据灯组id和相位id删除相位灯组关系数据
     */
    public int deleteUtcPhaseLampgroupByLampgroupIdAndPhaseId(@Param("params")Map<String, Long> params);
}
