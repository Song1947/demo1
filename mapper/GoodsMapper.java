package com.example.backproject.mapper;

import com.example.backproject.entity.Goods;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface GoodsMapper {

    List<Goods> getGoodsList(Goods goods);

    void addGoods(Goods goods);

    void updateGoods(Goods goods);

    void deleteGoods(Goods goods);

    Goods getGoodsById(Goods goods);

    void updateImage(Goods goods);
}
