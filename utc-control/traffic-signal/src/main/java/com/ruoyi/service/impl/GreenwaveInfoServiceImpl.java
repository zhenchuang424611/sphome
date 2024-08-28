package com.ruoyi.service.impl;

import java.util.ArrayList;
import java.util.List;

import com.ruoyi.domain.GreenwaveDetail;
import com.ruoyi.domain.UtcStage;
import com.ruoyi.mapper.GreenwaveDetailMapper;
import com.ruoyi.mapper.UtcStageMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.GreenwaveInfoMapper;
import com.ruoyi.domain.GreenwaveInfo;
import com.ruoyi.service.IGreenwaveInfoService;

/**
 * 绿波线路Service业务层处理
 *
 * @author ruoyi
 * @date 2024-08-21
 */
@Service
public class GreenwaveInfoServiceImpl implements IGreenwaveInfoService
{
    @Autowired
    private GreenwaveInfoMapper greenwaveInfoMapper;

    @Autowired
    private GreenwaveDetailMapper greenwaveDetailMapper;

    @Autowired
    private UtcStageMapper utcStageMapper;

    /**
     * 查询绿波线路
     *
     * @param ID 绿波线路主键
     * @return 绿波线路
     */
    @Override
    public GreenwaveInfo selectGreenwaveInfoByID(Long ID)
    {
        return greenwaveInfoMapper.selectGreenwaveInfoByID(ID);
    }

    /**
     * 查询绿波线路列表
     *
     * @param greenwaveInfo 绿波线路
     * @return 绿波线路
     */
    @Override
    public List<GreenwaveInfo> selectGreenwaveInfoList(GreenwaveInfo greenwaveInfo)
    {
        return greenwaveInfoMapper.selectGreenwaveInfoList(greenwaveInfo);
    }

    /**
     * 查询绿波线路详细信息
     */
    @Override
    public List<GreenwaveInfo> selectAllGreenWave(GreenwaveInfo greenwaveInfo){
        List<GreenwaveInfo> list = greenwaveInfoMapper.selectGreenwaveInfoList(greenwaveInfo);
        if (list.isEmpty()) {
            return new ArrayList<>();
        }
        for (int i = 0; i < list.size(); i++) {
            GreenwaveInfo info = list.get(i);
            Long greenWaveId = info.getID();
            List<GreenwaveDetail> listDetail = greenwaveDetailMapper.selectGreenwaveDetailByGreenwaveId(greenWaveId);
            for (int i1 = 0; i1 < listDetail.size(); i1++) {
                UtcStage stage = utcStageMapper.selectUtcStageByID(listDetail.get(i1).getStageId());
                if (stage == null) {
                    listDetail.get(i1).setChannelization("00000000000000000000000000000000");
                } else {
                    if (stage.getChannelization() != null) {
                        listDetail.get(i1).setChannelization(stage.getChannelization());
                    } else {
                        listDetail.get(i1).setChannelization("00000000000000000000000000000000");
                    }
                }
            }
            list.get(i).setListDetail(listDetail);
        }
        return list;
    }

    /**
     * 新增绿波线路
     *
     * @param greenwaveInfo 绿波线路
     * @return 结果
     */
    @Override
    public int insertGreenwaveInfo(GreenwaveInfo greenwaveInfo)
    {
        return greenwaveInfoMapper.insertGreenwaveInfo(greenwaveInfo);
    }

    /**
     * 修改绿波线路
     *
     * @param greenwaveInfo 绿波线路
     * @return 结果
     */
    @Override
    public int updateGreenwaveInfo(GreenwaveInfo greenwaveInfo)
    {
        return greenwaveInfoMapper.updateGreenwaveInfo(greenwaveInfo);
    }

    /**
     * 批量删除绿波线路
     *
     * @param IDs 需要删除的绿波线路主键
     * @return 结果
     */
    @Override
    public int deleteGreenwaveInfoByIDs(Long[] IDs)
    {
        return greenwaveInfoMapper.deleteGreenwaveInfoByIDs(IDs);
    }

    /**
     * 删除绿波线路信息
     *
     * @param ID 绿波线路主键
     * @return 结果
     */
    @Override
    public int deleteGreenwaveInfoByID(Long ID)
    {
        return greenwaveInfoMapper.deleteGreenwaveInfoByID(ID);
    }
}
