package com.ruoyi.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.EmsInfoMapper;
import com.ruoyi.domain.EmsInfo;
import com.ruoyi.service.IEmsInfoService;

/**
 * 信号机制造商Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class EmsInfoServiceImpl implements IEmsInfoService
{
    @Autowired
    private EmsInfoMapper emsInfoMapper;

    /**
     * 查询信号机制造商
     *
     * @param ID 信号机制造商主键
     * @return 信号机制造商
     */
    @Override
    public EmsInfo selectEmsInfoByID(Long ID)
    {
        return emsInfoMapper.selectEmsInfoByID(ID);
    }

    /**
     * 查询信号机制造商列表
     *
     * @param emsInfo 信号机制造商
     * @return 信号机制造商
     */
    @Override
    public List<EmsInfo> selectEmsInfoList(EmsInfo emsInfo)
    {
        return emsInfoMapper.selectEmsInfoList(emsInfo);
    }

    /**
     * 新增信号机制造商
     *
     * @param emsInfo 信号机制造商
     * @return 结果
     */
    @Override
    public int insertEmsInfo(EmsInfo emsInfo)
    {
        return emsInfoMapper.insertEmsInfo(emsInfo);
    }

    /**
     * 修改信号机制造商
     *
     * @param emsInfo 信号机制造商
     * @return 结果
     */
    @Override
    public int updateEmsInfo(EmsInfo emsInfo)
    {
        return emsInfoMapper.updateEmsInfo(emsInfo);
    }

    /**
     * 批量删除信号机制造商
     *
     * @param IDs 需要删除的信号机制造商主键
     * @return 结果
     */
    @Override
    public int deleteEmsInfoByIDs(Long[] IDs)
    {
        return emsInfoMapper.deleteEmsInfoByIDs(IDs);
    }

    /**
     * 删除信号机制造商信息
     *
     * @param ID 信号机制造商主键
     * @return 结果
     */
    @Override
    public int deleteEmsInfoByID(Long ID)
    {
        return emsInfoMapper.deleteEmsInfoByID(ID);
    }
}
