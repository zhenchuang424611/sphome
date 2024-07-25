package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.SpecialServerInfo;

/**
 * 特勤管理详细信息Service接口
 *
 * @author ruoyi
 * @date 2024-07-23
 */
public interface ISpecialServerInfoService
{
    /**
     * 查询特勤管理详细信息
     *
     * @param serverId 特勤管理详细信息主键
     * @return 特勤管理详细信息
     */
    public List<SpecialServerInfo> selectSpecialServerInfoByServerId(Long serverId);

    /**
     * 查询特勤管理详细信息列表
     *
     * @param specialServerInfo 特勤管理详细信息
     * @return 特勤管理详细信息集合
     */
    public List<SpecialServerInfo> selectSpecialServerInfoList(SpecialServerInfo specialServerInfo);

    /**
     * 查找
     */
    public boolean checkSpecialServerInfoExist(SpecialServerInfo specialServerInfo);

    /**
     * 新增特勤管理详细信息
     *
     * @param specialServerInfo 特勤管理详细信息
     * @return 结果
     */
    public int insertSpecialServerInfo(SpecialServerInfo specialServerInfo);

    /**
     * 修改特勤管理详细信息
     *
     * @param specialServerInfo 特勤管理详细信息
     * @return 结果
     */
    public int updateSpecialServerInfo(SpecialServerInfo specialServerInfo);

    /**
     * 批量删除特勤管理详细信息
     *
     * @param serverIds 需要删除的特勤管理详细信息主键集合
     * @return 结果
     */
    public int deleteSpecialServerInfoByServerIds(Long[] serverIds);

    /**
     * 删除特勤管理详细信息信息
     *
     * @param serverId 特勤管理详细信息主键
     * @return 结果
     */
    public int deleteSpecialServerInfoByServerId(Long serverId);

    /**
     * 删除特定的特勤管理详细信息
     */
    public int deleteSpecialServerInfoByServerIdAndCrossId(SpecialServerInfo specialServerInfo);
}
