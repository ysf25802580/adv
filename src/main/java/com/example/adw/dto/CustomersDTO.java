package com.example.adw.dto;

import lombok.Data;

import java.util.Date;

@Data
public class CustomersDTO {
    private Integer id;
    private String customerName;
    private String contactPerson;
    private String phone;
    private String address;
    private String status;
    private Date createdAt;
    private int page;
    private int pageSize;
}
