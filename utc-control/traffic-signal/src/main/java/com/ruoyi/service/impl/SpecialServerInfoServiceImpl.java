package com.ruoyi.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.SpecialServerInfoMapper;
import com.ruoyi.domain.SpecialServerInfo;
import com.ruoyi.service.ISpecialServerInfoService;

/**
 * 特勤管理详细信息Service业务层处理
 *
 * @author ruoyi
 * @date 2024-07-23
 */
@Service
public class SpecialServerInfoServiceImpl implements ISpecialServerInfoService
{
    @Autowired
    private SpecialServerInfoMapper specialServerInfoMapper;

    /**
     * 查询特勤管理详细信息
     *
     * @param serverId 特勤管理详细信息主键
     * @return 特勤管理详细信息
     */
    @Override
    public List<SpecialServerInfo> selectSpecialServerInfoByServerId(Long serverId)
    {
        return specialServerInfoMapper.selectSpecialServerInfoByServerId(serverId);
    }

    /**
     * 查询特勤管理详细信息列表
     *
     * @param specialServerInfo 特勤管理详细信息
     * @return 特勤管理详细信息
     */
    @Override
    public List<SpecialServerInfo> selectSpecialServerInfoList(SpecialServerInfo specialServerInfo)
    {
        return specialServerInfoMapper.selectSpecialServerInfoList(specialServerInfo);
    }

    /**
     * 查找
     */
    @Override
    public boolean checkSpecialServerInfoExist(SpecialServerInfo specialServerInfo){
        int result = specialServerInfoMapper.checkSpecialServerInfoExist(specialServerInfo);
        return result > 0;
    }

    /**
     * 新增特勤管理详细信息
     *
     * @param specialServerInfo 特勤管理详细信息
     * @return 结果
     */
    @Override
    public int insertSpecialServerInfo(SpecialServerInfo specialServerInfo)
    {
        specialServerInfo.setCreateTime(DateUtils.getNowDate());
        return specialServerInfoMapper.insertSpecialServerInfo(specialServerInfo);
    }

    /**
     * 修改特勤管理详细信息
     *
     * @param specialServerInfo 特勤管理详细信息
     * @return 结果
     */
    @Override
    public int updateSpecialServerInfo(SpecialServerInfo specialServerInfo)
    {
        specialServerInfo.setUpdateTime(DateUtils.getNowDate());
        return specialServerInfoMapper.updateSpecialServerInfo(specialServerInfo);
    }

    /**
     * 批量删除特勤管理详细信息
     *
     * @param serverIds 需要删除的特勤管理详细信息主键
     * @return 结果
     */
    @Override
    public int deleteSpecialServerInfoByServerIds(Long[] serverIds)
    {
        return specialServerInfoMapper.deleteSpecialServerInfoByServerIds(serverIds);
    }

    /**
     * 删除特勤管理详细信息信息
     *
     * @param serverId 特勤管理详细信息主键
     * @return 结果
     */
    @Override
    public int deleteSpecialServerInfoByServerId(Long serverId)
    {
        return specialServerInfoMapper.deleteSpecialServerInfoByServerId(serverId);
    }

    /**
     * 删除特定的特勤管理详细信息
     */
    @Override
    public int deleteSpecialServerInfoByServerIdAndCrossId(SpecialServerInfo specialServerInfo){
        return specialServerInfoMapper.deleteSpecialServerInfoByServerIdAndCrossId(specialServerInfo);
    }

}
