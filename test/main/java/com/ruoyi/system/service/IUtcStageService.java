package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.UtcStage;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface IUtcStageService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public UtcStage selectUtcStageByID(Long ID);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param utcStage 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<UtcStage> selectUtcStageList(UtcStage utcStage);

    /**
     * 新增【请填写功能名称】
     * 
     * @param utcStage 【请填写功能名称】
     * @return 结果
     */
    public int insertUtcStage(UtcStage utcStage);

    /**
     * 修改【请填写功能名称】
     * 
     * @param utcStage 【请填写功能名称】
     * @return 结果
     */
    public int updateUtcStage(UtcStage utcStage);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteUtcStageByIDs(Long[] IDs);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteUtcStageByID(Long ID);
}
