package com.example.backproject.controller;

import com.example.backproject.entity.News;
import com.example.backproject.mapper.NewsMapper;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class NewsController {
    @Resource
    private NewsMapper newsMapper;

    @RequestMapping("getNewsList")
    public List<News> getNewsList(@RequestBody News news){
        List<News> newsList = newsMapper.getNewsList(news);
        return newsList;
    }

    @RequestMapping("getNewsById")
    public News getNewsById(@RequestBody News news){
        News newsList = newsMapper.getNewsById(news);
        return newsList;
    }

    @RequestMapping("addNews")
    public Map<String,Object> addNews(@RequestBody News news){
        newsMapper.addNews(news);
        Map<String,Object> map = new HashMap<>();
        map.put("code","200");
        map.put("msg","执行成功");
        map.put("data","");
        return map;
    }

    @RequestMapping("updateNews")
    public Map<String,Object> updateNews(@RequestBody News news){
        newsMapper.updateNews(news);
        Map<String,Object> map = new HashMap<>();
        map.put("code","200");
        map.put("msg","执行成功");
        map.put("data","");
        return map;
    }

    @RequestMapping("deleteNews")
    public Map<String,Object> deleteNews(@RequestBody News news){
        newsMapper.deleteNews(news);
        Map<String,Object> map = new HashMap<>();
        map.put("code","200");
        map.put("msg","执行成功");
        map.put("data","");
        return map;
    }
}
