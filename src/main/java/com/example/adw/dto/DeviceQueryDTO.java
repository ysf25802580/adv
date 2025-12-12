package com.example.adw.dto;

import lombok.Data;

@Data
public class DeviceQueryDTO {
    private String deviceNumber;
    private String deviceName;
    private String deviceType;
    private String customerName;
    private Integer onlineStatus;
    private Integer page = 1;
    private Integer size = 10;
}
