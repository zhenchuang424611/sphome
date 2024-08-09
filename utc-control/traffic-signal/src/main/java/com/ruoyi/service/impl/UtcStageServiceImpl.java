package com.ruoyi.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.UtcStageMapper;
import com.ruoyi.domain.UtcStage;
import com.ruoyi.service.IUtcStageService;

/**
 * 阶段Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class UtcStageServiceImpl implements IUtcStageService
{
    @Autowired
    private UtcStageMapper utcStageMapper;

    /**
     * 查询阶段
     *
     * @param ID 阶段主键
     * @return 阶段
     */
    @Override
    public UtcStage selectUtcStageByID(Long ID)
    {
        return utcStageMapper.selectUtcStageByID(ID);
    }

    /**
     * 查询阶段列表
     *
     * @param utcStage 阶段
     * @return 阶段
     */
    @Override
    public List<UtcStage> selectUtcStageList(UtcStage utcStage)
    {
        return utcStageMapper.selectUtcStageList(utcStage);
    }

    /**
     * 根据路口id获取所有的阶段信息
     */
    public List<UtcStage> selectUtcStagesByCrossId(Long crossId){
        return utcStageMapper.selectUtcStagesByCrossId(crossId);
    }

    /**
     * 新增阶段
     *
     * @param utcStage 阶段
     * @return 结果
     */
    @Override
    public int insertUtcStage(UtcStage utcStage)
    {
        if (utcStage.getCrossId() == null) {
            return -1;
        }
        //向utcStage中添加StageNo属性，取值范围1-64
        List<UtcStage> listStage = utcStageMapper.selectUtcStagesByCrossId(Long.valueOf(utcStage.getCrossId()));
        List<Long> sortedStageNos = listStage.stream()
                .sorted((p1, p2) -> Long.compare(p1.getStageNo(), p2.getStageNo()))
                .map(UtcStage::getStageNo)
                .collect(Collectors.toList());
        long nextStageNo = findMissingStageNo(sortedStageNos);
        if (nextStageNo == -1L) {
            return -1;
        }
        utcStage.setStageNo(nextStageNo);
        return utcStageMapper.insertUtcStage(utcStage);
    }

    /**
     * 修改阶段
     *
     * @param utcStage 阶段
     * @return 结果
     */
    @Override
    public int updateUtcStage(UtcStage utcStage)
    {
        utcStage.setUpdateTime(DateUtils.getNowDate());
        return utcStageMapper.updateUtcStage(utcStage);
    }

    /**
     * 批量删除阶段
     *
     * @param IDs 需要删除的阶段主键
     * @return 结果
     */
    @Override
    public int deleteUtcStageByIDs(Long[] IDs)
    {
        return utcStageMapper.deleteUtcStageByIDs(IDs);
    }

    /**
     * 删除阶段信息
     *
     * @param ID 阶段主键
     * @return 结果
     */
    @Override
    public int deleteUtcStageByID(Long ID)
    {
        return utcStageMapper.deleteUtcStageByID(ID);
    }

    private long findMissingStageNo(List<Long> stageNos) {
        long expectedStageNo = 1L;

        for (long actualPhaseNo : stageNos) {
            if (actualPhaseNo != expectedStageNo) {
                return expectedStageNo;
            }
            expectedStageNo++;
            if (expectedStageNo > 64L) {
                return -1L;
            }
        }
        return Math.min(expectedStageNo, 64L);
    }
}
