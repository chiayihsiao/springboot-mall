package com.chiayi.springbootmall.dao;

import com.chiayi.springbootmall.dto.CreateOrderRequest;
import com.chiayi.springbootmall.model.OrderItem;
import com.chiayi.springbootmall.model.Order;


import java.util.List;

public interface OrderDao {

    Order getOrderById(Integer orderId);

    List<OrderItem> getOrderItemByOrderId(Integer orderId);

    Integer createOrder(Integer userId, Integer totalAmount);

    void createOrderItems(Integer orderId, List<OrderItem> orderItemList);
}
