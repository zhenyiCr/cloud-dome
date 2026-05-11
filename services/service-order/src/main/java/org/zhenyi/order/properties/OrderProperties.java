package org.zhenyi.order.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
// 配置批量绑定在nacos下，可以⽆需@RefreshScope就能实现⾃动刷新
@ConfigurationProperties(prefix = "order")
@Data
public class OrderProperties {
    String timeout;
    String autoConfirm;
    String dbUrl;

}
