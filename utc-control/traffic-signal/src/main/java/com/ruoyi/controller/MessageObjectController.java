package com.ruoyi.controller;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.domain.MessageObject;
import com.ruoyi.service.IMessageObjectService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    @GetMapping("/crossId/{crossId}")
    public AjaxResult getMessageObjectByCrossId(@PathVariable("crossId") Long crossId) {
        Map<String, MessageObject> result = messageObjectService.createMessageObjectByCrossId(crossId);
        return AjaxResult.success(result);

    }
}
