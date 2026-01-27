package com.zjj;

import com.zjj.example.service.UserService;
import com.zjj.zjjrpc.register.LocalRegister;
import com.zjj.zjjrpc.server.HttpServer;
import com.zjj.zjjrpc.server.http.VertxHttpServer;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        //注册服务
        LocalRegister.register(UserService.class.getName(),UserServiceImpl.class);
        //提供服务
        HttpServer httpServer = new VertxHttpServer();
        httpServer.doStart(8080);
    }
}
