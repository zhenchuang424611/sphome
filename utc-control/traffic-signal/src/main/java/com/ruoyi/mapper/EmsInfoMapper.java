package com.ruoyi.mapper;

import java.util.List;
import com.ruoyi.domain.EmsInfo;

/**
 * 信号机制造商Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-20
 */
public interface EmsInfoMapper
{
    /**
     * 查询信号机制造商
     *
     * @param ID 信号机制造商主键
     * @return 信号机制造商
     */
    public EmsInfo selectEmsInfoByID(Long ID);

    /**
     * 查询信号机制造商列表
     *
     * @param emsInfo 信号机制造商
     * @return 信号机制造商集合
     */
    public List<EmsInfo> selectEmsInfoList(EmsInfo emsInfo);

    /**
     * 新增信号机制造商
     *
     * @param emsInfo 信号机制造商
     * @return 结果
     */
    public int insertEmsInfo(EmsInfo emsInfo);

    /**
     * 修改信号机制造商
     *
     * @param emsInfo 信号机制造商
     * @return 结果
     */
    public int updateEmsInfo(EmsInfo emsInfo);

    /**
     * 删除信号机制造商
     *
     * @param ID 信号机制造商主键
     * @return 结果
     */
    public int deleteEmsInfoByID(Long ID);

    /**
     * 批量删除信号机制造商
     *
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEmsInfoByIDs(Long[] IDs);
}
