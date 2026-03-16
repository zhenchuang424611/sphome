package com.ruoyi.mapper;

import java.util.List;
import com.ruoyi.domain.PersonInformation;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * 
 * @date 2024-10-27
 */
public interface PersonInformationMapper 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param name 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public List<PersonInformation> selectPersonInformationByName(String name);

    public List<PersonInformation> selectPersonInformationByExamId(Long examId);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param personInformation 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<PersonInformation> selectPersonInformationList(PersonInformation personInformation);

    /**
     * 新增【请填写功能名称】
     * 
     * @param personInformation 【请填写功能名称】
     * @return 结果
     */
    public int insertPersonInformation(PersonInformation personInformation);

    /**
     * 修改【请填写功能名称】
     * 
     * @param personInformation 【请填写功能名称】
     * @return 结果
     */
    public int updatePersonInformation(PersonInformation personInformation);

    /**
     * 删除【请填写功能名称】
     * 
     * @param name 【请填写功能名称】主键
     * @return 结果
     */
    public int deletePersonInformationByName(String name);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param names 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePersonInformationByNames(String[] names);
}
