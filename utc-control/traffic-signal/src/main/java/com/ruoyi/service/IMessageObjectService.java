package com.ruoyi.service;

import com.ruoyi.domain.CrossSignalDto;
import com.ruoyi.domain.MessageObject;

import java.util.List;
import java.util.Map;

public interface IMessageObjectService {

    /**
     * 根据传入的crossId生成MessageObject
     */
    public Map<String, MessageObject> createMessageObjectByCrossId(CrossSignalDto crossSignalDto);
}
