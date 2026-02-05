package com.zjj.zjjrpc.springboot.starter.bootstrap;

import com.zjj.zjjrpc.config.RpcApplication;
import com.zjj.zjjrpc.config.RpcConfig;
import com.zjj.zjjrpc.server.tcp.VertxTcpServer;
import com.zjj.zjjrpc.springboot.starter.annotation.EnableRpc;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.context.annotation.ImportBeanDefinitionRegistrar;
import org.springframework.core.type.AnnotationMetadata;

@Slf4j
public class RpcInitBootstrap implements ImportBeanDefinitionRegistrar {
    /**
     * Spring初始化时执行，初始化RPC框架
     */
    @Override
    public void registerBeanDefinitions(AnnotationMetadata importingClassMetadata, BeanDefinitionRegistry registry) {
        //获取EnableRpc注释的属性值
        boolean needServer = (boolean) importingClassMetadata.getAnnotationAttributes(EnableRpc.class.getName()).get("needServer");
        //Rpc框架初始化
        RpcApplication.init();
        //全局配置
        RpcConfig rpcConfig = RpcApplication.getConfig();
        //启动服务
        if (needServer) {
            VertxTcpServer vertxTcpServer = new VertxTcpServer();
            vertxTcpServer.doStart(rpcConfig.getServerPort());
        }else {
            log.info("服务端未启动");
        }
    }
}
   
