package com.zjj.zjjrpc.loadbalancer;

import com.zjj.zjjrpc.model.ServiceMetaInfo;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * 一致性hash负载器
 */
public class ConsistentHashLoadBalancer implements LoadBalancer {

    //定义哈希环
    private final TreeMap<Integer, ServiceMetaInfo> virtualNodes = new TreeMap<>();

    //虚拟节点数
    private static final int VIRTUAL_NODE_NUM = 100;
    @Override
    public ServiceMetaInfo select(Map<String, Object> requestParams, List<ServiceMetaInfo> serviceMetaInfoList) {
       if (serviceMetaInfoList.isEmpty()) {
           return null;
       }
       //构造虚拟节点环
       for (ServiceMetaInfo serviceMetaInfo : serviceMetaInfoList) {
           for (int i = 0; i < VIRTUAL_NODE_NUM; i++) {
               int hash = getHash(serviceMetaInfo.getServiceAddress() + "#" + i);
               virtualNodes.put(hash, serviceMetaInfo);

           }
       }
       //获取嗲用请求的hash
        int hash = getHash(requestParams);
       //获取大于等于该hash的第一个节点
       Map.Entry<Integer, ServiceMetaInfo> entry = virtualNodes.ceilingEntry(hash);
       if (entry == null) {
           //没有大于等于该hash的节点，则取第一个节点
           entry = virtualNodes.firstEntry();
       }
       return entry.getValue();
    }

    private int getHash(Object key){
        return key.hashCode();
    }
}

