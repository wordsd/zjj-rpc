package com.zjj.zjjrpc.server.http;

import com.zjj.zjjrpc.server.HttpServer;
import io.vertx.core.Vertx;
import lombok.extern.slf4j.Slf4j;

/**
 * 基于Vertx的Http服务
 */
@Slf4j
public class VertxHttpServer implements HttpServer {
    @Override
    public void doStart(int port) {
        //创建vertx实例
        Vertx vertx = Vertx.vertx();
        //创建Http服务器
        io.vertx.core.http.HttpServer server = vertx.createHttpServer();
        //监听端口并处理请求
        server.requestHandler(new HttpServerHandler());
        //启动Http服务器并监听端口
        server.listen(port, result -> {
            if (result.succeeded()) {
                log.info("Http Server start success on port {}", port);
            } else {
                log.info("Http Server start failed on port {}", port);
            }
        });
    }
}
