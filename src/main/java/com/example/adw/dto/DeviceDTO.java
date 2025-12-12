package com.example.adw.dto;

import lombok.Data;

@Data
public class DeviceDTO {

    private Long id;
    private String deviceNumber;
    private String deviceName;
    private String deviceType;
    private String deviceModel;
    private String softwareVersion;
    private String onlineStatus; // 前端显示的在线状态
    private String customerName;
    private String qrCode;
}
