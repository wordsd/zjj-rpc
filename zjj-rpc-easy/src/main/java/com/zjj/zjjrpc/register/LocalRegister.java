package com.zjj.zjjrpc.register;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 *本地服务注册器
 */
public class LocalRegister {
    private static final Map<String,Class<?>> serviceMap = new ConcurrentHashMap<>();

    /**
     * 注册服务
     * @param interfaceName
     * @param clazz
     */
    public static void register(String interfaceName,Class<?> clazz){
        serviceMap.put(interfaceName,clazz);
    }

    /**
     * 根据服务名获取服务
     * @param serviceName
     * @return
     */
    public static Class<?> get(String serviceName){
        return serviceMap.get(serviceName);
    }

    /**
     * 移除服务
     * @param serviceName
     */
    public  static  void remove(String serviceName){
        serviceMap.remove(serviceName);
    }
}
