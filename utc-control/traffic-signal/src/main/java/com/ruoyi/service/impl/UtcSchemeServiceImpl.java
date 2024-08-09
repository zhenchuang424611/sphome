package com.ruoyi.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.domain.UtcPhase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.UtcSchemeMapper;
import com.ruoyi.domain.UtcScheme;
import com.ruoyi.service.IUtcSchemeService;

/**
 * 配时方案Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-20
 */
@Service
public class UtcSchemeServiceImpl implements IUtcSchemeService
{
    @Autowired
    private UtcSchemeMapper utcSchemeMapper;

    /**
     * 查询配时方案
     *
     * @param ID 配时方案主键
     * @return 配时方案
     */
    @Override
    public UtcScheme selectUtcSchemeByID(Long ID)
    {
        return utcSchemeMapper.selectUtcSchemeByID(ID);
    }

    /**
     * 查询配时方案列表
     *
     * @param utcScheme 配时方案
     * @return 配时方案
     */
    @Override
    public List<UtcScheme> selectUtcSchemeList(UtcScheme utcScheme)
    {
        return utcSchemeMapper.selectUtcSchemeList(utcScheme);
    }

    /**
     * 根据路口id获取配时方案
     */
    @Override
    public List<UtcScheme> selectUtcSchemesByCrossId(Long crossId){
        return utcSchemeMapper.selectUtcSchemesByCrossId(crossId);
    }

    /**
     * 新增配时方案
     *
     * @param utcScheme 配时方案
     * @return 结果
     */
    @Override
    public int insertUtcScheme(UtcScheme utcScheme)
    {
        if (utcScheme.getCrossId() == null) {
            return -1;
        }
        //向utcScheme中添加SchemeNo属性，取值范围1-128
        List<UtcScheme> listScheme = utcSchemeMapper.selectUtcSchemesByCrossId(Long.valueOf(utcScheme.getCrossId()));
        List<Long> sortedSchemeNos = listScheme.stream()
                .sorted((p1, p2) -> Long.compare(p1.getSchemeNo(), p2.getSchemeNo()))
                .map(UtcScheme::getSchemeNo)
                .collect(Collectors.toList());
        long nextSchemeNo = findMissingSchemeNo(sortedSchemeNos);
        if (nextSchemeNo == -1L) {
            return -1;
        }
        utcScheme.setSchemeNo(nextSchemeNo);
        return utcSchemeMapper.insertUtcScheme(utcScheme);
    }

    /**
     * 修改配时方案
     *
     * @param utcScheme 配时方案
     * @return 结果
     */
    @Override
    public int updateUtcScheme(UtcScheme utcScheme)
    {
        utcScheme.setUpdateTime(DateUtils.getNowDate());
        return utcSchemeMapper.updateUtcScheme(utcScheme);
    }

    /**
     * 批量删除配时方案
     *
     * @param IDs 需要删除的配时方案主键
     * @return 结果
     */
    @Override
    public int deleteUtcSchemeByIDs(Long[] IDs)
    {
        return utcSchemeMapper.deleteUtcSchemeByIDs(IDs);
    }

    /**
     * 删除配时方案信息
     *
     * @param ID 配时方案主键
     * @return 结果
     */
    @Override
    public int deleteUtcSchemeByID(Long ID)
    {
        return utcSchemeMapper.deleteUtcSchemeByID(ID);
    }

    private long findMissingSchemeNo(List<Long> schemeNos) {
        long expectedSchemeNo = 1L;

        for (long actualPhaseNo : schemeNos) {
            if (actualPhaseNo != expectedSchemeNo) {
                return expectedSchemeNo;
            }
            expectedSchemeNo++;
            if (expectedSchemeNo > 128L) {
                return -1L;
            }
        }
        return Math.min(expectedSchemeNo, 128L);
    }
}
