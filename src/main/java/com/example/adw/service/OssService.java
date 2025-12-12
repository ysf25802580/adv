package com.example.adw.service;

import com.example.adw.dao.OssFile;
import com.example.adw.dto.ApiResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface OssService {
    OssFile uploadOssFile(MultipartFile file, Long userId) throws IOException;

    ApiResponse<String> deleteOssFile(Integer id);
}
