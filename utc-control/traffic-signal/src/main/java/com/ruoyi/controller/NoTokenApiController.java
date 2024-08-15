package com.ruoyi.controller;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.domain.EmsTsControlers;
import com.ruoyi.domain.MessageQueryObject;
import com.ruoyi.service.IBaseCrossesService;
import com.ruoyi.service.IEmsTsControlersService;
import com.ruoyi.service.INoTokenApiService;
import com.ruoyi.system.service.ISysAreaService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 无需登录即可使用的接口
 *
 * @author edwardLee
 * @date 2024-08-15
 */

@Api(tags = "无需登录验证即可使用的接口")
@RestController
@RequestMapping("/noToken")
public class NoTokenApiController {
    @Autowired
    private IEmsTsControlersService emsTsControlersService;

    @Autowired
    private INoTokenApiService noTokenApiService;

    /**
     * 根据信号机ip获取信号机，再修改信号机状态
     * 无需登录即可使用该接口，但是怎么记录日志
     */
    @ApiOperation(value="根据信号机ip获取信号机，再修改信号机状态")
    @PutMapping("/updateStatusByIp")
    public AjaxResult updateStatusBySignalIp(@RequestBody EmsTsControlers emsTsControlers) {
        String ip = emsTsControlers.getSignalIp();
        if (!ip.matches("^([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])$")) {
            // ip地址不符合ipv4格式
            return AjaxResult.error("IP地址不符合IPv4格式！");
        }
        EmsTsControlers controlers = emsTsControlersService.selectEmsTsControlersByIp(ip);
        if (emsTsControlers.getEmsStatus() == null) {
            return AjaxResult.error("传入状态值无效！");
        }
        controlers.setEmsStatus(emsTsControlers.getEmsStatus());
        return AjaxResult.success(emsTsControlersService.updateEmsTsControlers(controlers));
    }

    /**
     * 传入信号机状态信息列表，设置相应的信号机状态
     */
    @ApiOperation(value="传入信号机状态信息列表，设置相应的信号机状态")
    @PutMapping("/updateStatus")
    public AjaxResult updateStatus(@RequestBody List<String> signalIpList) {
        noTokenApiService.updateStatus(signalIpList);
        return AjaxResult.success();
    }


}
