package com.ruoyi.controller;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.domain.CrossSignalDto;
import com.ruoyi.domain.MessageObject;
import com.ruoyi.domain.MessageQueryObject;
import com.ruoyi.service.IMessageObjectService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 通信对象构建Controller
 */
@Api(tags = "通信对象构建")
@RestController
@RequestMapping("/system/message")
public class MessageObjectController {

    @Autowired
    private IMessageObjectService messageObjectService;

    /**
     * 根据传入的crossId，处理所有的MessageObject，
     * 并返回给前端
     */
    @ApiOperation(value = "根据路口id获取所有关联的详细信息：路口、分支、车道、灯组")
    @PreAuthorize("@ss.hasPermi('system:crosses:list')")
    @PostMapping
    public AjaxResult getMessageObjectByCrossId(@RequestBody CrossSignalDto crossSignalDto) {
        System.out.println(crossSignalDto);
        Map<String, MessageObject> result = messageObjectService.createMessageObjectByCrossId(crossSignalDto);
        return AjaxResult.success(result);

    }

    /**
     * 传来阶段和方案的No，返回前端相应的包体
     */
    @ApiOperation(value = "根据方案和阶段No获取方案和阶段信息")
    @PreAuthorize("@ss.hasPermi('system:crosses:list')")
    @PostMapping("/replys")
    public AjaxResult getMessageBySchemeNoAndStageNo(@RequestBody MessageQueryObject messageQueryObject){
        String signalIp = messageQueryObject.getSignalId();
        if (signalIp == null) {
            return AjaxResult.error("信号机IP为空");
        } else if (!signalIp.matches("^([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])$")) {
            return AjaxResult.error("信号机IP不符合IPv4格式");
        }
        Map<String, Object> result = messageObjectService.createMessageObjectBySchemeNoAndStageNo(messageQueryObject);
        if (result == null) {
            return AjaxResult.error("信号机IP或路口名为空，或不存在相应的方案和阶段数据，请求失败");
        }
        return AjaxResult.success(result);
    }
}
