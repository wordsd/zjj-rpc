package com.zjj.zjjrpc.fault.tolerant;

import com.zjj.zjjrpc.model.RpcResponse;

import java.util.Map;

/**
 * 容错策略接口
 *
 */
public interface TolerantStrategy {


    /**
     * 容错策略
     * @param context 上下文用于传递数据
     * @param e
     * @return
     */
    RpcResponse doTolerant(Map<String,Object> context, Exception e);
}
