package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.UtcLaneLampgroup;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface IUtcLaneLampgroupService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param lampId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public UtcLaneLampgroup selectUtcLaneLampgroupByLampId(Long lampId);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param utcLaneLampgroup 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<UtcLaneLampgroup> selectUtcLaneLampgroupList(UtcLaneLampgroup utcLaneLampgroup);

    /**
     * 新增【请填写功能名称】
     * 
     * @param utcLaneLampgroup 【请填写功能名称】
     * @return 结果
     */
    public int insertUtcLaneLampgroup(UtcLaneLampgroup utcLaneLampgroup);

    /**
     * 修改【请填写功能名称】
     * 
     * @param utcLaneLampgroup 【请填写功能名称】
     * @return 结果
     */
    public int updateUtcLaneLampgroup(UtcLaneLampgroup utcLaneLampgroup);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param lampIds 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteUtcLaneLampgroupByLampIds(Long[] lampIds);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param lampId 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteUtcLaneLampgroupByLampId(Long lampId);
}
