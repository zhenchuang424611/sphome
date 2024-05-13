package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BasePedestriansMapper;
import com.ruoyi.system.domain.BasePedestrians;
import com.ruoyi.system.service.IBasePedestriansService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class BasePedestriansServiceImpl implements IBasePedestriansService 
{
    @Autowired
    private BasePedestriansMapper basePedestriansMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public BasePedestrians selectBasePedestriansByID(Long ID)
    {
        return basePedestriansMapper.selectBasePedestriansByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param basePedestrians 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<BasePedestrians> selectBasePedestriansList(BasePedestrians basePedestrians)
    {
        return basePedestriansMapper.selectBasePedestriansList(basePedestrians);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param basePedestrians 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertBasePedestrians(BasePedestrians basePedestrians)
    {
        return basePedestriansMapper.insertBasePedestrians(basePedestrians);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param basePedestrians 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateBasePedestrians(BasePedestrians basePedestrians)
    {
        basePedestrians.setUpdateTime(DateUtils.getNowDate());
        return basePedestriansMapper.updateBasePedestrians(basePedestrians);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteBasePedestriansByIDs(Long[] IDs)
    {
        return basePedestriansMapper.deleteBasePedestriansByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteBasePedestriansByID(Long ID)
    {
        return basePedestriansMapper.deleteBasePedestriansByID(ID);
    }
}
