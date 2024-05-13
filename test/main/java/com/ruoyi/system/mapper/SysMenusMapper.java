package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.SysMenus;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface SysMenusMapper 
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
     * 删除【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSysMenusByID(Long ID);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysMenusByIDs(Long[] IDs);
}
