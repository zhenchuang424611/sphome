package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.UtcStage;

/**
 * 阶段Service接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface IUtcStageService
{
    /**
     * 查询阶段
     *
     * @param ID 阶段主键
     * @return 阶段
     */
    public UtcStage selectUtcStageByID(Long ID);

    /**
     * 查询阶段列表
     *
     * @param utcStage 阶段
     * @return 阶段集合
     */
    public List<UtcStage> selectUtcStageList(UtcStage utcStage);

    /**
     * 根据路口id获取所有的阶段信息
     */
    public List<UtcStage> selectUtcStagesByCrossId(Long crossId);

    /**
     * 新增阶段
     *
     * @param utcStage 阶段
     * @return 结果
     */
    public int insertUtcStage(UtcStage utcStage);

    /**
     * 修改阶段
     *
     * @param utcStage 阶段
     * @return 结果
     */
    public int updateUtcStage(UtcStage utcStage);

    /**
     * 批量删除阶段
     *
     * @param IDs 需要删除的阶段主键集合
     * @return 结果
     */
    public int deleteUtcStageByIDs(Long[] IDs);

    /**
     * 删除阶段信息
     *
     * @param ID 阶段主键
     * @return 结果
     */
    public int deleteUtcStageByID(Long ID);


}
