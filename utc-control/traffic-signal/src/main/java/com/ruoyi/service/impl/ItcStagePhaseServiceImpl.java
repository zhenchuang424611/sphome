package com.ruoyi.service.impl;

import java.util.*;

import com.ruoyi.domain.GreenConflictMatrix;
import com.ruoyi.domain.UtcPhase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.ItcStagePhaseMapper;
import com.ruoyi.domain.ItcStagePhase;
import com.ruoyi.service.IItcStagePhaseService;

/**
 * 阶段相位Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-15
 */
@Service
public class ItcStagePhaseServiceImpl implements IItcStagePhaseService
{
    @Autowired
    private ItcStagePhaseMapper itcStagePhaseMapper;

    private Integer[][] greenConflictMatrix = {
            {0,0,0,0,0,0,2,0,   2,0,2,2,2,2,0,0,   0,0,0,2,0,2,2,2,   2,0,2,2,2,0,0,0},
            {0,0,0,0,0,0,0,0,   0,0,0,0,0,0,0,0,   0,0,0,0,0,0,0,0,   0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,2,0,   2,0,2,2,2,2,0,0,   0,0,0,0,0,0,2,2,   2,0,2,0,2,0,0,0},
            {0,0,0,0,0,0,2,2,   0,0,0,2,0,0,0,0,   0,0,0,0,0,0,0,0,   2,0,2,2,2,0,2,2},
            {0,0,0,0,0,0,2,0,   2,0,2,2,2,2,0,0,   0,0,0,0,0,0,2,2,   2,0,2,0,2,0,0,0},
            {0,0,0,0,0,0,2,2,   0,0,0,2,0,0,0,0,   0,0,0,0,0,0,0,0,   2,0,2,2,2,0,2,2},
            {2,2,2,2,2,2,0,0,   0,0,0,2,0,0,0,0,   2,0,2,0,2,0,0,0,   0,0,0,0,0,0,0,0},
            {0,0,0,0,0,2,0,0,   0,0,0,2,0,0,0,0,   2,0,2,0,2,0,0,0,   0,0,0,0,0,0,0,0},

            {2,0,2,2,2,0,0,0,   0,0,0,0,0,0,2,0,   2,0,2,2,2,2,0,0,   0,0,0,2,0,2,2,2},
            {0,0,0,0,0,0,0,0,   0,0,0,0,0,0,0,0,   0,0,0,0,0,0,0,0,   0,0,0,0,0,0,0,0},
            {2,0,2,0,2,0,0,0,   0,0,0,0,0,0,2,0,   2,0,2,2,2,2,0,0,   0,0,0,0,0,0,2,2},
            {2,0,2,2,2,0,2,2,   0,0,0,0,0,0,2,2,   0,0,0,2,0,0,0,0,   0,0,0,0,0,0,0,0},
            {2,0,2,0,2,0,0,0,   0,0,0,0,0,0,2,0,   2,0,2,2,2,2,0,0,   0,0,0,0,0,0,2,2},
            {2,0,2,2,2,0,2,2,   0,0,0,0,0,0,2,2,   0,0,0,2,0,0,0,0,   0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0,   2,2,2,2,2,2,0,0,   0,0,0,2,0,0,0,0,   2,0,2,0,2,0,0,0},
            {0,0,0,0,0,0,0,0,   0,0,0,0,0,2,0,0,   0,0,0,2,0,0,0,0,   2,0,2,0,2,0,0,0},

            {0,0,0,2,0,2,2,2,   2,0,2,2,2,0,0,0,   0,0,0,0,0,0,2,0,   2,0,2,2,2,2,0,0},
            {0,0,0,0,0,0,0,0,   0,0,0,0,0,0,0,0,   0,0,0,0,0,0,0,0,   0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,2,2,   2,0,2,0,2,0,0,0,   0,0,0,0,0,0,2,0,   2,0,2,2,2,2,0,0},
            {0,0,0,0,0,0,0,0,   2,0,2,2,2,0,2,2,   0,0,0,0,0,0,2,2,   0,0,0,2,0,0,0,0},
            {0,0,0,0,0,0,2,2,   2,0,2,0,2,0,0,0,   0,0,0,0,0,0,2,0,   2,0,2,2,2,2,0,0},
            {0,0,0,0,0,0,0,0,   2,0,2,2,2,0,2,2,   0,0,0,0,0,0,2,2,   0,0,0,2,0,0,0,0},
            {2,0,2,0,2,0,0,0,   0,0,0,0,0,0,0,0,   2,2,2,2,2,2,0,0,   0,0,0,2,0,0,0,0},
            {2,0,2,0,2,0,0,0,   0,0,0,0,0,0,0,0,   0,0,0,0,0,2,0,0,   0,0,0,2,0,0,0,0},

            {2,0,2,2,2,2,0,0,   0,0,0,2,0,2,2,2,   2,0,2,2,2,0,0,0,   0,0,0,0,0,0,2,0},
            {0,0,0,0,0,0,0,0,   0,0,0,0,0,0,0,0,   0,0,0,0,0,0,0,0,   0,0,0,0,0,0,0,0},
            {2,0,2,2,2,2,0,0,   0,0,0,0,0,0,2,2,   2,0,2,0,2,0,0,0,   0,0,0,0,0,0,2,0},
            {0,0,0,2,0,0,0,0,   0,0,0,0,0,0,0,0,   2,0,2,2,2,0,2,2,   0,0,0,0,0,0,2,2},
            {2,0,2,2,2,2,0,0,   0,0,0,0,0,0,2,2,   2,0,2,0,2,0,0,0,   0,0,0,0,0,0,2,0},
            {0,0,0,2,0,0,0,0,   0,0,0,0,0,0,0,0,   2,0,2,2,2,0,2,2,   0,0,0,0,0,0,2,2},
            {0,0,0,2,0,0,0,0,   2,0,2,0,2,0,0,0,   0,0,0,0,0,0,0,0,   2,2,2,2,2,2,0,0},
            {0,0,0,2,0,0,0,0,   2,0,2,0,2,0,0,0,   0,0,0,0,0,0,0,0,   0,0,0,0,0,2,0,0},
    };

