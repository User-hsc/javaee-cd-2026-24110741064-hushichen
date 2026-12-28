package com.hsc.cd.service.impl;

import com.hsc.cd.dao.UserDao;
import com.hsc.cd.dao.impl.UserDaoImpl;
import com.hsc.cd.pojo.User;
import com.hsc.cd.service.AuthService;
import com.hsc.cd.service.ServiceException;
import com.hsc.cd.util.PasswordUtil;

public class AuthServiceImpl implements AuthService {

    private final UserDao userDao = new UserDaoImpl();

    @Override
    public User login(String username, String rawPassword) {
        if (username == null || username.trim().isEmpty() || rawPassword == null || rawPassword.isEmpty()) {
            throw new ServiceException("用户名和密码不能为空");
        }
        User user = userDao.findByUsername(username.trim());
        // 账号不存在与密码错误使用同一提示，避免暴露账号是否存在
        if (user == null || !PasswordUtil.matches(rawPassword, user.getSalt(), user.getPasswordHash())) {
            throw new ServiceException("用户名或密码错误");
        }
        return user;
    }
}
