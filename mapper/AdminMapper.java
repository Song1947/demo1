package com.example.backproject.mapper;

import com.example.backproject.entity.Admin;
import com.example.backproject.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AdminMapper {

    List<Admin> getAdminList(Admin admin);

    Admin getAdminById(Admin admin);

    void addAdmin(Admin admin);

    void updateAdmin(Admin admin);

    void deleteAdmin(Admin admin);

    Admin loginAdmin(Admin admin);
}
