package com.example.adw.dao;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OssFile {

    private Long id;

    private String fileName;

    private String ossUrl;

    private String ossKey;

    private Long fileSize;

    private String contentType;

    private LocalDateTime uploadTime;

    private Long userId;
}
