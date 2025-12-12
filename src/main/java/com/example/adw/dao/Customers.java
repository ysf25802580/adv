package com.example.adw.dao;


import lombok.Data;

import java.util.Date;

@Data
public class Customers {

    private int id;
    private String customerName;
    private String contactPerson;
    private String phone;
    private String address;
    private String status;
    private Date createdAt;
}
