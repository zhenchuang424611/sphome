package com.ruoyi.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.UtcPhaseMapper;
import com.ruoyi.domain.UtcPhase;
import com.ruoyi.service.IUtcPhaseService;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-15
 */
@Service
public class UtcPhaseServiceImpl implements IUtcPhaseService
{
    @Autowired
    private UtcPhaseMapper utcPhaseMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public UtcPhase selectUtcPhaseByID(Long ID)
    {
        return utcPhaseMapper.selectUtcPhaseByID(ID);
    }

    /**
     * 根据路口id获取相位信息及阶段相位信息
     *
     * @param crossId 路口id
     * @return 相应的数据
     */
    @Override public List<UtcPhase> selectUtcPhaseByCrossId(String crossId){
        return utcPhaseMapper.selectUtcPhaseByCrossId(crossId);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param utcPhase 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<UtcPhase> selectUtcPhaseList(UtcPhase utcPhase)
    {
        return utcPhaseMapper.selectUtcPhaseList(utcPhase);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param utcPhase 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertUtcPhase(UtcPhase utcPhase)
    {
        return utcPhaseMapper.insertUtcPhase(utcPhase);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param utcPhase 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateUtcPhase(UtcPhase utcPhase)
    {
        utcPhase.setUpdateTime(DateUtils.getNowDate());
        return utcPhaseMapper.updateUtcPhase(utcPhase);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUtcPhaseByIDs(Long[] IDs)
    {
        return utcPhaseMapper.deleteUtcPhaseByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUtcPhaseByID(Long ID)
    {
        return utcPhaseMapper.deleteUtcPhaseByID(ID);
    }
}
