package com.ruoyi.service.impl;

import java.util.List;

import com.ruoyi.common.annotation.DataScope;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.mapper.SysAreaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.EmsTsControlersMapper;
import com.ruoyi.domain.EmsTsControlers;
import com.ruoyi.service.IEmsTsControlersService;

/**
 * 信号机Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class EmsTsControlersServiceImpl implements IEmsTsControlersService
{
    @Autowired
    private EmsTsControlersMapper emsTsControlersMapper;

    @Autowired
    private SysAreaMapper sysAreaMapper;

    /**
     * 查询信号机
     *
     * @param ID 信号机主键
     * @return 信号机
     */
    @Override
    public EmsTsControlers selectEmsTsControlersByID(Long ID)
    {
        return emsTsControlersMapper.selectEmsTsControlersByID(ID);
    }

    /**
     * 查询信号机列表
     *
     * @param emsTsControlers 信号机
     * @return 信号机
     */
    @Override
    @DataScope(areaAlias = "sa", userAlias = "sys_user")
    public List<EmsTsControlers> selectEmsTsControlersList(EmsTsControlers emsTsControlers)
    {
        String areaName = emsTsControlers.getAreaName();
        if (areaName != null){
            Long areaId = sysAreaMapper.selectAreaIdByAreaName(areaName);
            emsTsControlers.setAreaId(areaId);
            emsTsControlers.setAreaName("");
        }
        return emsTsControlersMapper.selectEmsTsControlersList(emsTsControlers);
    }

    /** 单独获取录入人和施工单位信息 */
    @Override
    public List<EmsTsControlers> getEnterByAndConstructUnit(EmsTsControlers emsTsControlers){
        return emsTsControlersMapper.getEnterByAndConstructUnit(emsTsControlers);
    }

    /**
     * 新增信号机
     *
     * @param emsTsControlers 信号机
     * @return 结果
     */
    @Override
    public int insertEmsTsControlers(EmsTsControlers emsTsControlers)
    {
        return emsTsControlersMapper.insertEmsTsControlers(emsTsControlers);
    }

    /**
     * 修改信号机
     *
     * @param emsTsControlers 信号机
     * @return 结果
     */
    @Override
    public int updateEmsTsControlers(EmsTsControlers emsTsControlers)
    {
        emsTsControlers.setUpdateTime(DateUtils.getNowDate());
        return emsTsControlersMapper.updateEmsTsControlers(emsTsControlers);
    }

    /**
     * 批量删除信号机
     *
     * @param IDs 需要删除的信号机主键
     * @return 结果
     */
    @Override
    public int deleteEmsTsControlersByIDs(Long[] IDs)
    {
        return emsTsControlersMapper.deleteEmsTsControlersByIDs(IDs);
    }

    /**
     * 删除信号机信息
     *
     * @param ID 信号机主键
     * @return 结果
     */
    @Override
    public int deleteEmsTsControlersByID(Long ID)
    {
        return emsTsControlersMapper.deleteEmsTsControlersByID(ID);
    }
}
