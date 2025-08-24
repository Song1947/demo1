package com.example.backproject.mapper;

import com.example.backproject.entity.Orders;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OrdersMapper {

    List<Orders> getOrdersList(Orders orders);

    void addOrders(Orders orders);

    void updateOrders(Orders orders);

    void deleteOrders(Orders orders);
}
