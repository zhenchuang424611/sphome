package com.ruoyi.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.service.ISignalDesignDetailService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Api(tags = "信号设计详细信息")
@RestController
@RequestMapping("/system/signalDesignDetail")
public class SignalDesignDetailController extends BaseController {

    @Autowired
    private ISignalDesignDetailService signalDesignDetailService;

    /**
     * 获取路口当前所有调度计划、日计划、方案、阶段、相位
     */
    @ApiOperation(value="获取路口当前所有调度计划、日计划、方案、阶段、相位")
    @PreAuthorize("@ss.hasPermi('system:crosses:query')")
    @GetMapping(value = "/{crossId}")
    public AjaxResult getCrossInfoByCrossId(@PathVariable("crossId") Long crossId) {
        return success();
    }


}
