package com.ruoyi.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.UtcLaneLampgroupMapper;
import com.ruoyi.domain.UtcLaneLampgroup;
import com.ruoyi.service.IUtcLaneLampgroupService;

/**
 * 车道灯组Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class UtcLaneLampgroupServiceImpl implements IUtcLaneLampgroupService
{
    @Autowired
    private UtcLaneLampgroupMapper utcLaneLampgroupMapper;

    /**
     * 查询车道灯组
     *
     * @param lampId 车道灯组主键
     * @return 车道灯组
     */
    @Override
    public UtcLaneLampgroup selectUtcLaneLampgroupByLampId(Long lampId)
    {
        return utcLaneLampgroupMapper.selectUtcLaneLampgroupByLampId(lampId);
    }

    /**
     * 查询车道灯组列表
     *
     * @param utcLaneLampgroup 车道灯组
     * @return 车道灯组
     */
    @Override
    public List<UtcLaneLampgroup> selectUtcLaneLampgroupList(UtcLaneLampgroup utcLaneLampgroup)
    {
        return utcLaneLampgroupMapper.selectUtcLaneLampgroupList(utcLaneLampgroup);
    }

    /**
     * 新增车道灯组
     *
     * @param utcLaneLampgroup 车道灯组
     * @return 结果
     */
    @Override
    public int insertUtcLaneLampgroup(UtcLaneLampgroup utcLaneLampgroup)
    {
        return utcLaneLampgroupMapper.insertUtcLaneLampgroup(utcLaneLampgroup);
    }

    /**
     * 修改车道灯组
     *
     * @param utcLaneLampgroup 车道灯组
     * @return 结果
     */
    @Override
    public int updateUtcLaneLampgroup(UtcLaneLampgroup utcLaneLampgroup)
    {
        return utcLaneLampgroupMapper.updateUtcLaneLampgroup(utcLaneLampgroup);
    }

    /**
     * 批量删除车道灯组
     *
     * @param lampIds 需要删除的车道灯组主键
     * @return 结果
     */
    @Override
    public int deleteUtcLaneLampgroupByLampIds(Long[] lampIds)
    {
        return utcLaneLampgroupMapper.deleteUtcLaneLampgroupByLampIds(lampIds);
    }

    /**
     * 删除车道灯组信息
     *
     * @param lampId 车道灯组主键
     * @return 结果
     */
    @Override
    public int deleteUtcLaneLampgroupByLampId(Long lampId)
    {
        return utcLaneLampgroupMapper.deleteUtcLaneLampgroupByLampId(lampId);
    }

    /**
     * 根据车道id和灯组id删除车道灯组信息
     */
    @Override
    public int deleteUtcLaneLampgroupByLampIdAndLaneId(Long lampId,Long laneId){
        Map<String, Long> params = new HashMap<>();
        params.put("lampId",lampId);
        params.put("laneId",laneId);
        return utcLaneLampgroupMapper.deleteUtcLaneLampgroupByLampIdAndLaneId(params);
    }
}
