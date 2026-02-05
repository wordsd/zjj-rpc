package com.zjj.zjjrpc.fault.retry;

import com.zjj.zjjrpc.model.RpcResponse;

import java.util.concurrent.Callable;

/**
 * 重试策略接口
 */
public interface RetryStrategy {

    /**
     * 执行重试操作
     * @param callable
     * @return
     * @throws Exception
     */
    RpcResponse doRetry(Callable<RpcResponse> callable) throws Exception;
}
