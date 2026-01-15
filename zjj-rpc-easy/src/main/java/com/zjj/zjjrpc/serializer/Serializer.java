package com.zjj.zjjrpc.serializer;

import java.io.IOException;

/**
 * 序列化接口
 */
public interface Serializer {


    /**
     * 序列化
     * @param obj
     * @return
     */
    <T>byte[] serialize(T obj) throws IOException;

    /**
     * 反序列化
     * @param bytes
     * @param type
     * @param <T>
     * @return
     */
    <T> T deserialize(byte[] bytes,Class<T> type) throws IOException;
}
