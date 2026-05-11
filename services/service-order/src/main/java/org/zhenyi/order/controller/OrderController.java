package org.zhenyi.order.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.web.bind.annotation.*;
import org.zhenyi.order.bean.Order;
import org.zhenyi.order.properties.OrderProperties;
import org.zhenyi.order.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Resource
    private OrderService orderService;
    @Resource
    private OrderProperties orderProperties;

    @GetMapping("/config")
    public String config(){
        return "order.timeout:"+orderProperties.getTimeout()+
                ",order.auto-confirm:" +orderProperties.getAutoConfirm()+
                ",order.db-url="+orderProperties.getDbUrl();
    }

    @GetMapping("/create")
    public Order createOrder(@RequestParam Long productId,
                             @RequestParam Long userId) {
        Order order = orderService.createOrder(productId,userId);
        return order;
    }

    @GetMapping("/seckill")
    @SentinelResource(value = "seckill-order",fallback = "seckillFallback")
    public Order seckill(@RequestParam(required = false) Long productId,
                             @RequestParam(required = false) Long userId) {
        Order order = orderService.createOrder(productId,userId);
        order.setId(Long.MAX_VALUE);
        return order;
    }

    public Order seckillFallback(@RequestParam Long productId,
                                 @RequestParam Long userId,
                                 Throwable e){
        System.out.println("seckillFallback...");
        Order order = new Order();
        order.setId(productId);
        order.setUserId(userId);
        order.setAddress("异常信息："+e.getClass());
        return order;
    }

    @GetMapping("/writeDb")
    public String writeDb(){
        return "writeDb success...";
    }
    @GetMapping("/readDb")
    public String readDb(){
        return "readDb success...";
    }

}
