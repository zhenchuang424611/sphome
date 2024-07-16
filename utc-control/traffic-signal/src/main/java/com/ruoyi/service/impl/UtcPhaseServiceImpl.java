package com.ruoyi.service.impl;

import java.util.List;

import com.ruoyi.common.annotation.DataScope;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.UtcPhaseMapper;
import com.ruoyi.domain.UtcPhase;
import com.ruoyi.service.IUtcPhaseService;

/**
 * 相位Service业务层处理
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
     * 查询相位
     *
     * @param ID 相位主键
     * @return 相位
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
    @Override
    public List<UtcPhase> selectUtcPhaseByCrossId(String crossId){
        return utcPhaseMapper.selectUtcPhaseByCrossId(crossId);
    }

    /**
     * 查询相位列表
     *
     * @param utcPhase 相位
     * @return 相位
     */
    @Override
    @DataScope(areaAlias = "sa")
    public List<UtcPhase> selectUtcPhaseList(UtcPhase utcPhase)
    {
        return utcPhaseMapper.selectUtcPhaseList(utcPhase);
    }

    /**
     * 新增相位
     *
     * @param utcPhase 相位
     * @return 结果
     */
    @Override
    public int insertUtcPhase(UtcPhase utcPhase)
    {
        return utcPhaseMapper.insertUtcPhase(utcPhase);
    }

    /**
     * 修改相位
     *
     * @param utcPhase 相位
     * @return 结果
     */
    @Override
    public int updateUtcPhase(UtcPhase utcPhase)
    {
        utcPhase.setUpdateTime(DateUtils.getNowDate());
        return utcPhaseMapper.updateUtcPhase(utcPhase);
    }

    /**
     * 批量删除相位
     *
     * @param IDs 需要删除的相位主键
     * @return 结果
     */
    @Override
    public int deleteUtcPhaseByIDs(Long[] IDs)
    {
        return utcPhaseMapper.deleteUtcPhaseByIDs(IDs);
    }

    /**
     * 删除相位信息
     *
     * @param ID 相位主键
     * @return 结果
     */
    @Override
    public int deleteUtcPhaseByID(Long ID)
    {
        return utcPhaseMapper.deleteUtcPhaseByID(ID);
    }
}
