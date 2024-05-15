package com.ruoyi.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.ItcStagePhaseMapper;
import com.ruoyi.domain.ItcStagePhase;
import com.ruoyi.service.IItcStagePhaseService;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-15
 */
@Service
public class ItcStagePhaseServiceImpl implements IItcStagePhaseService
{
    @Autowired
    private ItcStagePhaseMapper itcStagePhaseMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param stageId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public ItcStagePhase selectItcStagePhaseByStageId(Long stageId)
    {
        return itcStagePhaseMapper.selectItcStagePhaseByStageId(stageId);
    }

    /**
     * 根据路口id获取相位阶段信息
     *
     * @param crossId 路口id
     * @return 相位阶段信息
     */
    @Override
    public List<ItcStagePhase> selectItcStagePhaseListByCrossId(String crossId){
        return itcStagePhaseMapper.selectItcStagePhaseListByCrossId(crossId);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param itcStagePhase 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<ItcStagePhase> selectItcStagePhaseList(ItcStagePhase itcStagePhase)
    {
        return itcStagePhaseMapper.selectItcStagePhaseList(itcStagePhase);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param itcStagePhase 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertItcStagePhase(ItcStagePhase itcStagePhase)
    {
        return itcStagePhaseMapper.insertItcStagePhase(itcStagePhase);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param itcStagePhase 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateItcStagePhase(ItcStagePhase itcStagePhase)
    {
        return itcStagePhaseMapper.updateItcStagePhase(itcStagePhase);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param stageIds 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteItcStagePhaseByStageIds(Long[] stageIds)
    {
        return itcStagePhaseMapper.deleteItcStagePhaseByStageIds(stageIds);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param stageId 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteItcStagePhaseByStageId(Long stageId)
    {
        return itcStagePhaseMapper.deleteItcStagePhaseByStageId(stageId);
    }
}
