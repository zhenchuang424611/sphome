package com.ruoyi.student.service;

import java.util.List;
import com.ruoyi.student.domain.student;

/**
 * 信息管理Service接口
 * 
 * @author ruoyi
 * @date 2025-06-30
 */
public interface IstudentService 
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
     * 批量删除信息管理
     * 
     * @param ids 需要删除的信息管理主键集合
     * @return 结果
     */
    public int deletestudentByIds(Long[] ids);

    /**
     * 删除信息管理信息
     * 
     * @param id 信息管理主键
     * @return 结果
     */
    public int deletestudentById(Long id);
}
