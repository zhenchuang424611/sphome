package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.EmsInfoMapper;
import com.ruoyi.system.domain.EmsInfo;
import com.ruoyi.system.service.IEmsInfoService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class EmsInfoServiceImpl implements IEmsInfoService 
{
    @Autowired
    private EmsInfoMapper emsInfoMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public EmsInfo selectEmsInfoByID(Long ID)
    {
        return emsInfoMapper.selectEmsInfoByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param emsInfo 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<EmsInfo> selectEmsInfoList(EmsInfo emsInfo)
    {
        return emsInfoMapper.selectEmsInfoList(emsInfo);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param emsInfo 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertEmsInfo(EmsInfo emsInfo)
    {
        return emsInfoMapper.insertEmsInfo(emsInfo);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param emsInfo 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateEmsInfo(EmsInfo emsInfo)
    {
        return emsInfoMapper.updateEmsInfo(emsInfo);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteEmsInfoByIDs(Long[] IDs)
    {
        return emsInfoMapper.deleteEmsInfoByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteEmsInfoByID(Long ID)
    {
        return emsInfoMapper.deleteEmsInfoByID(ID);
    }
}
