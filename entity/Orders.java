package com.example.backproject.entity;

import lombok.Data;

@Data
public class Orders {
    private int id;
    private int goodsId;
    private int userId;
    private int number;
    private String type;
    private String goodsName;
    private Double price;
    private String img;
    private String remark;
}
