package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.BizEmil;

/**
 * 测试2Service接口
 * 
 * @author ruoyi
 * @date 2025-06-27
 */
public interface IBizEmilService 
{
    /**
     * 查询测试2
     * 
     * @param bookId 测试2主键
     * @return 测试2
     */
    public BizEmil selectBizEmilByBookId(Long bookId);

    /**
     * 查询测试2列表
     * 
     * @param bizEmil 测试2
     * @return 测试2集合
     */
    public List<BizEmil> selectBizEmilList(BizEmil bizEmil);

    /**
     * 新增测试2
     * 
     * @param bizEmil 测试2
     * @return 结果
     */
    public int insertBizEmil(BizEmil bizEmil);

    /**
     * 修改测试2
     * 
     * @param bizEmil 测试2
     * @return 结果
     */
    public int updateBizEmil(BizEmil bizEmil);

    /**
     * 批量删除测试2
     * 
     * @param bookIds 需要删除的测试2主键集合
     * @return 结果
     */
    public int deleteBizEmilByBookIds(Long[] bookIds);

    /**
     * 删除测试2信息
     * 
     * @param bookId 测试2主键
     * @return 结果
     */
    public int deleteBizEmilByBookId(Long bookId);
}
