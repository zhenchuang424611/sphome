package com.ruoyi.service;

import com.ruoyi.domain.PersonalInformation;

public interface IPersonalInformationService {

    /**
     * 根据id查询个人信息
     * 这里的方法名可以和Mapper.java的不一样
     */
    public PersonalInformation selectPersonalInformationByID(Long id);

}
