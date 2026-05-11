package org.zhenyi.product.service.impl;
import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import org.zhenyi.product.bean.Product;
import org.zhenyi.product.service.ProductService;
@Service
public class ProductServiceImpl implements ProductService {

    @Override
    public Product getProductById(Long productId) {
        Product product = new Product();
        product.setId(productId);
        product.setPrice(new BigDecimal("999"));
        product.setProductName("苹果-"+productId);
        product.setNum(2);


        return product;
    }
}
