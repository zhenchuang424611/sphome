package com.ruoyi.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.UtcPlanMapper;
import com.ruoyi.domain.UtcPlan;
import com.ruoyi.service.IUtcPlanService;

/**
 * 配时方案Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class UtcPlanServiceImpl implements IUtcPlanService
{
    @Autowired
    private UtcPlanMapper utcPlanMapper;

    /**
     * 查询配时方案
     *
     * @param ID 配时方案主键
     * @return 配时方案
     */
    @Override
    public UtcPlan selectUtcPlanByID(Long ID)
    {
        return utcPlanMapper.selectUtcPlanByID(ID);
    }

    /**
     * 查询配时方案列表
     *
     * @param utcPlan 配时方案
     * @return 配时方案
     */
    @Override
    public List<UtcPlan> selectUtcPlanList(UtcPlan utcPlan)
    {
        return utcPlanMapper.selectUtcPlanList(utcPlan);
    }

    /**
     * 根据路口id获取配时方案
     */
    @Override
    public List<UtcPlan> selectUtcPlansByCrossId(Long crossId){
        return utcPlanMapper.selectUtcPlansByCrossId(crossId);
    }

    /**
     * 新增配时方案
     *
     * @param utcPlan 配时方案
     * @return 结果
     */
    @Override
    public int insertUtcPlan(UtcPlan utcPlan)
    {
        return utcPlanMapper.insertUtcPlan(utcPlan);
    }

    /**
     * 修改配时方案
     *
     * @param utcPlan 配时方案
     * @return 结果
     */
    @Override
    public int updateUtcPlan(UtcPlan utcPlan)
    {
        utcPlan.setUpdateTime(DateUtils.getNowDate());
        return utcPlanMapper.updateUtcPlan(utcPlan);
    }

    /**
     * 批量删除配时方案
     *
     * @param IDs 需要删除的配时方案主键
     * @return 结果
     */
    @Override
    public int deleteUtcPlanByIDs(Long[] IDs)
    {
        return utcPlanMapper.deleteUtcPlanByIDs(IDs);
    }

    /**
     * 删除配时方案信息
     *
     * @param ID 配时方案主键
     * @return 结果
     */
    @Override
    public int deleteUtcPlanByID(Long ID)
    {
        return utcPlanMapper.deleteUtcPlanByID(ID);
    }
}
