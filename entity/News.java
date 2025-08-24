package com.example.backproject.entity;

import lombok.Data;

import java.util.Date;

@Data
public class News {
    private int id;
    private String name;
    private String source;
    private Date sendTime;
    private String sendPlace;
    private String content;
}
