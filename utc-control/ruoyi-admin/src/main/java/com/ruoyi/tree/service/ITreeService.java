package com.ruoyi.tree.service;

import java.util.List;
import com.ruoyi.tree.domain.Tree;

/**
 * 树Service接口
 * 
 * @author ruoyi
 * @date 2025-06-27
 */
public interface ITreeService 
{
    /**
     * 查询树
     * 
     * @param id 树主键
     * @return 树
     */
    public Tree selectTreeById(Long id);

    /**
     * 查询树列表
     * 
     * @param tree 树
     * @return 树集合
     */
    public List<Tree> selectTreeList(Tree tree);

    /**
     * 新增树
     * 
     * @param tree 树
     * @return 结果
     */
    public int insertTree(Tree tree);

    /**
     * 修改树
     * 
     * @param tree 树
     * @return 结果
     */
    public int updateTree(Tree tree);

    /**
     * 批量删除树
     * 
     * @param ids 需要删除的树主键集合
     * @return 结果
     */
    public int deleteTreeByIds(Long[] ids);

    /**
     * 删除树信息
     * 
     * @param id 树主键
     * @return 结果
     */
    public int deleteTreeById(Long id);
}
