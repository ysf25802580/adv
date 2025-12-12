package com.example.adw.dto;

import lombok.Data;

@Data
public class MyRequest {

    private String username;

    private String password;

    private String email;
    private String phone;
    private String nickname;
    private int isDeleted;
}
