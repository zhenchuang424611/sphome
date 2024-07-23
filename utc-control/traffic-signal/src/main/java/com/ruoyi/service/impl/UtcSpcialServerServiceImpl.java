package com.ruoyi.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.UtcSpcialServerMapper;
import com.ruoyi.domain.UtcSpcialServer;
import com.ruoyi.service.IUtcSpcialServerService;

/**
 * 特勤管理Service业务层处理
 *
 * @author ruoyi
 * @date 2024-07-23
 */
@Service
public class UtcSpcialServerServiceImpl implements IUtcSpcialServerService
{
    @Autowired
    private UtcSpcialServerMapper utcSpcialServerMapper;

    /**
     * 查询特勤管理
     *
     * @param serverId 特勤管理主键
     * @return 特勤管理
     */
    @Override
    public UtcSpcialServer selectUtcSpcialServerByServerId(Long serverId)
    {
        return utcSpcialServerMapper.selectUtcSpcialServerByServerId(serverId);
    }

    /**
     * 查询特勤管理列表
     *
     * @param utcSpcialServer 特勤管理
     * @return 特勤管理
     */
    @Override
    public List<UtcSpcialServer> selectUtcSpcialServerList(UtcSpcialServer utcSpcialServer)
    {
        return utcSpcialServerMapper.selectUtcSpcialServerList(utcSpcialServer);
    }

    /**
     * 新增特勤管理
     *
     * @param utcSpcialServer 特勤管理
     * @return 结果
     */
    @Override
    public int insertUtcSpcialServer(UtcSpcialServer utcSpcialServer)
    {
        utcSpcialServer.setCreateTime(DateUtils.getNowDate());
        return utcSpcialServerMapper.insertUtcSpcialServer(utcSpcialServer);
    }

    /**
     * 修改特勤管理
     *
     * @param utcSpcialServer 特勤管理
     * @return 结果
     */
    @Override
    public int updateUtcSpcialServer(UtcSpcialServer utcSpcialServer)
    {
        utcSpcialServer.setUpdateTime(DateUtils.getNowDate());
        return utcSpcialServerMapper.updateUtcSpcialServer(utcSpcialServer);
    }

    /**
     * 批量删除特勤管理
     *
     * @param serverIds 需要删除的特勤管理主键
     * @return 结果
     */
    @Override
    public int deleteUtcSpcialServerByServerIds(Long[] serverIds)
    {
        return utcSpcialServerMapper.deleteUtcSpcialServerByServerIds(serverIds);
    }

    /**
     * 删除特勤管理信息
     *
     * @param serverId 特勤管理主键
     * @return 结果
     */
    @Override
    public int deleteUtcSpcialServerByServerId(Long serverId)
    {
        return utcSpcialServerMapper.deleteUtcSpcialServerByServerId(serverId);
    }
}
