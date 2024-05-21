package com.ruoyi.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.domain.UtcLaneLampgroup;
import io.lettuce.core.dynamic.annotation.Param;

/**
 * 车道灯组Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface UtcLaneLampgroupMapper
{
    /**
     * 查询车道灯组
     *
     * @param lampId 车道灯组主键
     * @return 车道灯组
     */
    public UtcLaneLampgroup selectUtcLaneLampgroupByLampId(Long lampId);

    /**
     * 查询车道灯组列表
     *
     * @param utcLaneLampgroup 车道灯组
     * @return 车道灯组集合
     */
    public List<UtcLaneLampgroup> selectUtcLaneLampgroupList(UtcLaneLampgroup utcLaneLampgroup);

    /**
     * 新增车道灯组
     *
     * @param utcLaneLampgroup 车道灯组
     * @return 结果
     */
    public int insertUtcLaneLampgroup(UtcLaneLampgroup utcLaneLampgroup);

    /**
     * 修改车道灯组
     *
     * @param utcLaneLampgroup 车道灯组
     * @return 结果
     */
    public int updateUtcLaneLampgroup(UtcLaneLampgroup utcLaneLampgroup);

    /**
     * 删除车道灯组
     *
     * @param lampId 车道灯组主键
     * @return 结果
     */
    public int deleteUtcLaneLampgroupByLampId(Long lampId);

    /**
     * 批量删除车道灯组
     *
     * @param lampIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUtcLaneLampgroupByLampIds(Long[] lampIds);

    /**
     * 根据车道id和灯组id删除车道灯组信息
     */
    public int deleteUtcLaneLampgroupByLampIdAndLaneId(@Param("params")Map<String, Long> params);
}
