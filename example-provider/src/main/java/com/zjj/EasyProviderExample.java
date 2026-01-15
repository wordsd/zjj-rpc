package com.zjj;


import com.zjj.example.service.UserService;
import com.zjj.zjjrpc.config.RpcApplication;
import com.zjj.zjjrpc.register.LocalRegister;
import com.zjj.zjjrpc.server.HttpServer;
import com.zjj.zjjrpc.server.VertxHttpServer;

/**
 * 简易服务提供者示例
 *
 */
public class EasyProviderExample {

    public static void main(String[] args) {
        // RPC 框架初始化
        RpcApplication.init();
        
        // 注册服务
        LocalRegister.register(UserService.class.getName(), UserServiceImpl.class);

        // 启动 web 服务
        HttpServer httpServer = new VertxHttpServer();
        httpServer.doStart(RpcApplication.getConfig().getServerPort());
    }
}
