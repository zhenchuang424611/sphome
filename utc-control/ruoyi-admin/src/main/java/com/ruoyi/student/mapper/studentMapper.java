package com.ruoyi.student.mapper;

import java.util.List;
import com.ruoyi.student.domain.student;

/**
 * 信息管理Mapper接口
 * 
 * @author ruoyi
 * @date 2025-06-30
 */
public interface studentMapper 
{
    /**
     * 查询信息管理
     * 
     * @param id 信息管理主键
     * @return 信息管理
     */
    public student selectstudentById(Long id);

    /**
     * 查询信息管理列表
     * 
     * @param student 信息管理
     * @return 信息管理集合
     */
    public List<student> selectstudentList(student student);

    /**
     * 新增信息管理
     * 
     * @param student 信息管理
     * @return 结果
     */
    public int insertstudent(student student);

    /**
     * 修改信息管理
     * 
     * @param student 信息管理
     * @return 结果
     */
    public int updatestudent(student student);

    /**
     * 删除信息管理
     * 
     * @param id 信息管理主键
     * @return 结果
     */
    public int deletestudentById(Long id);

    /**
     * 批量删除信息管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletestudentByIds(Long[] ids);
}
