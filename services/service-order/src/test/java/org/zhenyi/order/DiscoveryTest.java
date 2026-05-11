package org.zhenyi.order;

import com.alibaba.cloud.nacos.discovery.NacosDiscoveryClient;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

import java.util.List;

@SpringBootTest
public class DiscoveryTest {

    @Resource
    DiscoveryClient discoveryClient;
    @Resource
    NacosDiscoveryClient nacosDiscoveryClient;

    @Test
    void nacosDiscoveryClientTest() {
        // 获取服务 nacosDiscoveryClient.getServices()
        for (String service : nacosDiscoveryClient.getServices()) {
            System.out.println("service:" +service);

            // 获取 服务实例 nacosDiscoveryClient.getInstances(service)
            List<ServiceInstance> instances = nacosDiscoveryClient.getInstances(service);
            for (ServiceInstance instance : instances) {
                // 获取服务ip host instance.getHost() instance.getPort()
                System.out.println("ip:" + instance.getHost() +",port:" + instance.getPort());
            }
        }
    }

    @Test
    void discoveryClientTest() {
        // 获取服务 discoveryClient.getServices()
        for (String service : discoveryClient.getServices()) {
            System.out.println("service:" +service);

            // 获取 服务实例 discoveryClient.getInstances(service)
            List<ServiceInstance> instances = discoveryClient.getInstances(service);
            for (ServiceInstance instance : instances) {
                // 获取服务ip host instance.getHost() instance.getPort()
                System.out.println("ip:" + instance.getHost() +",port:" + instance.getPort());
            }
        }
    }
}
