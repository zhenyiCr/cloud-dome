package org.zhenyi.order.feign.fallback;
import java.math.BigDecimal;

import org.springframework.stereotype.Component;
import org.zhenyi.order.feign.ProductFeignClient;
import org.zhenyi.product.bean.Product;

@Component
public class ProductFeignClientFallback implements ProductFeignClient {
    @Override
    public Product getProductById(Long id) {
        System.out.println("兜底回调");
        Product product = new Product();
        product.setId(0L);
        product.setPrice(new BigDecimal("0"));
        product.setProductName("");
        product.setNum(0);
        return product;
    }
}
