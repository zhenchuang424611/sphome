package com.ruoyi.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.BasePedestriansMapper;
import com.ruoyi.domain.BasePedestrians;
import com.ruoyi.service.IBasePedestriansService;

/**
 * 人行道Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class BasePedestriansServiceImpl implements IBasePedestriansService
{
    @Autowired
    private BasePedestriansMapper basePedestriansMapper;

    /**
     * 查询人行道
     *
     * @param ID 人行道主键
     * @return 人行道
     */
    @Override
    public BasePedestrians selectBasePedestriansByID(Long ID)
    {
        return basePedestriansMapper.selectBasePedestriansByID(ID);
    }

    /**
     * 查询人行道列表
     *
     * @param basePedestrians 人行道
     * @return 人行道
     */
    @Override
    public List<BasePedestrians> selectBasePedestriansList(BasePedestrians basePedestrians)
    {
        return basePedestriansMapper.selectBasePedestriansList(basePedestrians);
    }

    /**
     * 新增人行道
     *
     * @param basePedestrians 人行道
     * @return 结果
     */
    @Override
    public int insertBasePedestrians(BasePedestrians basePedestrians)
    {
        return basePedestriansMapper.insertBasePedestrians(basePedestrians);
    }

    /**
     * 修改人行道
     *
     * @param basePedestrians 人行道
     * @return 结果
     */
    @Override
    public int updateBasePedestrians(BasePedestrians basePedestrians)
    {
        basePedestrians.setUpdateTime(DateUtils.getNowDate());
        return basePedestriansMapper.updateBasePedestrians(basePedestrians);
    }

    /**
     * 批量删除人行道
     *
     * @param IDs 需要删除的人行道主键
     * @return 结果
     */
    @Override
    public int deleteBasePedestriansByIDs(Long[] IDs)
    {
        return basePedestriansMapper.deleteBasePedestriansByIDs(IDs);
    }

    /**
     * 删除人行道信息
     *
     * @param ID 人行道主键
     * @return 结果
     */
    @Override
    public int deleteBasePedestriansByID(Long ID)
    {
        return basePedestriansMapper.deleteBasePedestriansByID(ID);
    }
}
