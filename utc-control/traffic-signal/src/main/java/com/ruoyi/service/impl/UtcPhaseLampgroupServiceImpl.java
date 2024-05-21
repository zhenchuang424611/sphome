package com.ruoyi.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.UtcPhaseLampgroupMapper;
import com.ruoyi.domain.UtcPhaseLampgroup;
import com.ruoyi.service.IUtcPhaseLampgroupService;

/**
 * 相位灯组关系Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class UtcPhaseLampgroupServiceImpl implements IUtcPhaseLampgroupService
{
    @Autowired
    private UtcPhaseLampgroupMapper utcPhaseLampgroupMapper;

    /**
     * 查询相位灯组关系
     *
     * @param lampgroupId 相位灯组关系主键
     * @return 相位灯组关系
     */
    @Override
    public UtcPhaseLampgroup selectUtcPhaseLampgroupByLampgroupId(Long lampgroupId)
    {
        return utcPhaseLampgroupMapper.selectUtcPhaseLampgroupByLampgroupId(lampgroupId);
    }

    /**
     * 查询相位灯组关系列表
     *
     * @param utcPhaseLampgroup 相位灯组关系
     * @return 相位灯组关系
     */
    @Override
    public List<UtcPhaseLampgroup> selectUtcPhaseLampgroupList(UtcPhaseLampgroup utcPhaseLampgroup)
    {
        return utcPhaseLampgroupMapper.selectUtcPhaseLampgroupList(utcPhaseLampgroup);
    }

    /**
     * 新增相位灯组关系
     *
     * @param utcPhaseLampgroup 相位灯组关系
     * @return 结果
     */
    @Override
    public int insertUtcPhaseLampgroup(UtcPhaseLampgroup utcPhaseLampgroup)
    {
        return utcPhaseLampgroupMapper.insertUtcPhaseLampgroup(utcPhaseLampgroup);
    }

    /**
     * 修改相位灯组关系
     *
     * @param utcPhaseLampgroup 相位灯组关系
     * @return 结果
     */
    @Override
    public int updateUtcPhaseLampgroup(UtcPhaseLampgroup utcPhaseLampgroup)
    {
        return utcPhaseLampgroupMapper.updateUtcPhaseLampgroup(utcPhaseLampgroup);
    }

    /**
     * 批量删除相位灯组关系
     *
     * @param lampgroupIds 需要删除的相位灯组关系主键
     * @return 结果
     */
    @Override
    public int deleteUtcPhaseLampgroupByLampgroupIds(Long[] lampgroupIds)
    {
        return utcPhaseLampgroupMapper.deleteUtcPhaseLampgroupByLampgroupIds(lampgroupIds);
    }

    /**
     * 删除相位灯组关系信息
     *
     * @param lampgroupId 相位灯组关系主键
     * @return 结果
     */
    @Override
    public int deleteUtcPhaseLampgroupByLampgroupId(Long lampgroupId)
    {
        return utcPhaseLampgroupMapper.deleteUtcPhaseLampgroupByLampgroupId(lampgroupId);
    }

    /**
     * 根据灯组id和相位id删除相位灯组关系数据
     */
    @Override
    public int deleteUtcPhaseLampgroupByLampgroupIdAndPhaseId(Long lampgroupId, Long phaseId){
        Map<String, Long> params = new HashMap<>();
        params.put("lampgroupId", lampgroupId);
        params.put("phaseId", phaseId);
        return utcPhaseLampgroupMapper.deleteUtcPhaseLampgroupByLampgroupIdAndPhaseId(params);
    }
}
