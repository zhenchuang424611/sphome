package com.ruoyi.system.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.common.core.domain.entity.SysArea;

/**
 * 部门管理 数据层
 *
 * @author ruoyi
 */
public interface SysAreaMapper
{
    /**
     * 查询部门管理数据
     *
     * @param area 部门信息
     * @return 部门信息集合
     */
    public List<SysArea> selectAreaList(SysArea area);

    /**
     * 根据角色ID查询部门树信息
     *
     * @param roleId 角色ID
     * @param areaCheckStrictly 部门树选择项是否关联显示
     * @return 选中部门列表
     */
    public List<Long> selectAreaListByRoleId(@Param("roleId") Long roleId, @Param("areaCheckStrictly") boolean areaCheckStrictly);

    /**
     * 根据部门ID查询信息
     *
     * @param areaId 部门ID
     * @return 部门信息
     */
    public SysArea selectAreaById(Long areaId);

    /**
     * 根据部门名称查询ID
     */
    public Long selectAreaIdByAreaName(String areaName);

    /**
     * 根据ID查询所有子部门
     *
     * @param areaId 部门ID
     * @return 部门列表
     */
    public List<SysArea> selectChildrenAreaById(Long areaId);

    /**
     * 根据ID查询所有子部门（正常状态）
     *
     * @param areaId 部门ID
     * @return 子部门数
     */
    public int selectNormalChildrenAreaById(Long areaId);

    /**
     * 是否存在子节点
     *
     * @param areaId 部门ID
     * @return 结果
     */
    public int hasChildByAreaId(Long areaId);

    /**
     * 查询部门是否存在用户
     *
     * @param areaId 部门ID
     * @return 结果
     */
    public int checkAreaExistUser(Long areaId);

    /**
     * 校验部门名称是否唯一
     *
     * @param areaName 部门名称
     * @param parentId 父部门ID
     * @return 结果
     */
    public SysArea checkAreaNameUnique(@Param("areaName") String areaName, @Param("parentId") Long parentId);

    /**
     * 新增部门信息
     *
     * @param area 部门信息
     * @return 结果
     */
    public int insertArea(SysArea area);

    /**
     * 修改部门信息
     *
     * @param area 部门信息
     * @return 结果
     */
    public int updateArea(SysArea area);

    /**
     * 修改所在部门正常状态
     *
     * @param areaIds 部门ID组
     */
    public void updateAreaStatusNormal(Long[] areaIds);

    /**
     * 修改子元素关系
     *
     * @param areas 子元素
     * @return 结果
     */
    public int updateAreaChildren(@Param("areas") List<SysArea> areas);

    /**
     * 删除部门管理信息
     *
     * @param areaId 部门ID
     * @return 结果
     */
    public int deleteAreaById(Long areaId);
}
