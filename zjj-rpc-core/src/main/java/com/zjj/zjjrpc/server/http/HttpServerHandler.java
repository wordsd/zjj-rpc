package com.zjj.zjjrpc.server.http;

import com.zjj.zjjrpc.config.RpcApplication;
import com.zjj.zjjrpc.model.RpcRequest;
import com.zjj.zjjrpc.model.RpcResponse;
import com.zjj.zjjrpc.register.LocalRegister;
import com.zjj.zjjrpc.serializer.Serializer;
import com.zjj.zjjrpc.serializer.SerializerFactory;
import io.vertx.core.Handler;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.http.HttpServerRequest;
import io.vertx.core.http.HttpServerResponse;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Method;

/**
 * HTTP请求处理器
 */
@Slf4j
public class HttpServerHandler implements Handler<HttpServerRequest> {
    @Override
    public void handle(HttpServerRequest request) {
        //指定序列化器
        final Serializer serializer = SerializerFactory.getInstance(RpcApplication.getConfig().getSerializer());
        //记录日志
       log.info("收到请求:{}", request.path());
        //异步处理Http请求
        request.bodyHandler(body -> {
            //反序列化请求参数
            byte[] bytes = body.getBytes();
            RpcRequest rpcRequest = null;
            try {
                rpcRequest = serializer.deserialize(bytes, RpcRequest.class);
            } catch (Exception e) {
                e.printStackTrace();
            }
            //构造响应结果对象
            RpcResponse rpcResponse = new RpcResponse();
            //如果请求为空，直接返回
            if (rpcRequest == null) {
                rpcResponse.setMessage("请求为空");
                doResponse(request, serializer, rpcResponse);
                return;
            }
            try {
                //调用本地方法
                Class<?> implClass = LocalRegister.get(rpcRequest.getServiceName());
                Method method = implClass.getMethod(rpcRequest.getMethodName(), rpcRequest.getParameterTypes());
                Object result = method.invoke(implClass.newInstance(), rpcRequest.getArgs());
                rpcResponse.setData(result);
                rpcResponse.setMessage("success");
                rpcResponse.setDataType(method.getReturnType());
            } catch (Exception e) {
                e.printStackTrace();
                rpcResponse.setMessage("调用失败");
                rpcResponse.setException(e);
            }
            //响应
            doResponse(request, serializer, rpcResponse);
        });
    }

    void doResponse(HttpServerRequest request, Serializer serializer, RpcResponse rpcResponse) {
        HttpServerResponse httpServerResponse = request.response()
                .putHeader("content-type", "application/json");
        try {
            //序列化
            byte[] serialized = serializer.serialize(rpcResponse);
            httpServerResponse.end(Buffer.buffer(serialized));
        } catch (Exception e) {
            e.printStackTrace();
            httpServerResponse.end(Buffer.buffer());
        }
    }

}
