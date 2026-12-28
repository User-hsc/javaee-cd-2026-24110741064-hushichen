package com.hsc.cd.service;

import com.hsc.cd.pojo.User;

/** 认证业务接口。 */
public interface AuthService {

    /** 校验账号密码，成功返回用户；失败抛 ServiceException。 */
    User login(String username, String rawPassword);
}
