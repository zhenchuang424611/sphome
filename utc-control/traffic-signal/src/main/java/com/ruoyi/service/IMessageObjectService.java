package com.ruoyi.service;

import com.ruoyi.domain.MessageObject;

import java.util.List;

public interface IMessageObjectService {

    /**
     * 根据传入的crossId生成MessageObject
     */
    public List<MessageObject> createMessageObjectByCrossId(Long crossId);
}
