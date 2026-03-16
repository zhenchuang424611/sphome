package com.ruoyi.student.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.student.mapper.studentMapper;
import com.ruoyi.student.domain.student;
import com.ruoyi.student.service.IstudentService;

/**
 * 信息管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-06-30
 */
@Service
public class studentServiceImpl implements IstudentService 
{
    @Autowired
    private studentMapper studentMapper;

    /**
     * 查询信息管理
     * 
     * @param id 信息管理主键
     * @return 信息管理
     */
    @Override
    public student selectstudentById(Long id)
    {
        return studentMapper.selectstudentById(id);
    }

    /**
     * 查询信息管理列表
     * 
     * @param student 信息管理
     * @return 信息管理
     */
    @Override
    public List<student> selectstudentList(student student)
    {
        return studentMapper.selectstudentList(student);
    }

    /**
     * 新增信息管理
     * 
     * @param student 信息管理
     * @return 结果
     */
    @Override
    public int insertstudent(student student)
    {
        return studentMapper.insertstudent(student);
    }

    /**
     * 修改信息管理
     * 
     * @param student 信息管理
     * @return 结果
     */
    @Override
    public int updatestudent(student student)
    {
        return studentMapper.updatestudent(student);
    }

    /**
     * 批量删除信息管理
     * 
     * @param ids 需要删除的信息管理主键
     * @return 结果
     */
    @Override
    public int deletestudentByIds(Long[] ids)
    {
        return studentMapper.deletestudentByIds(ids);
    }

    /**
     * 删除信息管理信息
     * 
     * @param id 信息管理主键
     * @return 结果
     */
    @Override
    public int deletestudentById(Long id)
    {
        return studentMapper.deletestudentById(id);
    }
}
