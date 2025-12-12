package com.example.adw.mapper;

import com.example.adw.dao.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {

    User findByUsername(String username);

    int instUser(User user);
}
