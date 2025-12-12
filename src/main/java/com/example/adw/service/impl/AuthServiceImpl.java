package com.example.adw.service.impl;

import com.example.adw.dao.User;
import com.example.adw.dto.ApiResponse;
import com.example.adw.dto.MyRequest;
import com.example.adw.mapper.UserMapper;
import com.example.adw.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    UserMapper userMapper;

    @Autowired
    RedisTemplate redisTemplate;

    public ApiResponse<Map> login(String username, String password) {
        if (username.isEmpty() || username == "") {
            return ApiResponse.error("账号不能为空");
        }

        if ((password.isEmpty() || password == "")){
            return ApiResponse.error(("密码不能为空"));
        }

        User user = userMapper.findByUsername(username);


        String token = null;
        if (username.equals(user.getUsername()) && password.equals(user.getPassword())) {
            token =generateToken(username);
            redisTemplate.opsForValue().set(token,username,2, TimeUnit.HOURS);
        }

        HashMap<String, Object> map = new HashMap<>();
        map.put("token", token);
        map.put("user", user);

        return ApiResponse.success(map);
    }

    @Override
    public ApiResponse<String> register(MyRequest registerRequest) {
        if (registerRequest.getUsername().isEmpty() || registerRequest.getUsername() == "") {
            return ApiResponse.error("账号不能为空");
        }

        if ((registerRequest.getPassword().isEmpty() || registerRequest.getPassword() == "")){
            return ApiResponse.error(("密码不能为空"));
        }
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(registerRequest.getPassword());
        user.setEmail(registerRequest.getEmail());
        user.setPhone(registerRequest.getPhone());
        user.setNickname(registerRequest.getNickname());
        user.setIsDeleted(0);

        int i = userMapper.instUser(user);

        if (i != 1){
            return ApiResponse.error("数据库写入错误");
        }

        return ApiResponse.success("注册成功！！！");
    }


    public String generateToken(String username) {
        return "token_"+username+"_"+System.currentTimeMillis();
    }
}
