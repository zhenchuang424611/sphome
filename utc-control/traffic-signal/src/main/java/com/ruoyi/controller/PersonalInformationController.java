package com.ruoyi.controller;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.domain.PersonalInformation;
import com.ruoyi.service.IPersonalInformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
/**
 * 这里的/system/person与前端写接口的url有关
 * 下面的各个方法上面的注解@xxxMapper("/xxx")
 * 对应的url就是 /system/person/xxx
 * 请求方法就是xxx，比如get、post、put
 */
@RequestMapping("/system/person")
public class PersonalInformationController {
    @Autowired
    private IPersonalInformationService personalInformationService;

    /**
     * 这个方法传入的是一个对象
     * url：/system/person/id
     * data：object
     * @param personalInformation
     * @return
     */
    @GetMapping("/id")
    public AjaxResult getById(PersonalInformation personalInformation) {
        return AjaxResult.success(personalInformationService.selectPersonalInformationByID(personalInformation.getId()));
    }

    /**
     * 这个方法通过url传入id获取对象
     * url:/system/person/id/{id}
     * @param id
     * @return
     */
    @GetMapping("/id/{id}")
    public AjaxResult getInfoById(@PathVariable("id") Long id) {
        return AjaxResult.success(personalInformationService.selectPersonalInformationByID(id));
    }

}
