package com.example.backproject.controller;

import com.example.backproject.entity.Goods;
import com.example.backproject.mapper.GoodsMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class GoodsController {
    @Resource
    private GoodsMapper goodsMapper;
    @Value("${image.path}")
    private String basePath;

    @RequestMapping("getGoodsList")
    public List<Goods> getGoodsList(@RequestBody Goods goods){
        List<Goods> goodsList = goodsMapper.getGoodsList(goods);
        return goodsList;
    }

    @RequestMapping("getGoodsById")
    public Goods getGoodsById(@RequestBody Goods goods){
        Goods goodsList = goodsMapper.getGoodsById(goods);
        return goodsList;
    }

    @RequestMapping("addGoods")
    public Map<String,Object> addGoods(Goods goods, MultipartFile file){
        //获取原始文件名
        String originalFileName = file.getOriginalFilename();
        String suffix = originalFileName.substring(originalFileName.lastIndexOf("."));
        //创建一个目录对象
        File dir = new File(basePath);
        //判断当前目录是否存在
        if(!dir.exists()){
            //目录不存在，需要创建
            dir.mkdirs();
        }
        try {
            //调用Mapper中的insertGoods方法  新增
            goodsMapper.addGoods(goods);
            //拼接图片名称
            String fileName = goods.getId() + suffix;
            //上传图片
            file.transferTo(new File(basePath + fileName));
            goods.setImg("/Path/"+fileName);
            goodsMapper.updateImage(goods);
        }catch (IOException e){
            e.printStackTrace();
        }
        Map<String,Object> map = new HashMap<>();
        map.put("code","200");
        map.put("msg","执行成功");
        map.put("data","");
        return map;
    }

    @RequestMapping("updateGoods")
    public Map<String,Object> updateGoods(@RequestBody Goods goods){
        goodsMapper.updateGoods(goods);
        Map<String,Object> map = new HashMap<>();
        map.put("code","200");
        map.put("msg","执行成功");
        map.put("data","");
        return map;
    }

    @RequestMapping("deleteGoods")
    public Map<String,Object> deleteGoods(@RequestBody Goods goods){
        goodsMapper.deleteGoods(goods);
        Map<String,Object> map = new HashMap<>();
        map.put("code","200");
        map.put("msg","执行成功");
        map.put("data","");
        return map;
    }
}
