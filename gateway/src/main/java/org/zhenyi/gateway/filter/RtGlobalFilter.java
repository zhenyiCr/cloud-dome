package org.zhenyi.gateway.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Slf4j
public class RtGlobalFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();

        String uri = request.getURI().toString();
        long start = System.currentTimeMillis();
        log.info("请求{}功能 开始时间：{}",uri,start);
        /*--------------------以上是前置逻辑----------------------*/
        Mono<Void> filter = chain.filter(exchange)
                .doFinally((result)->{
                    /*--------------------以下是后置逻辑----------------------*/
                    long end = System.currentTimeMillis();
                    log.info("请求{}功能 开始时间：{} 耗时：{}",uri,start,end-start);
                }); // 放行 10s
        return null;
    }

    @Override
    public int getOrder() {
        return 0;
    }
}
