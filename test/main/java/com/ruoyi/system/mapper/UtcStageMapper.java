package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.UtcStage;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface UtcStageMapper 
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
     * 删除【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteUtcStageByID(Long ID);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUtcStageByIDs(Long[] IDs);
}
