package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.UtcPhaseLampgroup;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface IUtcPhaseLampgroupService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param lampgroupId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public UtcPhaseLampgroup selectUtcPhaseLampgroupByLampgroupId(Long lampgroupId);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param utcPhaseLampgroup 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<UtcPhaseLampgroup> selectUtcPhaseLampgroupList(UtcPhaseLampgroup utcPhaseLampgroup);

    /**
     * 新增【请填写功能名称】
     * 
     * @param utcPhaseLampgroup 【请填写功能名称】
     * @return 结果
     */
    public int insertUtcPhaseLampgroup(UtcPhaseLampgroup utcPhaseLampgroup);

    /**
     * 修改【请填写功能名称】
     * 
     * @param utcPhaseLampgroup 【请填写功能名称】
     * @return 结果
     */
    public int updateUtcPhaseLampgroup(UtcPhaseLampgroup utcPhaseLampgroup);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param lampgroupIds 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteUtcPhaseLampgroupByLampgroupIds(Long[] lampgroupIds);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param lampgroupId 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteUtcPhaseLampgroupByLampgroupId(Long lampgroupId);
}
