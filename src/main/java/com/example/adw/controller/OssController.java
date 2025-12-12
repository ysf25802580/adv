package com.example.adw.controller;

import com.example.adw.dao.OssFile;
import com.example.adw.dto.ApiResponse;
import com.example.adw.service.OssService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RequestMapping("api/oss")
@RestController
public class OssController {

    @Autowired
    OssService ossService;

    /**
     * 单文件上传
     */
    @PostMapping("/upload")
    public ResponseEntity<ApiResponse<OssFile>> uploadOssFile(MultipartFile file, Long userId) {

        try {
            OssFile ossFile = ossService.uploadOssFile(file, userId);

            return ResponseEntity.ok(ApiResponse.success("上传成功!!!", ossFile));

        } catch (Exception e){
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }

    }


    /**
     * 删除文件
     */
    @PostMapping("/deleteFile")
    public ResponseEntity<ApiResponse<String>> deleteOssFile(Integer id) {

        if (id == null) {
            return ResponseEntity.ok(ApiResponse.error("id为空，请选择图片!!!"));
        }

        ApiResponse<String> apiResponse = ossService.deleteOssFile(id);

        return ResponseEntity.ok(apiResponse);
    }
}
