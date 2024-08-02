package com.ruoyi.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.domain.BaseBranches;
import com.ruoyi.mapper.BaseBranchesMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.UtcLampgroupsMapper;
import com.ruoyi.domain.UtcLampgroups;
import com.ruoyi.service.IUtcLampgroupsService;

/**
 * 信号灯组Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class UtcLampgroupsServiceImpl implements IUtcLampgroupsService
{
    @Autowired
    private UtcLampgroupsMapper utcLampgroupsMapper;

    @Autowired
    private BaseBranchesMapper baseBranchesMapper;

    /**
     * 查询信号灯组
     *
     * @param ID 信号灯组主键
     * @return 信号灯组
     */
    @Override
    public UtcLampgroups selectUtcLampgroupsByID(Long ID)
    {
        return utcLampgroupsMapper.selectUtcLampgroupsByID(ID);
    }

    /**
     * 查询信号灯组列表
     *
     * @param utcLampgroups 信号灯组
     * @return 信号灯组
     */
    @Override
    public List<UtcLampgroups> selectUtcLampgroupsList(UtcLampgroups utcLampgroups)
    {
        return utcLampgroupsMapper.selectUtcLampgroupsList(utcLampgroups);
    }

    /**
     * 根据分支id查询灯组列表
     */
    @Override
    public List<UtcLampgroups> selectUtcLampgroupsListByBranchId(Long branchId) {
        return utcLampgroupsMapper.selectUtcLampgroupsListByBranchId(branchId);
    }

    /**
     * 新增信号灯组
     *
     * @param utcLampgroups 信号灯组
     * @return 结果
     */
    @Override
    public int insertUtcLampgroups(UtcLampgroups utcLampgroups)
    {
        Long lightId = calculateLightId(utcLampgroups);
        utcLampgroups.setLightId(lightId);
        return utcLampgroupsMapper.insertUtcLampgroups(utcLampgroups);
    }

    /**
     * 修改信号灯组
     *
     * @param utcLampgroups 信号灯组
     * @return 结果
     */
    @Override
    public int updateUtcLampgroups(UtcLampgroups utcLampgroups)
    {
        Long lightId = calculateLightId(utcLampgroups);
        utcLampgroups.setLightId(lightId);
        utcLampgroups.setUpdateTime(DateUtils.getNowDate());
        return utcLampgroupsMapper.updateUtcLampgroups(utcLampgroups);
    }

    /**
     * 批量删除信号灯组
     *
     * @param IDs 需要删除的信号灯组主键
     * @return 结果
     */
    @Override
    public int deleteUtcLampgroupsByIDs(Long[] IDs)
    {
        return utcLampgroupsMapper.deleteUtcLampgroupsByIDs(IDs);
    }

    /**
     * 删除信号灯组信息
     *
     * @param ID 信号灯组主键
     * @return 结果
     */
    @Override
    public int deleteUtcLampgroupsByID(Long ID)
    {
        return utcLampgroupsMapper.deleteUtcLampgroupsByID(ID);
    }

    /**
     * 根据分支id删除灯组
     */
    @Override
    public int deleteLampgroupsByBranchId(Long branchId) {
        return utcLampgroupsMapper.deleteLampgroupsByBranchId(branchId);
    }

    /** 根据灯组所处的分支的方向，以及灯组的direction，计算得到灯组对应的lightId */
    public Long calculateLightId(UtcLampgroups utcLampgroups) {
        // 获取灯组对应的分支
        BaseBranches baseBranches = baseBranchesMapper.selectBaseBranchesByID(utcLampgroups.getBranchId());
        if (baseBranches == null) {
            return 0L;
        }
        String direction = utcLampgroups.getDirection();
        // 获取分支所处方位
        Long location = baseBranches.getLocation();
        Long deflectionAngle = baseBranches.getDeflectionAngle();
        // 1-北，2-东北，3-东，4-东南，5-南，6-西南，7-西，8-西北
        // 但是这里的location与分支流向不同，例如1-北，北方向，指分支位于北方向，
        // 实际流向南方向
        // 由于灯组实际划分为四组，对应四个方向，这里统一将（北，东北）、（东，东南）、
        // （南，西南）、（西，西北）划分为四个组
        // 或者按照与北方向夹角顺时针排序
        switch (direction) {
            case "circle":
                return ((location + 1) / 2);
            case "leftArrow":
                return ((location + 1) / 2) + 4;
            case "rightArrow":
                return ((location + 1) / 2) + 8;
            case "pedestrian":
                if ((location + 1) / 2 == 1) {
                    return 19L;
                } else if ((location + 1) / 2 == 2) {
                    return 20L;
                } else if ((location + 1) / 2 == 3) {
                    return 17L;
                } else if ((location + 1) / 2 == 4) {
                    return 18L;
                }
            case "twiceCrossing":
                if ((location + 1) / 2 == 1) {
                    return 15L;
                } else if ((location + 1) / 2 == 2) {
                    return 16L;
                } else if ((location + 1) / 2 == 3) {
                    return 13L;
                } else if ((location + 1) / 2 == 4) {
                    return 14L;
                }
            case "brt":
                return ((location + 1) / 2) + 20;
            case "bike":
                return ((location + 1) / 2) + 24;
            case "turnAround":
                return ((location + 1) / 2) + 28;
            default:
                return 0L;
        }
    }
}
