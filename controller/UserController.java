package com.example.backproject.controller;

import com.example.backproject.entity.Admin;
import com.example.backproject.entity.User;
import com.example.backproject.mapper.UserMapper;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class UserController {
    @Resource
    private UserMapper userMapper;

    @RequestMapping("login")
    public Map<String,Object> login(@RequestBody User user) throws Exception {
        Map<String,Object> map = new HashMap<>();
        User userObj = userMapper.login(user);
        if(userObj == null){
            map.put("code","500");
            map.put("msg","用户名或密码错误");
            map.put("data","");
        }else{
            map.put("code","200");
            map.put("msg","登录成功");
            map.put("data",userObj);
        }
        return map;
    }

    @RequestMapping("getUserList")
    public List<User> getUserList(@RequestBody User user){
        List<User> userList = userMapper.getUserList(user);
        return userList;
    }

    @RequestMapping("getUserById")
    public User getUserById(@RequestBody User user){
        User userList = userMapper.getUserById(user);
        return userList;
    }

    @RequestMapping("addUser")
    public Map<String,Object> addUser(@RequestBody User user){
        Map<String,Object> map = new HashMap<>();
        userMapper.addUser(user);
        map.put("code","200");
        map.put("msg","新增成功");
        map.put("data","");
        return map;
    }

    @RequestMapping("updateUser")
    public Map<String,Object> updateUser(@RequestBody User user){
        Map<String,Object> map = new HashMap<>();
        userMapper.updateUser(user);
        map.put("code","200");
        map.put("msg","修改成功");
        map.put("data","");
        return map;
    }

    @RequestMapping("deleteUser")
    public Map<String,Object> deleteUser(@RequestBody User user){
        Map<String,Object> map = new HashMap<>();
        userMapper.deleteUser(user);
        map.put("code","200");
        map.put("msg","删除成功");
        map.put("data","");
        return map;
    }
}
