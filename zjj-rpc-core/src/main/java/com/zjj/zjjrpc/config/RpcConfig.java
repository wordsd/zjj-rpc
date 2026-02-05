package com.zjj.zjjrpc.config;

import com.zjj.zjjrpc.constant.SerializerKeys;
import com.zjj.zjjrpc.fault.retry.RetryStrategyKeys;
import com.zjj.zjjrpc.fault.tolerant.TolerantStrategyKeys;
import com.zjj.zjjrpc.loadbalancer.LoadBalancerKeys;
import lombok.Data;

/**
 * Rpc配置类
 */
@Data
public class RpcConfig {
    /**
     * 服务名称
     */
    private String name = "zjj-rpc";
    /**
     * 服务版本
     */
    private String version = "1.0";
    /**
     * 服务器主机名
     */
    private String serverHost = "localhost";
    /**
     * 服务器端口
     */
    private int serverPort = 8080;
    /**
     * 是否开启mock
     */
    private boolean mock = false;
    /**
     * 序列化方式
     */
    private String serializer = SerializerKeys.JDK;
    /**
     * 注册中心配置
     */
    private RegistryConfig registryConfig = new RegistryConfig();
    /**
     * 负载均衡器
     */
    private String loadBalance = LoadBalancerKeys.ROUND_ROBIN;
    /**
     * 重试策略
     */
    private String retryStrategy = RetryStrategyKeys.NO;

    /**
     * 容错策略
     */
    private String faultTolerance = TolerantStrategyKeys.FAIL_FAST;
}
