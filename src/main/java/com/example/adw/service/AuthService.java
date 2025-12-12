package com.example.adw.service;

import com.example.adw.dto.ApiResponse;
import com.example.adw.dto.MyRequest;

import java.util.Map;


public interface AuthService {
    ApiResponse<Map> login(String username, String password);

    ApiResponse<String> register(MyRequest registerRequest);
}
