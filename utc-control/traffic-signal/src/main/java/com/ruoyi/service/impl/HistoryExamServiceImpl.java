package com.ruoyi.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.HistoryExamMapper;
import com.ruoyi.domain.HistoryExam;
import com.ruoyi.service.IHistoryExamService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 *
 * @date 2024-10-27
 */
@Service
public class HistoryExamServiceImpl implements IHistoryExamService 
{
    @Autowired
    private HistoryExamMapper historyExamMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public HistoryExam selectHistoryExamById(Integer id)
    {
        return historyExamMapper.selectHistoryExamById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param historyExam 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<HistoryExam> selectHistoryExamList(HistoryExam historyExam)
    {
        return historyExamMapper.selectHistoryExamList(historyExam);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param historyExam 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertHistoryExam(HistoryExam historyExam)
    {
        return historyExamMapper.insertHistoryExam(historyExam);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param historyExam 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateHistoryExam(HistoryExam historyExam)
    {
        return historyExamMapper.updateHistoryExam(historyExam);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteHistoryExamByIds(Integer[] ids)
    {
        return historyExamMapper.deleteHistoryExamByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteHistoryExamById(Integer id)
    {
        return historyExamMapper.deleteHistoryExamById(id);
    }
}
