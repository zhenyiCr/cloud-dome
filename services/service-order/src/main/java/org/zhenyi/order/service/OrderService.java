package org.zhenyi.order.service;

import org.zhenyi.order.bean.Order;

public interface OrderService {

    Order createOrder(Long productId,Long userId);
}
