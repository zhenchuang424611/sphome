package com.ruoyi.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.SchoolListMapper;
import com.ruoyi.domain.SchoolList;
import com.ruoyi.service.ISchoolListService;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * 
 * @date 2024-10-31
 */
@Service
public class SchoolListServiceImpl implements ISchoolListService
{
    @Autowired
    private SchoolListMapper schoolListMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param schoolId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public SchoolList selectSchoolListBySchoolId(Long schoolId)
    {
        return schoolListMapper.selectSchoolListBySchoolId(schoolId);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param schoolList 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<SchoolList> selectSchoolListList(SchoolList schoolList)
    {
        return schoolListMapper.selectSchoolListList(schoolList);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param schoolList 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertSchoolList(SchoolList schoolList)
    {
        return schoolListMapper.insertSchoolList(schoolList);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param schoolList 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateSchoolList(SchoolList schoolList)
    {
        return schoolListMapper.updateSchoolList(schoolList);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param schoolIds 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSchoolListBySchoolIds(Long[] schoolIds)
    {
        return schoolListMapper.deleteSchoolListBySchoolIds(schoolIds);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param schoolId 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSchoolListBySchoolId(Long schoolId)
    {
        return schoolListMapper.deleteSchoolListBySchoolId(schoolId);
    }
}
