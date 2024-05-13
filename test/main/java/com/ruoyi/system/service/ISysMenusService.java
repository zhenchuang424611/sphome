package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.SysMenus;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface ISysMenusService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public SysMenus selectSysMenusByID(Long ID);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param sysMenus 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SysMenus> selectSysMenusList(SysMenus sysMenus);

    /**
     * 新增【请填写功能名称】
     * 
     * @param sysMenus 【请填写功能名称】
     * @return 结果
     */
    public int insertSysMenus(SysMenus sysMenus);

    /**
     * 修改【请填写功能名称】
     * 
     * @param sysMenus 【请填写功能名称】
     * @return 结果
     */
    public int updateSysMenus(SysMenus sysMenus);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteSysMenusByIDs(Long[] IDs);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSysMenusByID(Long ID);
}
