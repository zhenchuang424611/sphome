package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.UtcLaneLampgroup;

/**
 * 车道相位灯组Service接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface IUtcLaneLampgroupService
{
    /**
     * 查询车道相位灯组
     *
     * @param lampId 车道相位灯组主键
     * @return 车道相位灯组
     */
    public UtcLaneLampgroup selectUtcLaneLampgroupByLampId(Long lampId);

    /**
     * 查询车道相位灯组列表
     *
     * @param utcLaneLampgroup 车道相位灯组
     * @return 车道相位灯组集合
     */
    public List<UtcLaneLampgroup> selectUtcLaneLampgroupList(UtcLaneLampgroup utcLaneLampgroup);

    /**
     * 新增车道相位灯组
     *
     * @param utcLaneLampgroup 车道相位灯组
     * @return 结果
     */
    public int insertUtcLaneLampgroup(UtcLaneLampgroup utcLaneLampgroup);

    /**
     * 修改车道相位灯组
     *
     * @param utcLaneLampgroup 车道相位灯组
     * @return 结果
     */
    public int updateUtcLaneLampgroup(UtcLaneLampgroup utcLaneLampgroup);

    /**
     * 批量删除车道相位灯组
     *
     * @param lampIds 需要删除的车道相位灯组主键集合
     * @return 结果
     */
    public int deleteUtcLaneLampgroupByLampIds(Long[] lampIds);

    /**
     * 删除车道相位灯组信息
     *
     * @param lampId 车道相位灯组主键
     * @return 结果
     */
    public int deleteUtcLaneLampgroupByLampId(Long lampId);

    /**
     * 根据车道id和灯组id删除车道灯组信息
     */
    public int deleteUtcLaneLampgroupByLampIdAndLaneId(Long lampId,Long laneId);
}
