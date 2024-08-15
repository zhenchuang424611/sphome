package com.ruoyi.service.impl;

import com.ruoyi.domain.EmsTsControlers;
import com.ruoyi.domain.MessageQueryObject;
import com.ruoyi.mapper.EmsTsControlersMapper;
import com.ruoyi.service.INoTokenApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class NoTokenApiServiceImpl implements INoTokenApiService {

    @Autowired
    private EmsTsControlersMapper emsTsControlersMapper;

    @Override
    public void updateStatus(List<String> signalIpList) {
        if (signalIpList.isEmpty()) {
            return;
        }
        List<EmsTsControlers> allController = emsTsControlersMapper.selectEmsTsControlersList(new EmsTsControlers());

        // 创建一个映射，将信号机IP映射到其ID
        Map<String, Long> ipToIdMap = allController.stream()
                .collect(Collectors.toMap(EmsTsControlers::getSignalIp, EmsTsControlers::getId));

        // 更新接收到的数据对应的记录状态为“在线”
        Set<Long> onlineIds = signalIpList.stream()
                .filter(ipToIdMap::containsKey)
                .map(ipToIdMap::get)
                .collect(Collectors.toSet());

        // 更新未接收到的数据对应的记录状态为“离线”
        Set<Long> offlineIds = allController.stream()
                .filter(controller -> !onlineIds.contains(controller.getId()))
                .map(EmsTsControlers::getId)
                .collect(Collectors.toSet());

        updateStatus(onlineIds, 1L);
        updateStatus(offlineIds, 2L);

    }

    private void updateStatus(Set<Long> ids, Long status) {
        ids.forEach(id -> {
            EmsTsControlers controller = new EmsTsControlers();
            controller.setId(id);
            controller.setEmsStatus(status);
            emsTsControlersMapper.updateEmsTsControlers(controller);
        });
    }
}
