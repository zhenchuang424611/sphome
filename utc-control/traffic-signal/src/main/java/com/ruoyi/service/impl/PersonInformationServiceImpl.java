package com.ruoyi.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.PersonInformationMapper;
import com.ruoyi.domain.PersonInformation;
import com.ruoyi.service.IPersonInformationService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 *
 * @date 2024-10-27
 */
@Service
public class PersonInformationServiceImpl implements IPersonInformationService 
{
    @Autowired
    private PersonInformationMapper personInformationMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param name 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public List<PersonInformation> selectPersonInformationByName(String name)
    {
        return personInformationMapper.selectPersonInformationByName(name);
    }

    @Override
    public List<PersonInformation> selectPersonInformationByExamId(Long examId){
        return personInformationMapper.selectPersonInformationByExamId(examId);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param personInformation 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<PersonInformation> selectPersonInformationList(PersonInformation personInformation)
    {
        return personInformationMapper.selectPersonInformationList(personInformation);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param personInformation 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertPersonInformation(PersonInformation personInformation)
    {
        return personInformationMapper.insertPersonInformation(personInformation);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param personInformation 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updatePersonInformation(PersonInformation personInformation)
    {
        return personInformationMapper.updatePersonInformation(personInformation);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param names 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deletePersonInformationByNames(String[] names)
    {
        return personInformationMapper.deletePersonInformationByNames(names);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param name 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deletePersonInformationByName(String name)
    {
        return personInformationMapper.deletePersonInformationByName(name);
    }
}
