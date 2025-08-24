package com.example.backproject.mapper;

import com.example.backproject.entity.News;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface NewsMapper {

    List<News> getNewsList(News news);

    News getNewsById(News news);

    void addNews(News news);

    void updateNews(News news);

    void deleteNews(News news);
}
