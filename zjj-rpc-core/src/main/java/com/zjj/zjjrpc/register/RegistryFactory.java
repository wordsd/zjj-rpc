package com.zjj.zjjrpc.register;

import com.zjj.zjjrpc.serializer.SpiLoader;

/**
 * 注册中心工厂类
 */
public class RegistryFactory {

    /**
     * 静态代码块加载注册中心实现类
     */
    static {
        SpiLoader.load(Registry.class);
    }

    /**
     * 默认注册中心
     */
    private static final Registry DEFAULT_REGISTRY = new EtcdRegistry();

    /**
     * 获取注册中心实例
     *
     * @param key
     * @return
     */
    public static Registry getInstance(String key) {
        return SpiLoader.getInstance(Registry.class, key);
    }

}