    /**
     * 查询阶段相位
     *
     * @param stageId 阶段相位主键
     * @return 阶段相位
     */
    @Override
    public List<ItcStagePhase> selectItcStagePhaseByStageId(Long stageId)
    {
        return itcStagePhaseMapper.selectItcStagePhaseByStageId(stageId);
    }

    /**
     * 根据路口id获取相位阶段信息
     *
     * @param crossId 路口id
     * @return 相位阶段信息
     */
    @Override
    public List<ItcStagePhase> selectItcStagePhaseListByCrossId(String crossId){
        return itcStagePhaseMapper.selectItcStagePhaseListByCrossId(crossId);
    }

    /**
     * 查询阶段相位列表
     *
     * @param itcStagePhase 阶段相位
     * @return 阶段相位
     */
    @Override
    public List<ItcStagePhase> selectItcStagePhaseList(ItcStagePhase itcStagePhase)
    {
        return itcStagePhaseMapper.selectItcStagePhaseList(itcStagePhase);
    }

    /**
     * 查询相位是否存在于阶段
     */
    @Override
    public boolean checkStageExistPhase(Long phaseId) {
        int result = itcStagePhaseMapper.checkStageExistPhase(phaseId);
        return result > 0;
    }

    /**
     * 检测绿冲突
     */
    @Override
    public boolean checkGreenConflict(Long phaseId, UtcPhase utcPhase) {
        // 传入phaseId，查itc_stage_phase表，找到相应的stageId
        // 根据找到的stageId，再找其他所有的phaseId，再获得其channelization
        // 将相位的channelization按位与得到一个最终向量，再使用这个最终
        // 向量和绿冲突矩阵进行计算

        // 查询phaseId对应的所有数据
        List<ItcStagePhase> listByPhaseId = itcStagePhaseMapper.selectItcStagePhaseListByPhaseId(phaseId);
        if (listByPhaseId == null) {
            return false;
        }
        List<Long> stageIdList = new ArrayList<>();
        // 找到包含所选相位的所有阶段号
        for (ItcStagePhase stagePhase : listByPhaseId) {
            stageIdList.add(stagePhase.getStageId());
        }

        for (Long stageId : stageIdList) {
            // 根据阶段所包含的相位，获取按位与得到的相位向量
            Integer[] channelizationVector = getChannelizationByStageId(stageId, utcPhase);
            // 对最终的相位向量判断绿冲突
            if (checkGreenConflict(channelizationVector)) {
                return true;
            }
        }

        return false;
    }

