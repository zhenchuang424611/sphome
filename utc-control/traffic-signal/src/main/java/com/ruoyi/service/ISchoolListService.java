package com.ruoyi.service;

import java.util.List;
import com.ruoyi.domain.SchoolList;

/**
 * 【请填写功能名称】Service接口
 *
 *
 * @date 2024-10-31
 */
public interface ISchoolListService
{
    /**
     * 查询【请填写功能名称】
     *
     * @param schoolId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public SchoolList selectSchoolListBySchoolId(Long schoolId);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param schoolList 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SchoolList> selectSchoolListList(SchoolList schoolList);

    /**
     * 新增【请填写功能名称】
     *
     * @param schoolList 【请填写功能名称】
     * @return 结果
     */
    public int insertSchoolList(SchoolList schoolList);

    /**
     * 修改【请填写功能名称】
     *
     * @param schoolList 【请填写功能名称】
     * @return 结果
     */
    public int updateSchoolList(SchoolList schoolList);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param schoolIds 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteSchoolListBySchoolIds(Long[] schoolIds);

    /**
     * 删除【请填写功能名称】信息
     *
     * @param schoolId 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSchoolListBySchoolId(Long schoolId);
}
