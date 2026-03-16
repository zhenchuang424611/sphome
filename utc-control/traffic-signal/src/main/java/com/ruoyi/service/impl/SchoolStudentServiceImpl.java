package com.ruoyi.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.SchoolStudentMapper;
import com.ruoyi.domain.SchoolStudent;
import com.ruoyi.service.ISchoolStudentService;

/**
 * 【请填写功能名称】Service业务层处理
 *
 *
 * @date 2024-10-31
 */
@Service
public class SchoolStudentServiceImpl implements ISchoolStudentService
{
    @Autowired
    private SchoolStudentMapper schoolStudentMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param schoolId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public List<SchoolStudent> selectSchoolStudentBySchoolId(Long schoolId)
    {
        return schoolStudentMapper.selectSchoolStudentBySchoolId(schoolId);
    }

    /**
     * 根据姓名查询
     */
    @Override
    public List<SchoolStudent> selectSchoolStudentByName(String name) {
        return schoolStudentMapper.selectSchoolStudentByName(name);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param schoolStudent 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<SchoolStudent> selectSchoolStudentList(SchoolStudent schoolStudent)
    {
        return schoolStudentMapper.selectSchoolStudentList(schoolStudent);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param schoolStudent 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertSchoolStudent(SchoolStudent schoolStudent)
    {
        return schoolStudentMapper.insertSchoolStudent(schoolStudent);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param schoolStudent 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateSchoolStudent(SchoolStudent schoolStudent)
    {
        return schoolStudentMapper.updateSchoolStudent(schoolStudent);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param schoolIds 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSchoolStudentBySchoolIds(Long[] schoolIds)
    {
        return schoolStudentMapper.deleteSchoolStudentBySchoolIds(schoolIds);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param schoolId 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSchoolStudentBySchoolId(Long schoolId)
    {
        return schoolStudentMapper.deleteSchoolStudentBySchoolId(schoolId);
    }


    /**
     * 删除指定的学生
     */
    @Override
    public int deleteSchoolStudentByNameAndSchoolId(@Param("schoolId")Long schoolId, @Param("studentName")String studentName) {
//        Map<String, Object> params = new HashMap<>();
//        params.put("schoolId", schoolId);
//        params.put("studentName", studentName);
        return schoolStudentMapper.deleteSchoolStudentByNameAndSchoolId(schoolId, studentName);
    }
}
