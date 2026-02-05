package com.zjj.zjjrpc.proxy;
import com.zjj.zjjrpc.config.RpcApplication;
import com.zjj.zjjrpc.config.RpcConfig;
import com.zjj.zjjrpc.constant.RpcConstant;
import com.zjj.zjjrpc.fault.retry.RetryStrategy;
import com.zjj.zjjrpc.fault.retry.RetryStrategyFactory;
import com.zjj.zjjrpc.fault.retry.RetryStrategyKeys;
import com.zjj.zjjrpc.fault.tolerant.TolerantStrategy;
import com.zjj.zjjrpc.fault.tolerant.TolerantStrategyFactory;
import com.zjj.zjjrpc.loadbalancer.LoadBalancer;
import com.zjj.zjjrpc.loadbalancer.LoadBalancerFactory;
import com.zjj.zjjrpc.model.RpcRequest;
import com.zjj.zjjrpc.model.RpcResponse;
import com.zjj.zjjrpc.model.ServiceMetaInfo;
import com.zjj.zjjrpc.register.Registry;
import com.zjj.zjjrpc.register.RegistryFactory;
import com.zjj.zjjrpc.serializer.Serializer;
import com.zjj.zjjrpc.serializer.SerializerFactory;
import com.zjj.zjjrpc.server.tcp.VertxTcpClient;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import cn.hutool.core.collection.CollUtil;
/**
 * 服务代理（JDK 动态代理）
 */
public class ServiceProxy implements InvocationHandler {

    /**
     * 调用代理
     *
     * @return
     * @throws Throwable
     */
    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        // 指定序列化器
        final Serializer serializer = SerializerFactory.getInstance(RpcApplication.getConfig().getSerializer());

        // 构造请求
        String serviceName = method.getDeclaringClass().getName();
        RpcRequest rpcRequest = RpcRequest.builder()
                .serviceName(serviceName)
                .methodName(method.getName())
                .parameterTypes(method.getParameterTypes())
                .args(args)
                .build();
        try {
            // 序列化
            byte[] bodyBytes = serializer.serialize(rpcRequest);
            // 从注册中心获取服务提供者请求地址
            RpcConfig rpcConfig = RpcApplication.getConfig();
            Registry registry = RegistryFactory.getInstance(rpcConfig.getRegistryConfig().getRegistry());
            ServiceMetaInfo serviceMetaInfo = new ServiceMetaInfo();
            serviceMetaInfo.setServiceName(serviceName);
            serviceMetaInfo.setServiceVersion(RpcConstant.DEFAULT_Service_VERSION);
            List<ServiceMetaInfo> serviceMetaInfoList = registry.serviceDiscovery(serviceMetaInfo.getServiceKey());
            if (CollUtil.isEmpty(serviceMetaInfoList)) {
                throw new RuntimeException("暂无服务地址");
            }

            // 负载均衡
            LoadBalancer loadBalancer = LoadBalancerFactory.getInstance(rpcConfig.getLoadBalance());
            //将方法名（请求路径）作为负载均衡参数
            Map<String, Object> requestParams = new HashMap<>();
            requestParams.put("methodName", rpcRequest.getMethodName());
            ServiceMetaInfo selectedServiceMetaInfo = loadBalancer.select(requestParams, serviceMetaInfoList);
            RpcResponse rpcResponse;
            try {
                // 使用重试机制发送 TCP 请求
                RetryStrategy retryStrategy = RetryStrategyFactory.getInstance(RetryStrategyKeys.NO);
                rpcResponse = retryStrategy.doRetry(() ->
                        VertxTcpClient.doRequest(rpcRequest, selectedServiceMetaInfo)
                );
            }catch (Exception e){
                //重试策略
                TolerantStrategy tolerantStrategy = TolerantStrategyFactory.getInstance(rpcConfig.getFaultTolerance());
                rpcResponse=tolerantStrategy.doTolerant(null,e);
            }
            return rpcResponse.getData();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}

