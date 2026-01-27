package com.zjj.zjjrpc.config;

import com.zjj.zjjrpc.constant.RpcConstant;
import com.zjj.zjjrpc.register.Registry;
import com.zjj.zjjrpc.register.RegistryFactory;
import com.zjj.zjjrpc.utils.ConfigUtils;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class RpcApplication {
    private static volatile RpcConfig rpcConfig;

    /**
     * 项目初始化时，支持传入自定义配置
     *
     * @param newRpcConfig
     */
    public static void init(RpcConfig newRpcConfig) {
        rpcConfig = newRpcConfig;
        log.info("rpc init ,config:{}", newRpcConfig.toString());
        //初始化注册中心
        Registry registry = RegistryFactory.getInstance(rpcConfig.getRegistryConfig().getRegistry());
        registry.init(rpcConfig.getRegistryConfig());
        log.info("registry init, config:{}", rpcConfig.getRegistryConfig().toString());
        //创建并注册ShutdownHook,JVM关闭时执行操作
        Runtime.getRuntime().addShutdownHook(new Thread(registry::destroy));

    }

    /**
     * 初始化
     */
    public static void init() {
        RpcConfig newRpcConfig;
        try {
            newRpcConfig = ConfigUtils.loadConfig(RpcConfig.class, RpcConstant.DEFAULT_CONFIG_PREFIX);
        } catch (Exception e) {
            //配置加载失败使用默认配置
            newRpcConfig = new RpcConfig();
        }
        init(newRpcConfig);
    }

    /**
     * 获取配置
     */
    public static RpcConfig getConfig() {
        if (rpcConfig == null) {
            synchronized (RpcApplication.class) {
                if (rpcConfig == null) {
                    init();
                }
            }
        }
        return rpcConfig;
    }
}
