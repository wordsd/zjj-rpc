package com.zjj.zjjrpc.bootstrap;

import com.zjj.zjjrpc.config.RegistryConfig;
import com.zjj.zjjrpc.config.RpcApplication;
import com.zjj.zjjrpc.config.RpcConfig;
import com.zjj.zjjrpc.model.ServiceMetaInfo;
import com.zjj.zjjrpc.register.LocalRegister;
import com.zjj.zjjrpc.register.Registry;
import com.zjj.zjjrpc.register.RegistryFactory;
import com.zjj.zjjrpc.server.tcp.VertxTcpServer;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * 服务提供者启动类
 */
@Slf4j
public class ProviderBootstrap {


    public static void init(List<ServiceRegisterInfo> serviceRegisterInfoList) {
        //Rpc框架初始化
        RpcApplication.init();
        //全局配置
        RpcConfig rpcConfig = RpcApplication.getConfig();
        //注册服务
        for (ServiceRegisterInfo serviceRegisterInfo : serviceRegisterInfoList) {
            String serviceName = serviceRegisterInfo.getServiceName();
            //本地注册
            LocalRegister.register(serviceName, serviceRegisterInfo.getImplClass());
            //注册中心注册
            //获取注册中心
            RegistryConfig registryConfig = rpcConfig.getRegistryConfig();
            Registry registry = RegistryFactory.getInstance(registryConfig.getRegistry());
            ServiceMetaInfo serviceMetaInfo = new ServiceMetaInfo();
            serviceMetaInfo.setServiceName(serviceName);
            serviceMetaInfo.setServiceHost(rpcConfig.getServerHost());
            serviceMetaInfo.setServicePort(rpcConfig.getServerPort());
            try {
                registry.register(serviceMetaInfo);
            } catch (Exception e) {
                log.error("注册服务失败", e);
            }
            //启动服务器
            VertxTcpServer vertxTcpServer = new VertxTcpServer();
            vertxTcpServer.doStart(rpcConfig.getServerPort());
        }

    }
}
