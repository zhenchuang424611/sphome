package com.ruoyi.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.BaseBranchesMapper;
import com.ruoyi.domain.BaseBranches;
import com.ruoyi.service.IBaseBranchesService;

/**
 * 分支信息Service业务层处理
 *
 * @author ruoyi
 * @date 2024-06-24
 */
@Service
public class BaseBranchesServiceImpl implements IBaseBranchesService
{
    @Autowired
    private BaseBranchesMapper baseBranchesMapper;

    /**
     * 查询分支信息
     *
     * @param ID 分支信息主键
     * @return 分支信息
     */
    @Override
    public BaseBranches selectBaseBranchesByID(Long ID)
    {
        return baseBranchesMapper.selectBaseBranchesByID(ID);
    }

    /**
     * 查询分支信息列表
     *
     * @param baseBranches 分支信息
     * @return 分支信息
     */
    @Override
    public List<BaseBranches> selectBaseBranchesList(BaseBranches baseBranches)
    {
        return baseBranchesMapper.selectBaseBranchesList(baseBranches);
    }

    /**
     * 查询当前路口有多少分支
     */
    @Override
    public List<BaseBranches> selectBaseBranchesByCrossId(String crossId){
        return baseBranchesMapper.selectBaseBranchesByCrossId(crossId);
    }

    /**
     * 新增分支信息
     *
     * @param baseBranches 分支信息
     * @return 结果
     */
    @Override
    public int insertBaseBranches(BaseBranches baseBranches)
    {
        baseBranches.setCreateTime(DateUtils.getNowDate());
        // 添加新的分支，默认设置该分支顺序为最后
        if(baseBranches.getBranchOrder() == null){
            Long order = baseBranchesMapper.selectMaxBranchOrderByCrossId(baseBranches.getCrossId());
            if(order == null){
                baseBranches.setBranchOrder(1L);
            }else{
                baseBranches.setBranchOrder(order + 1);
            }
        }
        return baseBranchesMapper.insertBaseBranches(baseBranches);
    }

    /**
     * 修改分支信息
     *
     * @param baseBranches 分支信息
     * @return 结果
     */
    @Override
    public int updateBaseBranches(BaseBranches baseBranches)
    {
        baseBranches.setUpdateTime(DateUtils.getNowDate());
        return baseBranchesMapper.updateBaseBranches(baseBranches);
    }

    /**
     * 批量删除分支信息
     *
     * @param IDs 需要删除的分支信息主键
     * @return 结果
     */
    @Override
    public int deleteBaseBranchesByIDs(Long[] IDs)
    {
        return baseBranchesMapper.deleteBaseBranchesByIDs(IDs);
    }

    /**
     * 删除分支信息信息
     *
     * @param ID 分支信息主键
     * @return 结果
     */
    @Override
    public int deleteBaseBranchesByID(Long ID)
    {
        return baseBranchesMapper.deleteBaseBranchesByID(ID);
    }

    /**
     * 根据路口id删除分支
     */
    @Override
    public int deleteBranchByCrossId(String crossId) {
        return baseBranchesMapper.deleteBranchByCrossId(crossId);
    }

    /**
     * 根据起点路口ID和终点路口ID删除分支信息
     */
    @Override
    public int deleteBaseBranchByCrossIds(String crossId, String desCrossId){
        Map<String, String> params = new HashMap<>();
        params.put("crossId", crossId);
        params.put("desCrossId", desCrossId);
        return baseBranchesMapper.deleteBaseBranchByCrossIds(params);
    }

}
