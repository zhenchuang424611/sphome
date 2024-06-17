package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.common.core.domain.TreeSelect;
import com.ruoyi.common.core.domain.entity.SysArea;

/**
 * 部门管理 服务层
 *
 * @author ruoyi
 */
public interface ISysAreaService
{
    /**
     * 查询部门管理数据
     *
     * @param Area 部门信息
     * @return 部门信息集合
     */
    public List<SysArea> selectAreaList(SysArea area);

    /**
     * 查询部门树结构信息
     *
     * @param Area 部门信息
     * @return 部门树信息集合
     */
    public List<TreeSelect> selectAreaTreeList(SysArea area);

    /**
     * 构建前端所需要树结构
     *
     * @param Areas 部门列表
     * @return 树结构列表
     */
    public List<SysArea> buildAreaTree(List<SysArea> areas);

    /**
     * 构建前端所需要下拉树结构
     *
     * @param Areas 部门列表
     * @return 下拉树结构列表
     */
    public List<TreeSelect> buildAreaTreeSelect(List<SysArea> areas);

    /**
     * 根据角色ID查询部门树信息
     *
     * @param roleId 角色ID
     * @return 选中部门列表
     */
    public List<Long> selectAreaListByRoleId(Long roleId);

    /**
     * 根据部门ID查询信息
     *
     * @param AreaId 部门ID
     * @return 部门信息
     */
    public SysArea selectAreaById(Long areaId);

    /**
     * 根据ID查询所有子部门（正常状态）
     *
     * @param AreaId 部门ID
     * @return 子部门数
     */
    public int selectNormalChildrenAreaById(Long areaId);

    /**
     * 是否存在部门子节点
     *
     * @param AreaId 部门ID
     * @return 结果
     */
    public boolean hasChildByAreaId(Long areaId);

    /**
     * 查询部门是否存在用户
     *
     * @param AreaId 部门ID
     * @return 结果 true 存在 false 不存在
     */
    public boolean checkAreaExistUser(Long areaId);

    /**
     * 校验部门名称是否唯一
     *
     * @param Area 部门信息
     * @return 结果
     */
    public boolean checkAreaNameUnique(SysArea area);

    /**
     * 校验部门是否有数据权限
     *
     * @param AreaId 部门id
     */
    public void checkAreaDataScope(Long areaId);

    /**
     * 新增保存部门信息
     *
     * @param Area 部门信息
     * @return 结果
     */
    public int insertArea(SysArea area);

    /**
     * 修改保存部门信息
     *
     * @param Area 部门信息
     * @return 结果
     */
    public int updateArea(SysArea area);

    /**
     * 删除部门管理信息
     *
     * @param AreaId 部门ID
     * @return 结果
     */
    public int deleteAreaById(Long areaId);
}
