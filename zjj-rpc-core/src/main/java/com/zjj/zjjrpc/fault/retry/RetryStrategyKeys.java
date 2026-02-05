package com.zjj.zjjrpc.fault.retry;

/**
 * 重试策略键
 */
public interface RetryStrategyKeys {
    /**
     * 不重试
     */
    String NO = "no";
    /**
     * 固定间隔重试
     */
    String FIXED_INTERVAL = "fixedInterval";
}
