package com.ruoyi.service;

import java.util.Map;

public interface ISignalDesignDetailService {

    /**
     * 获取路口当前所有调度计划、日计划、方案、阶段、相位
     */
    public Map<String, Object> getCrossInfoByCrossId(Long crossId);

}
