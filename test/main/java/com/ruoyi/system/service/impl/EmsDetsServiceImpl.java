package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.EmsDetsMapper;
import com.ruoyi.system.domain.EmsDets;
import com.ruoyi.system.service.IEmsDetsService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class EmsDetsServiceImpl implements IEmsDetsService 
{
    @Autowired
    private EmsDetsMapper emsDetsMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public EmsDets selectEmsDetsByID(String ID)
    {
        return emsDetsMapper.selectEmsDetsByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param emsDets 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<EmsDets> selectEmsDetsList(EmsDets emsDets)
    {
        return emsDetsMapper.selectEmsDetsList(emsDets);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param emsDets 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertEmsDets(EmsDets emsDets)
    {
        return emsDetsMapper.insertEmsDets(emsDets);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param emsDets 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateEmsDets(EmsDets emsDets)
    {
        emsDets.setUpdateTime(DateUtils.getNowDate());
        return emsDetsMapper.updateEmsDets(emsDets);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteEmsDetsByIDs(String[] IDs)
    {
        return emsDetsMapper.deleteEmsDetsByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteEmsDetsByID(String ID)
    {
        return emsDetsMapper.deleteEmsDetsByID(ID);
    }
}
