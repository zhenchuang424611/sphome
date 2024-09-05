package com.ruoyi.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.GreenwaveDetailMapper;
import com.ruoyi.domain.GreenwaveDetail;
import com.ruoyi.service.IGreenwaveDetailService;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2024-08-21
 */
@Service
public class GreenwaveDetailServiceImpl implements IGreenwaveDetailService
{
    @Autowired
    private GreenwaveDetailMapper greenwaveDetailMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param greenwaveId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public List<GreenwaveDetail> selectGreenwaveDetailByGreenwaveId(Long greenwaveId)
    {
        return greenwaveDetailMapper.selectGreenwaveDetailByGreenwaveId(greenwaveId);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param greenwaveDetail 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<GreenwaveDetail> selectGreenwaveDetailList(GreenwaveDetail greenwaveDetail)
    {
        return greenwaveDetailMapper.selectGreenwaveDetailList(greenwaveDetail);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param greenwaveDetail 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertGreenwaveDetail(GreenwaveDetail greenwaveDetail)
    {
        return greenwaveDetailMapper.insertGreenwaveDetail(greenwaveDetail);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param greenwaveDetail 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateGreenwaveDetail(GreenwaveDetail greenwaveDetail)
    {
        return greenwaveDetailMapper.updateGreenwaveDetail(greenwaveDetail);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param greenwaveIds 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteGreenwaveDetailByGreenwaveIds(Long[] greenwaveIds)
    {
        return greenwaveDetailMapper.deleteGreenwaveDetailByGreenwaveIds(greenwaveIds);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param greenwaveId 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteGreenwaveDetailByGreenwaveId(Long greenwaveId)
    {
        return greenwaveDetailMapper.deleteGreenwaveDetailByGreenwaveId(greenwaveId);
    }

    /**
     * 根据greenwaveId和crossId删除detail
     */
    @Override
    public int deleteGreenwaveDetailByGreenwaveIdAndCrossId(GreenwaveDetail greenwaveDetail) {
        Long greenwaveId = greenwaveDetail.getGreenwaveId();
        Long crossId = greenwaveDetail.getCrossId();
        Map<String, Long> params = new HashMap<>();
        params.put("greenwaveId", greenwaveId);
        params.put("crossId", crossId);
        return greenwaveDetailMapper.deleteGreenwaveDetailByGreenwaveIdAndCrossId(params);
    }
}
