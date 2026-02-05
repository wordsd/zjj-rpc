package com.zjj;
import com.zjj.example.service.UserService;
import com.zjj.zjjrpc.bootstrap.ProviderBootstrap;
import com.zjj.zjjrpc.bootstrap.ServiceRegisterInfo;
import java.util.ArrayList;
import java.util.List;

/**
 * 简易服务提供者示例
 */
public class EasyProviderExample {

    public static void main(String[] args) {
        List<ServiceRegisterInfo> serviceMetaInfoList = new ArrayList<>();
        ServiceRegisterInfo serviceRegisterInfo = new ServiceRegisterInfo(UserService.class.getName(), UserService.class);
        serviceMetaInfoList.add(serviceRegisterInfo);
        //服务提供者初始化
        ProviderBootstrap.init(serviceMetaInfoList);
    }
}
