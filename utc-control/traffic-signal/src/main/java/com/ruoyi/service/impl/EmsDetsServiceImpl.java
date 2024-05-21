package com.ruoyi.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.EmsDetsMapper;
import com.ruoyi.domain.EmsDets;
import com.ruoyi.service.IEmsDetsService;

/**
 * 检测器Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class EmsDetsServiceImpl implements IEmsDetsService
{
    @Autowired
    private EmsDetsMapper emsDetsMapper;

    /**
     * 查询检测器
     *
     * @param ID 检测器主键
     * @return 检测器
     */
    @Override
    public EmsDets selectEmsDetsByID(Long ID)
    {
        return emsDetsMapper.selectEmsDetsByID(ID);
    }

    /**
     * 查询检测器列表
     *
     * @param emsDets 检测器
     * @return 检测器
     */
    @Override
    public List<EmsDets> selectEmsDetsList(EmsDets emsDets)
    {
        return emsDetsMapper.selectEmsDetsList(emsDets);
    }

    /**
     * 新增检测器
     *
     * @param emsDets 检测器
     * @return 结果
     */
    @Override
    public int insertEmsDets(EmsDets emsDets)
    {
        return emsDetsMapper.insertEmsDets(emsDets);
    }

    /**
     * 修改检测器
     *
     * @param emsDets 检测器
     * @return 结果
     */
    @Override
    public int updateEmsDets(EmsDets emsDets)
    {
        emsDets.setUpdateTime(DateUtils.getNowDate());
        return emsDetsMapper.updateEmsDets(emsDets);
    }

    /**
     * 批量删除检测器
     *
     * @param IDs 需要删除的检测器主键
     * @return 结果
     */
    @Override
    public int deleteEmsDetsByIDs(Long[] IDs)
    {
        return emsDetsMapper.deleteEmsDetsByIDs(IDs);
    }

    /**
     * 删除检测器信息
     *
     * @param ID 检测器主键
     * @return 结果
     */
    @Override
    public int deleteEmsDetsByID(Long ID)
    {
        return emsDetsMapper.deleteEmsDetsByID(ID);
    }
}
