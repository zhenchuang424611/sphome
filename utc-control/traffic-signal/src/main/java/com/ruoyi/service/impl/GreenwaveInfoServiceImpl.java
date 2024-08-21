package com.ruoyi.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.GreenwaveInfoMapper;
import com.ruoyi.domain.GreenwaveInfo;
import com.ruoyi.service.IGreenwaveInfoService;

/**
 * 绿波线路Service业务层处理
 *
 * @author ruoyi
 * @date 2024-08-21
 */
@Service
public class GreenwaveInfoServiceImpl implements IGreenwaveInfoService
{
    @Autowired
    private GreenwaveInfoMapper greenwaveInfoMapper;

    /**
     * 查询绿波线路
     *
     * @param ID 绿波线路主键
     * @return 绿波线路
     */
    @Override
    public GreenwaveInfo selectGreenwaveInfoByID(Long ID)
    {
        return greenwaveInfoMapper.selectGreenwaveInfoByID(ID);
    }

    /**
     * 查询绿波线路列表
     *
     * @param greenwaveInfo 绿波线路
     * @return 绿波线路
     */
    @Override
    public List<GreenwaveInfo> selectGreenwaveInfoList(GreenwaveInfo greenwaveInfo)
    {
        return greenwaveInfoMapper.selectGreenwaveInfoList(greenwaveInfo);
    }

    /**
     * 新增绿波线路
     *
     * @param greenwaveInfo 绿波线路
     * @return 结果
     */
    @Override
    public int insertGreenwaveInfo(GreenwaveInfo greenwaveInfo)
    {
        return greenwaveInfoMapper.insertGreenwaveInfo(greenwaveInfo);
    }

    /**
     * 修改绿波线路
     *
     * @param greenwaveInfo 绿波线路
     * @return 结果
     */
    @Override
    public int updateGreenwaveInfo(GreenwaveInfo greenwaveInfo)
    {
        return greenwaveInfoMapper.updateGreenwaveInfo(greenwaveInfo);
    }

    /**
     * 批量删除绿波线路
     *
     * @param IDs 需要删除的绿波线路主键
     * @return 结果
     */
    @Override
    public int deleteGreenwaveInfoByIDs(Long[] IDs)
    {
        return greenwaveInfoMapper.deleteGreenwaveInfoByIDs(IDs);
    }

    /**
     * 删除绿波线路信息
     *
     * @param ID 绿波线路主键
     * @return 结果
     */
    @Override
    public int deleteGreenwaveInfoByID(Long ID)
    {
        return greenwaveInfoMapper.deleteGreenwaveInfoByID(ID);
    }
}
