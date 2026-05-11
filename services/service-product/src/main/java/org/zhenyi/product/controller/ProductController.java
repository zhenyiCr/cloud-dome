package org.zhenyi.product.controller;

import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import org.zhenyi.product.bean.Product;
import org.zhenyi.product.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Resource
    private ProductService productService;

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable("id") Long productId) {
        Product product = productService.getProductById(productId);
        return product;
    }

}
