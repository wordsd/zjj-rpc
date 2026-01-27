package com.zjj;


import com.zjj.example.service.UserService;
import com.zjj.zjjrpc.config.RegistryConfig;
import com.zjj.zjjrpc.config.RpcApplication;
import com.zjj.zjjrpc.config.RpcConfig;
import com.zjj.zjjrpc.constant.RpcConstant;
import com.zjj.zjjrpc.model.ServiceMetaInfo;
import com.zjj.zjjrpc.register.LocalRegister;
import com.zjj.zjjrpc.register.Registry;
import com.zjj.zjjrpc.register.RegistryFactory;
import com.zjj.zjjrpc.server.HttpServer;
import com.zjj.zjjrpc.server.http.VertxHttpServer;
import com.zjj.zjjrpc.server.tcp.VertxTcpServer;

/**
 * 简易服务提供者示例
 *
 */
public class EasyProviderExample {

    public static void main(String[] args) {
        // RPC 框架初始化
        RpcApplication.init();
        
        // 注册服务
        String serviceName = UserService.class.getName();
        LocalRegister.register(serviceName, UserServiceImpl.class);

        //注册服务到注册中心
        RpcConfig rpcConfig = RpcApplication.getConfig();
        RegistryConfig registryConfig = rpcConfig.getRegistryConfig();
        Registry registry = RegistryFactory.getInstance(registryConfig.getRegistry());
        ServiceMetaInfo serviceMetaInfo = new ServiceMetaInfo();
        serviceMetaInfo.setServiceName(serviceName);
        serviceMetaInfo.setServiceVersion(RpcConstant.DEFAULT_Service_VERSION);
        serviceMetaInfo.setServiceHost(rpcConfig.getServerHost());
        serviceMetaInfo.setServicePort(rpcConfig.getServerPort());
        try {
            registry.register(serviceMetaInfo);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        // 启动 TcpWeb 服务
        VertxTcpServer vertxTcpServer = new VertxTcpServer();
        vertxTcpServer.doStart(RpcApplication.getConfig().getServerPort());
    }
}
