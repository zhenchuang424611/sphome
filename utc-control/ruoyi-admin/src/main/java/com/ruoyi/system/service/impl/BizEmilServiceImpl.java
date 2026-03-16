package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BizEmilMapper;
import com.ruoyi.system.domain.BizEmil;
import com.ruoyi.system.service.IBizEmilService;

/**
 * 测试2Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-06-27
 */
@Service
public class BizEmilServiceImpl implements IBizEmilService 
{
    @Autowired
    private BizEmilMapper bizEmilMapper;

    /**
     * 查询测试2
     * 
     * @param bookId 测试2主键
     * @return 测试2
     */
    @Override
    public BizEmil selectBizEmilByBookId(Long bookId)
    {
        return bizEmilMapper.selectBizEmilByBookId(bookId);
    }

    /**
     * 查询测试2列表
     * 
     * @param bizEmil 测试2
     * @return 测试2
     */
    @Override
    public List<BizEmil> selectBizEmilList(BizEmil bizEmil)
    {
        return bizEmilMapper.selectBizEmilList(bizEmil);
    }

    /**
     * 新增测试2
     * 
     * @param bizEmil 测试2
     * @return 结果
     */
    @Override
    public int insertBizEmil(BizEmil bizEmil)
    {
        bizEmil.setCreateTime(DateUtils.getNowDate());
        return bizEmilMapper.insertBizEmil(bizEmil);
    }

    /**
     * 修改测试2
     * 
     * @param bizEmil 测试2
     * @return 结果
     */
    @Override
    public int updateBizEmil(BizEmil bizEmil)
    {
        return bizEmilMapper.updateBizEmil(bizEmil);
    }

    /**
     * 批量删除测试2
     * 
     * @param bookIds 需要删除的测试2主键
     * @return 结果
     */
    @Override
    public int deleteBizEmilByBookIds(Long[] bookIds)
    {
        return bizEmilMapper.deleteBizEmilByBookIds(bookIds);
    }

    /**
     * 删除测试2信息
     * 
     * @param bookId 测试2主键
     * @return 结果
     */
    @Override
    public int deleteBizEmilByBookId(Long bookId)
    {
        return bizEmilMapper.deleteBizEmilByBookId(bookId);
    }
}
