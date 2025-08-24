package com.example.backproject.controller;

import com.example.backproject.entity.Orders;
import com.example.backproject.mapper.OrdersMapper;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class OrdersController {
    @Resource
    private OrdersMapper ordersMapper;

    @RequestMapping("getOrdersList")
    public List<Orders> getOrdersList(@RequestBody Orders orders){
        List<Orders> ordersList = ordersMapper.getOrdersList(orders);
        return ordersList;
    }

    @RequestMapping("addOrders")
    public Map<String,Object> addOrders(@RequestBody Orders orders){
        ordersMapper.addOrders(orders);
        Map<String,Object> map = new HashMap<>();
        map.put("code","200");
        map.put("msg","执行成功");
        map.put("data","");
        return map;
    }

    @RequestMapping("updateOrders")
    public Map<String,Object> updateOrders(@RequestBody Orders orders){
        ordersMapper.updateOrders(orders);
        Map<String,Object> map = new HashMap<>();
        map.put("code","200");
        map.put("msg","执行成功");
        map.put("data","");
        return map;
    }

    @RequestMapping("deleteOrders")
    public Map<String,Object> deleteOrders(@RequestBody Orders orders){
        ordersMapper.deleteOrders(orders);
        Map<String,Object> map = new HashMap<>();
        map.put("code","200");
        map.put("msg","执行成功");
        map.put("data","");
        return map;
    }
}
