package com.zjj.zjjrpc.config;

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
}
