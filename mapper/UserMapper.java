package com.example.backproject.mapper;

import com.example.backproject.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {

    User login(User user);

    List<User> getUserList(User user);

    User getUserById(User user);

    void addUser(User user);

    void updateUser(User user);

    void deleteUser(User user);
}
