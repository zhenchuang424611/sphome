package com.ruoyi.service.impl;

;
import com.ruoyi.domain.UtcScheme;
import com.ruoyi.domain.UtcStageScheme;
import com.ruoyi.mapper.UtcSchemeMapper;
import com.ruoyi.mapper.UtcStageSchemeMapper;
import com.ruoyi.service.IUtcStageSchemeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 阶段方案配时Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-14
 */
@Service
public class UtcStageSchemeServiceImpl implements IUtcStageSchemeService
{
    @Autowired
    private UtcStageSchemeMapper utcStageSchemeMapper;

    @Autowired
    private UtcSchemeMapper utcSchemeMapper;

    /**
     * 查询阶段方案配时
     *
     * @param StageSchemeId 阶段方案配时主键
     * @return 阶段方案配时
     */
    @Override
    public List<UtcStageScheme> selectUtcStageSchemeByStageSchemeId(Long stageSchemeId)
    {
        return utcStageSchemeMapper.selectUtcStageSchemeByStageSchemeId(stageSchemeId);
    }

    /**
     * 查询阶段方案配时列表
     *
     * @param utcStageScheme 阶段方案配时
     * @return 阶段方案配时
     */
    @Override
    public List<UtcStageScheme> selectUtcStageSchemeList(UtcStageScheme utcStageScheme)
    {
        return utcStageSchemeMapper.selectUtcStageSchemeList(utcStageScheme);
    }

    /**
     * 根据阶段id获取阶段方案配时列表
     */
    @Override
    public List<UtcStageScheme> selectUtcStageSchemesByStageId(Long stageId){
        return utcStageSchemeMapper.selectUtcStageSchemesByStageId(stageId);
    }

    /**
     * 根据路口id，在utcPlan表获取配时方案后，基于方案的id
     * 寻找utcStageScheme表中的StageSchemeId，获取所有数据
     */
    public List<UtcStageScheme> selectUtcStageSchemesByCrossId(Long crossId){
        List<UtcScheme> plans = utcSchemeMapper.selectUtcSchemesByCrossId(crossId);
        if (plans.size() == 0){
            return null;
        }
        Long[] stageSchemeIds = new Long[plans.size()];
        for (int i = 0; i < plans.size(); i++) {
            stageSchemeIds[i] = plans.get(i).getId();
        }
        List<UtcStageScheme> results = utcStageSchemeMapper.selectUtcStageSchemesByStageSchemeIds(stageSchemeIds);
        return results;
    }

    /**
     * 检测阶段是否包含于方案
     */
    @Override
    public boolean checkSchemeExistStage(Long stageId){
        int result = utcStageSchemeMapper.checkSchemeExistStage(stageId);
        return result > 0;
    }

    /**
     * 新增阶段方案配时
     *
     * @param utcStageScheme 阶段方案配时
     * @return 结果
     */
    @Override
    public int insertUtcStageScheme(UtcStageScheme utcStageScheme)
    {
        return utcStageSchemeMapper.insertUtcStageScheme(utcStageScheme);
    }

    /**
     * 修改阶段方案配时
     *
     * @param utcStageScheme 阶段方案配时
     * @return 结果
     */
    @Override
    public int updateUtcStageScheme(UtcStageScheme utcStageScheme)
    {
        return utcStageSchemeMapper.updateUtcStageScheme(utcStageScheme);
    }

    /**
     * 批量删除阶段方案配时
     *
     * @param stageSchemeIds 需要删除的阶段方案配时主键
     * @return 结果
     */
    @Override
    public int deleteUtcStageSchemeByStageSchemeIds(Long[] stageSchemeIds)
    {
        return utcStageSchemeMapper.deleteUtcStageSchemeByStageSchemeIds(stageSchemeIds);
    }

    /**
     * 删除阶段方案配时信息
     *
     * @param stageSchemeId 阶段方案配时主键
     * @return 结果
     */
    @Override
    public int deleteUtcStageSchemeByStageSchemeId(Long stageSchemeId)
    {
        return utcStageSchemeMapper.deleteUtcStageSchemeByStageSchemeId(stageSchemeId);
    }

    /**
     * 根据阶段配时方案id和阶段id删除阶段方案配时数据
     */
    public int deleteUtcStageSchemeByStageSchemeIdAndStageId(Long stageSchemeId,Long stageId){
        Map<String, Long> params = new HashMap<>();
        params.put("stageSchemeId",stageSchemeId);
        params.put("stageId",stageId);
        return utcStageSchemeMapper.deleteUtcStageSchemeByStageSchemeIdAndStageId(params);
    }
}
