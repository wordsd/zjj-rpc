package com.zjj.zjjrpc.protocol;

import cn.hutool.http.Header;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProtocolMessage<T> {
    /**
     * 消息头
     */
    private Header header;

    /**
     * 消息体
     */
    private T body;

    /**
     * 协议消息头
     */
    @Data
    public static class Header {
        /**
         * 魔数，标识协议
         */
        private byte magic;
        /**
         * 版本号
         */
        private byte version;
        /**
         * 序列化方式
         */
        private byte serializer;
        /**
         * 消息类型
         */
        private byte type;
        /**
         * 消息状态
         */
        private byte status;
        /**
         * 请求ID
         */
        private long requestId;
        /**
         * 消息长度
         */
        private int length;

    }
}
