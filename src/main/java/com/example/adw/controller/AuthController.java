package com.example.adw.controller;

import com.example.adw.dto.ApiResponse;
import com.example.adw.dto.MyRequest;
import com.example.adw.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RequestMapping("api/auth")
@RestController
public class AuthController {

    @Autowired
    private AuthService authService;

    //登录
    @RequestMapping("/login")
    public ApiResponse<Object> login(MyRequest loginRequest){

        ApiResponse<Map> login = authService.login(loginRequest.getUsername(), loginRequest.getPassword());

        Map<String, Object> result = new HashMap<>();
        result.put("login", login);
        return ApiResponse.success("登录成功！",result);
    }

    //注册
    @RequestMapping("/register")
    public ApiResponse<String> register(MyRequest registerRequest){

        ApiResponse<String> register = authService.register(registerRequest);

        return ApiResponse.success(register.getMessage());

    }






}
