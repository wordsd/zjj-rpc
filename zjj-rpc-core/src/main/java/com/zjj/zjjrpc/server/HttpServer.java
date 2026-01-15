package com.zjj.zjjrpc.server;

/**
 * web服务器接口
 */
public interface HttpServer {
    /**
     * 启动服务
     * @param port
     */
    void  doStart(int port);
}
