package org.zhenyi.order;

import com.alibaba.nacos.shaded.io.grpc.LoadBalancer;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;

@SpringBootTest
public class LoadBalancerTest {

    @Resource
    LoadBalancerClient loadBalancerClient;

    @Test
    void test(){
        // 轮询 负载均衡
        ServiceInstance choose = loadBalancerClient.choose("service-product");
        System.out.println("ip:" + choose.getHost() +",port:" + choose.getPort());
    }
}
