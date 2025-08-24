package com.example.backproject.entity;

import lombok.Data;

@Data
public class Goods {
    private int id;
    private String goodsName;
    private Double price;
    private String img;
    private String remark;
}
