package com.ruoyi.service;

import com.ruoyi.domain.CrossSignalDto;
import com.ruoyi.domain.MessageObject;
import com.ruoyi.domain.MessageQueryObject;

import java.util.List;
import java.util.Map;

public interface IMessageObjectService {

    /**
     * 根据传入的crossId生成MessageObject
     */
    public Map<String, MessageObject> createMessageObjectByCrossId(CrossSignalDto crossSignalDto);

    /** 处理回传的数据，返回相应的包体 */
    public Map<String, Object> createMessageObjectBySchemeNoAndStageNo(MessageQueryObject messageQueryObject);
}
