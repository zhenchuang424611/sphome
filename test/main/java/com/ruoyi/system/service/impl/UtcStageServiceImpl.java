package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.UtcStageMapper;
import com.ruoyi.system.domain.UtcStage;
import com.ruoyi.system.service.IUtcStageService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class UtcStageServiceImpl implements IUtcStageService 
{
    @Autowired
    private UtcStageMapper utcStageMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public UtcStage selectUtcStageByID(Long ID)
    {
        return utcStageMapper.selectUtcStageByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param utcStage 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<UtcStage> selectUtcStageList(UtcStage utcStage)
    {
        return utcStageMapper.selectUtcStageList(utcStage);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param utcStage 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertUtcStage(UtcStage utcStage)
    {
        return utcStageMapper.insertUtcStage(utcStage);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param utcStage 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateUtcStage(UtcStage utcStage)
    {
        utcStage.setUpdateTime(DateUtils.getNowDate());
        return utcStageMapper.updateUtcStage(utcStage);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUtcStageByIDs(Long[] IDs)
    {
        return utcStageMapper.deleteUtcStageByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUtcStageByID(Long ID)
    {
        return utcStageMapper.deleteUtcStageByID(ID);
    }
}
