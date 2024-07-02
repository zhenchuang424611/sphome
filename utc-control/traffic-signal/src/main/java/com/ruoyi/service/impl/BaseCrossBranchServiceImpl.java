package com.ruoyi.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.BaseCrossBranchMapper;
import com.ruoyi.domain.BaseCrossBranch;
import com.ruoyi.service.IBaseCrossBranchService;

/**
 * 路网信息Service业务层处理
 *
 * @author ruoyi
 * @date 2024-07-02
 */
@Service
public class BaseCrossBranchServiceImpl implements IBaseCrossBranchService
{
    @Autowired
    private BaseCrossBranchMapper baseCrossBranchMapper;

    /**
     * 查询路网信息
     *
     * @param crossId1 路网信息主键
     * @return 路网信息
     */
    @Override
    public BaseCrossBranch selectBaseCrossBranchByCrossId1(String crossId1)
    {
        return baseCrossBranchMapper.selectBaseCrossBranchByCrossId1(crossId1);
    }

    /**
     * 查询路网信息列表
     *
     * @param baseCrossBranch 路网信息
     * @return 路网信息
     */
    @Override
    public List<BaseCrossBranch> selectBaseCrossBranchList(BaseCrossBranch baseCrossBranch)
    {
        return baseCrossBranchMapper.selectBaseCrossBranchList(baseCrossBranch);
    }

    /**
     * 查询crossId出现在cross_id1和cross_id2的所有BaseCrossBranch
     */
    @Override
    public List<BaseCrossBranch> selectBaseCrossBranchByCrossId(String crossId){
        return baseCrossBranchMapper.selectBaseCrossBranchByCrossId(crossId);
    }

    /**
     * 新增路网信息
     *
     * @param baseCrossBranch 路网信息
     * @return 结果
     */
    @Override
    public int insertBaseCrossBranch(BaseCrossBranch baseCrossBranch)
    {
        baseCrossBranch.setCreateTime(DateUtils.getNowDate());
        return baseCrossBranchMapper.insertBaseCrossBranch(baseCrossBranch);
    }

    /**
     * 修改路网信息
     *
     * @param baseCrossBranch 路网信息
     * @return 结果
     */
    @Override
    public int updateBaseCrossBranch(BaseCrossBranch baseCrossBranch)
    {
        baseCrossBranch.setUpdateTime(DateUtils.getNowDate());
        return baseCrossBranchMapper.updateBaseCrossBranch(baseCrossBranch);
    }

    /**
     * 批量删除路网信息
     *
     * @param crossId1s 需要删除的路网信息主键
     * @return 结果
     */
    @Override
    public int deleteBaseCrossBranchByCrossId1s(String[] crossId1s)
    {
        return baseCrossBranchMapper.deleteBaseCrossBranchByCrossId1s(crossId1s);
    }

    /**
     * 删除路网信息信息
     *
     * @param crossId1 路网信息主键
     * @return 结果
     */
    @Override
    public int deleteBaseCrossBranchByCrossId1(String crossId1)
    {
        return baseCrossBranchMapper.deleteBaseCrossBranchByCrossId1(crossId1);
    }

    /**
     * 删除路网信息
     */
    public int deleteByTwoId(String crossId1, String crossId2){
        Map<String, String> params = new HashMap<>();
        params.put("crossId1", crossId1);
        params.put("crossId2", crossId2);
        return baseCrossBranchMapper.deleteByTwoId(params);
    }
}
