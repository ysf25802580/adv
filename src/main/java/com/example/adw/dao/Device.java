package com.example.adw.dao;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.util.Date;

@Data
@Entity
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String deviceNumber;
    private String deviceName;
    private String deviceType;
    private String deviceModel;
    private String softwareVersion;
    private Integer onlineStatus;
    private String customerName;
    private String qrCode;
    private Date createTime;
    private Date updateTime;
    private Integer isDeleted;
}
