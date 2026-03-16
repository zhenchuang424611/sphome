package com.ruoyi.tree.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.tree.mapper.TreeMapper;
import com.ruoyi.tree.domain.Tree;
import com.ruoyi.tree.service.ITreeService;

/**
 * 树Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-06-27
 */
@Service
public class TreeServiceImpl implements ITreeService 
{
    @Autowired
    private TreeMapper treeMapper;

    /**
     * 查询树
     * 
     * @param id 树主键
     * @return 树
     */
    @Override
    public Tree selectTreeById(Long id)
    {
        return treeMapper.selectTreeById(id);
    }

    /**
     * 查询树列表
     * 
     * @param tree 树
     * @return 树
     */
    @Override
    public List<Tree> selectTreeList(Tree tree)
    {
        return treeMapper.selectTreeList(tree);
    }

    /**
     * 新增树
     * 
     * @param tree 树
     * @return 结果
     */
    @Override
    public int insertTree(Tree tree)
    {
        return treeMapper.insertTree(tree);
    }

    /**
     * 修改树
     * 
     * @param tree 树
     * @return 结果
     */
    @Override
    public int updateTree(Tree tree)
    {
        return treeMapper.updateTree(tree);
    }

    /**
     * 批量删除树
     * 
     * @param ids 需要删除的树主键
     * @return 结果
     */
    @Override
    public int deleteTreeByIds(Long[] ids)
    {
        return treeMapper.deleteTreeByIds(ids);
    }

    /**
     * 删除树信息
     * 
     * @param id 树主键
     * @return 结果
     */
    @Override
    public int deleteTreeById(Long id)
    {
        return treeMapper.deleteTreeById(id);
    }
}
