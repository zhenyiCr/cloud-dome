package org.zhenyi.order.service.impl;

import com.alibaba.csp.sentinel.SphU;
import com.alibaba.csp.sentinel.adapter.spring.webmvc_v6x.callback.BlockExceptionHandler;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import jakarta.annotation.Resource;
import lombok.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.zhenyi.order.bean.Order;
import org.zhenyi.order.feign.ProductFeignClient;
import org.zhenyi.order.service.OrderService;
import org.zhenyi.product.bean.Product;
import java.math.BigDecimal;
import java.util.List;
@Slf4j
@Service
public class OrderServiceImpl implements OrderService {
    @Resource
    private RestTemplate restTemplate;
    @Resource
    DiscoveryClient discoveryClient;
    @Resource
    LoadBalancerClient loadBalancerClient;

    @Resource
    ProductFeignClient productFeignClient;

    @SentinelResource(value = "createOrder",blockHandler = "createOrderFallback")
    @Override
    public Order createOrder(Long productId,Long userId) {
        Product product = productFeignClient.getProductById(productId);
        Order order =new Order();
        order.setId(1L);
//        try {
//            SphU.entry("haha");
//            // 认定为 haha 资源的 代码块
//            System.out.println("1111");
//        } catch (BlockException e) {
//            // 异常处理
//        }
        // 总金额
        order.setTotalAmount(product.getPrice().multiply(BigDecimal.valueOf(product.getNum())));
        order.setUserId(userId);
        order.setNickName("zhenyi");
        order.setAddress("Beijing");
        // 商品列表
        order.setProductList(List.of(product));

        return order;
    }

    // 兜底回调
    public Order createOrderFallback(Long productId, Long userId, BlockException e) {
        Order order = new Order();
        order.setId(0L);
        order.setTotalAmount(new BigDecimal("0"));
        order.setUserId(userId);
        order.setNickName("未知");
        order.setAddress("异常信息"+ e.getClass());
        order.setProductList(null);
        return order;

    }

    // 远程调用数据
    private Product getProductFromRemote(Long productId){
        // 获取到商品服务所在的所有机器IP + port
        List<ServiceInstance> instances = discoveryClient.getInstances("service-product");

        ServiceInstance instance = instances.get(0);
        // 远程 URL
        String URL = "http://" + instance.getHost() + ":" + instance.getPort() + "/product/" + productId;
        log.info("远程调用：{}",URL);
        // 给远程发送请求
        Product forObject = restTemplate.getForObject(URL, Product.class);

        return forObject;
    }

    // 负载均衡 远程调用数据
    private Product getProductFromRemoteWithLoadBalancer(Long productId){
        // 获取到商品服务所在的所有机器IP + port
        ServiceInstance choose = loadBalancerClient.choose("service-product");

        // 远程 URL
        String URL = "http://" + choose.getHost() + ":" + choose.getPort() + "/product/" + productId;
        log.info("远程调用：{}",URL);
        // 给远程发送请求
        Product forObject = restTemplate.getForObject(URL, Product.class);

        return forObject;
    }

    // 基于注解的 负载均衡 远程调用数据
    private Product getProductFromRemoteWithLoadBalancerAnnotation(Long productId){
        // 远程 URL service-product 会被动态替换
        String URL = "http://service-product/product/" + productId;
        // 给远程发送请求
        Product forObject = restTemplate.getForObject(URL, Product.class);

        return forObject;
    }
}
