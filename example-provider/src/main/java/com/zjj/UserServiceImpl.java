package com.zjj;

import com.zjj.example.model.User;
import com.zjj.example.service.UserService;
import lombok.extern.slf4j.Slf4j;

/***
 * 用户服务实现类
 */
@Slf4j
public class UserServiceImpl implements UserService {
    @Override
    public User getUser(User user) {
        return user;
    }
}
