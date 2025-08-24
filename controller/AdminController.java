package com.example.backproject.controller;

import com.example.backproject.entity.Admin;
import com.example.backproject.entity.User;
import com.example.backproject.mapper.AdminMapper;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class AdminController {
    @Resource
    private AdminMapper adminMapper;

    @RequestMapping("loginAdmin")
    public Map<String,Object> login(@RequestBody Admin admin) throws Exception {
        Map<String,Object> map = new HashMap<>();
        Admin userObj = adminMapper.loginAdmin(admin);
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
    @RequestMapping("getAdminList")
    public List<Admin> getAdminList(@RequestBody Admin admin){
        List<Admin> adminList = adminMapper.getAdminList(admin);
        return adminList;
    }

    @RequestMapping("getAdminById")
    public Admin getAdminById(@RequestBody Admin admin){
        Admin adminList = adminMapper.getAdminById(admin);
        return adminList;
    }

    @RequestMapping("addAdmin")
    public Map<String,Object> addAdmin(@RequestBody Admin admin){
        adminMapper.addAdmin(admin);
        Map<String,Object> map = new HashMap<>();
        map.put("code","200");
        map.put("msg","执行成功");
        map.put("data","");
        return map;
    }

    @RequestMapping("updateAdmin")
    public Map<String,Object> updateAdmin(@RequestBody Admin admin){
        adminMapper.updateAdmin(admin);
        Map<String,Object> map = new HashMap<>();
        map.put("code","200");
        map.put("msg","执行成功");
        map.put("data","");
        return map;
    }

    @RequestMapping("deleteAdmin")
    public Map<String,Object> deleteAdmin(@RequestBody Admin admin){
        adminMapper.deleteAdmin(admin);
        Map<String,Object> map = new HashMap<>();
        map.put("code","200");
        map.put("msg","执行成功");
        map.put("data","");
        return map;
    }
}
