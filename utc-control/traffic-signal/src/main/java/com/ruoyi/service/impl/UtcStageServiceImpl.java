package com.ruoyi.service.impl;

import java.util.List;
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
}
