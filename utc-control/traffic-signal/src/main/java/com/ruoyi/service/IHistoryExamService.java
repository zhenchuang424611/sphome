package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.HistoryExam;

/**
 * 【请填写功能名称】Service接口
 * 
 *
 * @date 2024-10-27
 */
public interface IHistoryExamService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public HistoryExam selectHistoryExamById(Integer id);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param historyExam 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<HistoryExam> selectHistoryExamList(HistoryExam historyExam);

    /**
     * 新增【请填写功能名称】
     * 
     * @param historyExam 【请填写功能名称】
     * @return 结果
     */
    public int insertHistoryExam(HistoryExam historyExam);

    /**
     * 修改【请填写功能名称】
     * 
     * @param historyExam 【请填写功能名称】
     * @return 结果
     */
    public int updateHistoryExam(HistoryExam historyExam);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteHistoryExamByIds(Integer[] ids);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteHistoryExamById(Integer id);
}
