package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SysMenusMapper;
import com.ruoyi.system.domain.SysMenus;
import com.ruoyi.system.service.ISysMenusService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
@Service
public class SysMenusServiceImpl implements ISysMenusService 
{
    @Autowired
    private SysMenusMapper sysMenusMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public SysMenus selectSysMenusByID(Long ID)
    {
        return sysMenusMapper.selectSysMenusByID(ID);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param sysMenus 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<SysMenus> selectSysMenusList(SysMenus sysMenus)
    {
        return sysMenusMapper.selectSysMenusList(sysMenus);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param sysMenus 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertSysMenus(SysMenus sysMenus)
    {
        return sysMenusMapper.insertSysMenus(sysMenus);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param sysMenus 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateSysMenus(SysMenus sysMenus)
    {
        return sysMenusMapper.updateSysMenus(sysMenus);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSysMenusByIDs(Long[] IDs)
    {
        return sysMenusMapper.deleteSysMenusByIDs(IDs);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSysMenusByID(Long ID)
    {
        return sysMenusMapper.deleteSysMenusByID(ID);
    }
}
