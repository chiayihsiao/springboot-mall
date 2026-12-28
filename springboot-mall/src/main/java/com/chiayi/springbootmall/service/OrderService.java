package com.chiayi.springbootmall.service;

import com.chiayi.springbootmall.dto.CreateOrderRequest;
import com.chiayi.springbootmall.model.Order;

public interface OrderService {

    Order getOrderById(Integer orderId);

    Integer createOrder(Integer userId, CreateOrderRequest createOrderRequest);

}
