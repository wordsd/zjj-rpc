package com.zjj.zjjrpc.fault.tolerant;

import com.zjj.zjjrpc.model.RpcResponse;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

/**
 * 静默处理容错策略
 */
@Slf4j
public class FailSafeTolerantStrategy implements TolerantStrategy {
    @Override
    public RpcResponse doTolerant(Map<String, Object> context, Exception e) {
        log.info("服务报错，静默处理", e);
        return new RpcResponse();
    }

}