    /**
     * 新增阶段相位
     *
     * @param itcStagePhase 阶段相位
     * @return 结果
     */
    @Override
    public int insertItcStagePhase(ItcStagePhase itcStagePhase)
    {
        return itcStagePhaseMapper.insertItcStagePhase(itcStagePhase);
    }

    /**
     * 修改阶段相位
     *
     * @param itcStagePhase 阶段相位
     * @return 结果
     */
    @Override
    public int updateItcStagePhase(ItcStagePhase itcStagePhase)
    {
        return itcStagePhaseMapper.updateItcStagePhase(itcStagePhase);
    }

    /**
     * 批量删除阶段相位
     *
     * @param stageIds 需要删除的阶段相位主键
     * @return 结果
     */
    @Override
    public int deleteItcStagePhaseByStageIds(Long[] stageIds)
    {
        return itcStagePhaseMapper.deleteItcStagePhaseByStageIds(stageIds);
    }

    /**
     * 删除阶段相位信息
     *
     * @param stageId 阶段相位主键
     * @return 结果
     */
    @Override
    public int deleteItcStagePhaseByStageId(Long stageId)
    {
        return itcStagePhaseMapper.deleteItcStagePhaseByStageId(stageId);
    }

    /**
     * 根据stageId和phaseId删除
     *
     * @param stageId 阶段id
     * @param phaseId 相位id
     * @return 结果
     */
    @Override
    public int deleteItcStagePhaseByStageIdAndPhaseId(Long stageId, Long phaseId){
        Map<String, Long> params = new HashMap<>();
        params.put("stageId",stageId);
        params.put("phaseId",phaseId);
        return itcStagePhaseMapper.deleteItcStagePhaseByStageIdAndPhaseId(params);
    }

    private Integer[] getChannelizationByStageId(Long stageId, UtcPhase utcPhase) {
        Integer[] resultVector = new Integer[12];
        Long phaseId = utcPhase.getId();
        List<ItcStagePhase> listByStageId = itcStagePhaseMapper.selectItcStagePhaseByStageId(stageId);
        List<Integer[]> channelizationList = new ArrayList<>();
        // 将所有的向量转换为Integer[]向量后，保存起来
        for (ItcStagePhase stagePhase : listByStageId) {
            if (stagePhase.getPhaseId() != phaseId) {
                channelizationList.add(stringToDigitVector(stagePhase.getChannelization()));
            }
        }
        channelizationList.add(stringToDigitVector(utcPhase.getChannelization()));
        resultVector = reduceByBitwiseAnd(channelizationList);

        return resultVector;
    }

    /**
     * 将数据库中的String类型的渠化信息转换为Integer[]向量
     * @param channelization
     * @return
     */
    private static Integer[] stringToDigitVector(String channelization) {
        if (channelization == null || channelization.length() != 32) {
            throw new IllegalArgumentException("Input string must be 32 characters long.");
        }

        Integer[] digitVector = new Integer[32];
        for (int i = 0; i < channelization.length(); i++) {
            char c = channelization.charAt(i);
            if (!Character.isDigit(c)) {
                throw new IllegalArgumentException("All characters in the input must be digits.");
            }
            digitVector[i] = Character.getNumericValue(c); // 使用Character.getNumericValue()更直观
        }
        return digitVector;
    }

    /**
     * 对向量数组进行按位与，得到最终一个32位的结果向量
     * @param vectorList
     * @return
     */
    private static Integer[] reduceByBitwiseAnd(List<Integer[]> vectorList) {
        if (vectorList.isEmpty()) {
            throw new IllegalArgumentException("向量不能为空.");
        }

        Integer[] resultVector = new Integer[32];
        Arrays.fill(resultVector, -1);

        for (Integer[] vector : vectorList) {
            if (vector.length != 32) {
                throw new IllegalArgumentException("向量长度必须为32.");
            }
            for (int i = 0; i < 32; i++) {
                resultVector[i] &= vector[i];
            }
        }
        return resultVector;
    }

    private boolean checkGreenConflict(Integer[] channelizationVector) {
        for (int i = 0; i < 32 ; i++) {
            if (channelizationVector[i] == 2) {
                for (int j = 0; j< 32; j++) {
                    if (channelizationVector[j] == 2 && greenConflictMatrix[i][j] != 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

}
