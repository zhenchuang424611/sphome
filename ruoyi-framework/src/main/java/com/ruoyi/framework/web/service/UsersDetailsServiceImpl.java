package com.ruoyi.framework.web.service;


import com.ruoyi.system.service.ISysUsersService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public class UsersDetailsServiceImpl implements UserDetailsService {
    private static final Logger log = LoggerFactory.getLogger(UsersDetailsServiceImpl.class);

    @Autowired
    private ISysUsersService userService;

    @Autowired
    private SysSPasswordService passwordService;



}
