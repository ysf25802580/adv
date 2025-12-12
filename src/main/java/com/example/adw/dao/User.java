package com.example.adw.dao;

import lombok.Data;

@Data
public class User {
    private int id;

    private String username;

    private String password;

    private String email;

    private String phone;

    private String nickname;

    private String avatar;

    private int gender;

    private String birthday;

    private String status;

    private String role;

    private String createTime;

    private String updateTime;

    private int isDeleted;


}
