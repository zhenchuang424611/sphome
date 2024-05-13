package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.SysGroups;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-07
 */
public interface SysGroupsMapper 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public SysGroups selectSysGroupsByID(Long ID);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param sysGroups 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SysGroups> selectSysGroupsList(SysGroups sysGroups);

    /**
     * 新增【请填写功能名称】
     * 
     * @param sysGroups 【请填写功能名称】
     * @return 结果
     */
    public int insertSysGroups(SysGroups sysGroups);

    /**
     * 修改【请填写功能名称】
     * 
     * @param sysGroups 【请填写功能名称】
     * @return 结果
     */
    public int updateSysGroups(SysGroups sysGroups);

    /**
     * 删除【请填写功能名称】
     * 
     * @param ID 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSysGroupsByID(Long ID);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysGroupsByIDs(Long[] IDs);
}
