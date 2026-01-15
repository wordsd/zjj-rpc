package com.zjj.example.consumer;

import com.zjj.example.model.User;
import com.zjj.example.service.UserService;
import com.zjj.zjjrpc.proxy.ServiceProxyFactory;
import lombok.extern.slf4j.Slf4j;

/**
 * Hello world!
 *
 */
@Slf4j
public class App 
{
    public static void main( String[] args )
    {
        //调用服务

        UserService userService = ServiceProxyFactory.getProxy(UserService.class);

        //构造用户对象
        User user=new User();
        user.setName("zjj");
        User newUser = userService.getUser(user);
        System.out.printf("newUser: %s",newUser);
    }
}
