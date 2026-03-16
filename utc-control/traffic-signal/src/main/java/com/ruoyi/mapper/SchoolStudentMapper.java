package com.ruoyi.mapper;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.ruoyi.domain.SchoolStudent;
import org.apache.ibatis.annotations.Param;

/**
 * 【请填写功能名称】Mapper接口
 *
 *
 * @date 2024-10-31
 */
public interface SchoolStudentMapper
{
    /**
     * 查询【请填写功能名称】
     *
     * @param schoolId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public List<SchoolStudent> selectSchoolStudentBySchoolId(Long schoolId);

    /**
     * 根据姓名查询
     */
    public List<SchoolStudent> selectSchoolStudentByName(String name);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param schoolStudent 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SchoolStudent> selectSchoolStudentList(SchoolStudent schoolStudent);

    /**
     * 新增【请填写功能名称】
     *
     * @param schoolStudent 【请填写功能名称】
     * @return 结果
     */
    public int insertSchoolStudent(SchoolStudent schoolStudent);

    /**
     * 修改【请填写功能名称】
     *
     * @param schoolStudent 【请填写功能名称】
     * @return 结果
     */
    public int updateSchoolStudent(SchoolStudent schoolStudent);

    /**
     * 删除【请填写功能名称】
     *
     * @param schoolId 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSchoolStudentBySchoolId(Long schoolId);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param schoolIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSchoolStudentBySchoolIds(Long[] schoolIds);

    /**
     * 删除指定学生
     */
    public int deleteSchoolStudentByNameAndSchoolId(@Param("schoolId")Long schoolId, @Param("studentName")String studentName);
}
