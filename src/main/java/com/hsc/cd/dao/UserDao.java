package com.hsc.cd.dao;

import com.hsc.cd.pojo.User;

/** 用户账号数据访问接口。 */
public interface UserDao {

    /** 按登录名查找用户，不存在返回 null。 */
    User findByUsername(String username);

    /** 按 ID 查找用户，不存在返回 null。 */
    User findById(Long id);
}
