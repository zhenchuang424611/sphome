package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.UtcSpcialServer;

/**
 * 特勤管理Service接口
 *
 * @author ruoyi
 * @date 2024-07-23
 */
public interface IUtcSpcialServerService
{
    /**
     * 查询特勤管理
     *
     * @param serverId 特勤管理主键
     * @return 特勤管理
     */
    public UtcSpcialServer selectUtcSpcialServerByServerId(Long serverId);

    /**
     * 查询特勤管理列表
     *
     * @param utcSpcialServer 特勤管理
     * @return 特勤管理集合
     */
    public List<UtcSpcialServer> selectUtcSpcialServerList(UtcSpcialServer utcSpcialServer);

    /**
     * 新增特勤管理
     *
     * @param utcSpcialServer 特勤管理
     * @return 结果
     */
    public int insertUtcSpcialServer(UtcSpcialServer utcSpcialServer);

    /**
     * 修改特勤管理
     *
     * @param utcSpcialServer 特勤管理
     * @return 结果
     */
    public int updateUtcSpcialServer(UtcSpcialServer utcSpcialServer);

    /**
     * 批量删除特勤管理
     *
     * @param serverIds 需要删除的特勤管理主键集合
     * @return 结果
     */
    public int deleteUtcSpcialServerByServerIds(Long[] serverIds);

    /**
     * 删除特勤管理信息
     *
     * @param serverId 特勤管理主键
     * @return 结果
     */
    public int deleteUtcSpcialServerByServerId(Long serverId);
}
