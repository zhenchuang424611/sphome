package com.ruoyi.service;

import com.ruoyi.domain.MessageQueryObject;

import java.util.List;

/**
 * 无需登录可使用接口服务
 */
public interface INoTokenApiService {

    public void updateStatus(List<String> signalIpList);
}
