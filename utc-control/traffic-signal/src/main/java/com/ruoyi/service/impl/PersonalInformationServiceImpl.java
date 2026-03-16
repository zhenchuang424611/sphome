package com.ruoyi.service.impl;

import com.ruoyi.domain.PersonalInformation;
import com.ruoyi.mapper.PersonalInformationMapper;
import com.ruoyi.service.IPersonalInformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PersonalInformationServiceImpl implements IPersonalInformationService {
    @Autowired
    private PersonalInformationMapper personalInformationMapper;

    /**
     * 根据id查询个人信息
     */
    @Override
    public PersonalInformation selectPersonalInformationByID(Long id) {
        return personalInformationMapper.selectPersonalInformationByID(id);
    }

}
